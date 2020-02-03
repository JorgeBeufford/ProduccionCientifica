/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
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
public class CuGrupoProyectoFacade extends AbstractFacade<CuGrupoProyecto> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoProyectoFacade() {
        super(CuGrupoProyecto.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGPr) FROM CuGrupoProyecto c";
            query = em.createQuery(consulta, CuGrupoProyecto.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuGrupoProyecto> gruposProyecto(int idProyecto){
        List<CuGrupoProyecto> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoProyecto c JOIN c.idProyectoGPr u WHERE u.idProyecto = :idProyecto";
            Query query = em.createQuery(consulta, CuGrupoProyecto.class);
            query.setParameter("idProyecto", idProyecto);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuGrupoProyecto> proyectosGrupo(String codigo){
        List<CuGrupoProyecto> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoProyecto c JOIN c.idGrupoGPr u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoProyecto.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
