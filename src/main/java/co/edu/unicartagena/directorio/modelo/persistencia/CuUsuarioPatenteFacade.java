/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPatente;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Stateless
public class CuUsuarioPatenteFacade extends AbstractFacade<CuUsuarioPatente> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioPatenteFacade() {
        super(CuUsuarioPatente.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idPU) FROM CuUsuarioPatente c";
            query = em.createQuery(consulta, CuUsuarioPatente.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioPatente> patentesUsuario(String codigo){
        List<CuUsuarioPatente> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioPatente c JOIN c.idUsuarioPU u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioPatente.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioPatente> usuariosPatente(String numPatente){
        List<CuUsuarioPatente> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioPatente c JOIN c.idPatentePU u WHERE u.numPatente = :numPatente";
            Query query = em.createQuery(consulta, CuUsuarioPatente.class);
            query.setParameter("numPatente", numPatente);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
