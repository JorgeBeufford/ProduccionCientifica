/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuPublicacionEspecialidad;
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
public class CuPublicacionEspecialidadFacade extends AbstractFacade<CuPublicacionEspecialidad> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuPublicacionEspecialidadFacade() {
        super(CuPublicacionEspecialidad.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idPE) FROM CuPublicacionEspecialidad c";
            query = em.createQuery(consulta, CuPublicacionEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuPublicacionEspecialidad> especialidadesPublicacion(int id) {
        List<CuPublicacionEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuPublicacionEspecialidad c JOIN c.idPublicacionPE u WHERE u.idPublicacion = :id";
            Query query = em.createQuery(consulta, CuPublicacionEspecialidad.class);
            query.setParameter("id", id);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
