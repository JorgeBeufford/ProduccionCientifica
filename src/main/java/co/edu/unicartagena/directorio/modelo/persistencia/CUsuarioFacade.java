/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import java.util.ArrayList;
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
public class CUsuarioFacade extends AbstractFacade<CUsuario> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CUsuarioFacade() {
        super(CUsuario.class);
    }
    
    public List<CUsuario> busquedaInvestigador(String investigador) {
        List<CUsuario> resultados = new ArrayList<>();
        String consulta;

        try {
            consulta = "SELECT c FROM CUsuario c WHERE c.nombres LIKE :investigador ORDER BY c.nombres ASC";
            Query query = em.createQuery(consulta, CUsuario.class);
            query.setParameter("investigador", investigador);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        if (!resultados.isEmpty()) {
            return (ArrayList<CUsuario>) resultados;
        } else {
            return null;
        }
    }
    
}
