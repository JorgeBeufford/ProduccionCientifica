/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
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
public class CuGrupoPublicacionFacade extends AbstractFacade<CuGrupoPublicacion> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoPublicacionFacade() {
        super(CuGrupoPublicacion.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGP) FROM CuGrupoPublicacion c";
            query = em.createQuery(consulta, CuGrupoPublicacion.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuGrupoPublicacion> gruposPublicacion(int id) {
        List<CuGrupoPublicacion> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoPublicacion c JOIN c.idPublicacionGP u WHERE u.idPublicacion = :id";
            Query query = em.createQuery(consulta, CuGrupoPublicacion.class);
            query.setParameter("id", id);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuGrupoPublicacion> publicacionesGrupo(String Codigo) {
        List<CuGrupoPublicacion> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoPublicacion c JOIN c.idGrupoGP u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoPublicacion.class);
            query.setParameter("codigo", Codigo);            
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
