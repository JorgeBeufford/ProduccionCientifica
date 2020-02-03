/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Stateless
public class CuUsuarioPublicacionFacade extends AbstractFacade<CuUsuarioPublicacion> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioPublicacionFacade() {
        super(CuUsuarioPublicacion.class);
    }
    
    public List<CuUsuarioPublicacion> articulos() {
        List<CuUsuarioPublicacion> resultados = null;
        try {
        TypedQuery<CuUsuarioPublicacion> query = em.createNamedQuery("CuUsuarioPublicacion.findByPublicacion", CuUsuarioPublicacion.class);
        query.setParameter("publicacion", "Articulo");
        resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioPublicacion> publicacionesUsuario(String codigo) {
        List<CuUsuarioPublicacion> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioPublicacion c JOIN c.idUsuarioTU u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioPublicacion.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioPublicacion> usuariosPublicacion(int id){
        List<CuUsuarioPublicacion> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioPublicacion c JOIN c.idPublicacionTU u WHERE u.idPublicacion = :id";
            Query query = em.createQuery(consulta, CuUsuarioPublicacion.class);
            query.setParameter("id", id);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUP) FROM CuUsuarioPublicacion c";
            query = em.createQuery(consulta, CuUsuarioPublicacion.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
}
