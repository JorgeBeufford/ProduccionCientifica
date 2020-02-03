/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuIaEspecialidad;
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
public class CuIaEspecialidadFacade extends AbstractFacade<CuIaEspecialidad> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuIaEspecialidadFacade() {
        super(CuIaEspecialidad.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idIAE) FROM CuIaEspecialidad c";
            query = em.createQuery(consulta, CuIaEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuIaEspecialidad> especialidadesIA(int idIA) {
        List<CuIaEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuIaEspecialidad c JOIN c.idInvestigacionIAE u WHERE u.idIA = :idIA";
            Query query = em.createQuery(consulta, CuIaEspecialidad.class);
            query.setParameter("idIA", idIA);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
