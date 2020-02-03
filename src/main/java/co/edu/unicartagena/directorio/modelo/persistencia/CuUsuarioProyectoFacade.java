/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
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
public class CuUsuarioProyectoFacade extends AbstractFacade<CuUsuarioProyecto> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioProyectoFacade() {
        super(CuUsuarioProyecto.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUP) FROM CuUsuarioProyecto c";
            query = em.createQuery(consulta, CuUsuarioProyecto.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioProyecto> proyectosUsuario(String codigo){
        List<CuUsuarioProyecto> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioProyecto c JOIN c.idUsuarioUPr u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioProyecto.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioProyecto> usuariosProyecto(int idProyecto){
        List<CuUsuarioProyecto> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioProyecto c JOIN c.idProyectoUPr u WHERE u.idProyecto = :idProyecto";
            Query query = em.createQuery(consulta, CuUsuarioProyecto.class);
            query.setParameter("idProyecto", idProyecto);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
