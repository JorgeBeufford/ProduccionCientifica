/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuPatenteEspecialidad;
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
public class CuPatenteEspecialidadFacade extends AbstractFacade<CuPatenteEspecialidad> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuPatenteEspecialidadFacade() {
        super(CuPatenteEspecialidad.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idEP) FROM CuPatenteEspecialidad c";
            query = em.createQuery(consulta, CuPatenteEspecialidad.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuPatenteEspecialidad> especialidadesPatente(String numPatente){
        List<CuPatenteEspecialidad> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuPatenteEspecialidad c JOIN c.idPatenteEP u WHERE u.numPatente = :numPatente";
            Query query = em.createQuery(consulta, CuPatenteEspecialidad.class);
            query.setParameter("numPatente", numPatente);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
