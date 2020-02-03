/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuTutoriaEspecialidad;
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
public class CuTutoriaEspecialidadFacade extends AbstractFacade<CuTutoriaEspecialidad> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuTutoriaEspecialidadFacade() {
        super(CuTutoriaEspecialidad.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idTE) FROM CuTutoriaEspecialidad c";
            query = em.createQuery(consulta, CuTutoriaEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuTutoriaEspecialidad> especialidadesTutoria(int idTutoriaUT) {
        List<CuTutoriaEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuTutoriaEspecialidad c JOIN c.idTutoriaTE u WHERE u.idTutoria = :idTutoriaUT";
            Query query = em.createQuery(consulta, CuTutoriaEspecialidad.class);
            query.setParameter("idTutoriaUT", idTutoriaUT);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
