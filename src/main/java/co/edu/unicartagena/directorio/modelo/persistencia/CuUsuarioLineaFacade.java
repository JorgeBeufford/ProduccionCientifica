/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioLinea;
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
public class CuUsuarioLineaFacade extends AbstractFacade<CuUsuarioLinea> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioLineaFacade() {
        super(CuUsuarioLinea.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUL) FROM CuUsuarioLinea c";
            query = em.createQuery(consulta, CuUsuarioLinea.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioLinea> lineasUsuario(String codigo){
        List<CuUsuarioLinea> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioLinea c JOIN c.idUsuarioUL u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioLinea.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
