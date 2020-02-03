/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioTutoria;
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
public class CuUsuarioTutoriaFacade extends AbstractFacade<CuUsuarioTutoria> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioTutoriaFacade() {
        super(CuUsuarioTutoria.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUT) FROM CuUsuarioTutoria c";
            query = em.createQuery(consulta, CuUsuarioTutoria.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioTutoria> tutoriasUsuario(String codigo){
        List<CuUsuarioTutoria> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioTutoria c JOIN c.idUsuarioUT u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioTutoria.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioTutoria> usuariosTutoria(int idTutoria){
        List<CuUsuarioTutoria> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioTutoria c JOIN c.idTutoriaUT u WHERE u.idTutoria = :idTutoria";
            Query query = em.createQuery(consulta, CuUsuarioTutoria.class);
            query.setParameter("idTutoria", idTutoria);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
}
