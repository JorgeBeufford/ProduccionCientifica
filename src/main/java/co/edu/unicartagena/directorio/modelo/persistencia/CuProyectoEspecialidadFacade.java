/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuProyectoEspecialidad;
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
public class CuProyectoEspecialidadFacade extends AbstractFacade<CuProyectoEspecialidad> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuProyectoEspecialidadFacade() {
        super(CuProyectoEspecialidad.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idPE) FROM CuProyectoEspecialidad c";
            query = em.createQuery(consulta, CuProyectoEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuProyectoEspecialidad> especialidadesProyecto(int idProyecto){
        List<CuProyectoEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuProyectoEspecialidad c JOIN c.idProyectoPrE u WHERE u.idProyecto = :idProyecto";
            Query query = em.createQuery(consulta, CuProyectoEspecialidad.class);
            query.setParameter("idProyecto", idProyecto);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }    
}
