/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuEcGi;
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
public class CuEcGiFacade extends AbstractFacade<CuEcGi> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuEcGiFacade() {
        super(CuEcGi.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idEG) FROM CuEcGi c";
            query = em.createQuery(consulta, CuEcGi.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuEcGi> gruposEvento(int idEC) {
        List<CuEcGi> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuEcGi c JOIN c.idECEG u WHERE u.idEC = :idEC";
            Query query = em.createQuery(consulta, CuEcGi.class);
            query.setParameter("idEC", idEC);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuEcGi> eventosGrupo(String codigo) {
        List<CuEcGi> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuEcGi c JOIN c.idGrupoEG u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuEcGi.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
