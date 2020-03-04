/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CProducto;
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
public class CProductoFacade extends AbstractFacade<CProducto> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CProductoFacade() {
        super(CProducto.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idProducto) FROM CProducto c";
            query = em.createQuery(consulta, CProducto.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CProducto> productosEvento(int idEC) {
        List<CProducto> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CProducto c JOIN c.idECP u WHERE u.idEC = :idEC";
            Query query = em.createQuery(consulta, CProducto.class);
            query.setParameter("idEC", idEC);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

}
