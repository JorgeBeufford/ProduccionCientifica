/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CLinea;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Stateless
public class CLineaFacade extends AbstractFacade<CLinea> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CLineaFacade() {
        super(CLinea.class);
    }
    
    public List<CLinea> getByActivo(){
        TypedQuery<CLinea> query = em.createNamedQuery("CLinea.findByActivo", CLinea.class);
        query.setParameter("activo",true);
        
        List<CLinea> resultado=query.getResultList();
        if(!resultado.isEmpty()){
            return resultado;
        }
        return null;
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idLinea) FROM CLinea c";
            query = em.createQuery(consulta, CLinea.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
}
