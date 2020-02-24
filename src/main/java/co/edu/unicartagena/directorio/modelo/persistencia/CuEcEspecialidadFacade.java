/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuEcEspecialidad;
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
public class CuEcEspecialidadFacade extends AbstractFacade<CuEcEspecialidad> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuEcEspecialidadFacade() {
        super(CuEcEspecialidad.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idECES) FROM CuEcEspecialidad c";
            query = em.createQuery(consulta, CuEcEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuEcEspecialidad> especialidadesEvento(int idEC) {
        List<CuEcEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuEcEspecialidad c JOIN c.idEventoECES u WHERE u.idEC = :idEC";
            Query query = em.createQuery(consulta, CuEcEspecialidad.class);
            query.setParameter("idEC", idEC);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
