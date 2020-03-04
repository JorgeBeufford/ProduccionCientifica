/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea;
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
public class CuGrupoLineaFacade extends AbstractFacade<CuGrupoLinea> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoLineaFacade() {
        super(CuGrupoLinea.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGL) FROM CuGrupoLinea c";
            query = em.createQuery(consulta, CuGrupoLinea.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuGrupoLinea> lineasGrupo(String Codigo) {
        List<CuGrupoLinea> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoLinea c JOIN c.codigoGL u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoLinea.class);
            query.setParameter("codigo", Codigo);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
}
