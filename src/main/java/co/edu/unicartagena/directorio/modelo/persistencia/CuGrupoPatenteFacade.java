/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPatente;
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
public class CuGrupoPatenteFacade extends AbstractFacade<CuGrupoPatente> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoPatenteFacade() {
        super(CuGrupoPatente.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGPA) FROM CuGrupoPatente c";
            query = em.createQuery(consulta, CuGrupoPatente.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuGrupoPatente> gruposPatente(String numPatente){
        List<CuGrupoPatente> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoPatente c JOIN c.idPatenteGPA u WHERE u.numPatente = :numPatente";
            Query query = em.createQuery(consulta, CuGrupoPatente.class);
            query.setParameter("numPatente", numPatente);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuGrupoPatente> patentesGrupo(String Codigo){
        List<CuGrupoPatente> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoPatente c JOIN c.idGrupoGPA u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoPatente.class);
            query.setParameter("codigo", Codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
