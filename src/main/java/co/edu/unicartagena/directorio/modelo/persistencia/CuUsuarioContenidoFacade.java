/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioContenido;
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
public class CuUsuarioContenidoFacade extends AbstractFacade<CuUsuarioContenido> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioContenidoFacade() {
        super(CuUsuarioContenido.class);
    }
    
    public List<CuUsuarioContenido> publicacionesUsuario(String codigo) {
        List<CuUsuarioContenido> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioContenido c JOIN c.idUsuarioUC u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioContenido.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioContenido> usuariosPublicacion(int id){
        List<CuUsuarioContenido> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioContenido c JOIN c.idContenidoEC u WHERE u.idContenido = :id";
            Query query = em.createQuery(consulta, CuUsuarioContenido.class);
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
            consulta = "SELECT MAX(c.idUC) FROM CuUsuarioContenido c";
            query = em.createQuery(consulta, CuUsuarioContenido.class);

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
