/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoIa;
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
public class CuGrupoIaFacade extends AbstractFacade<CuGrupoIa> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoIaFacade() {
        super(CuGrupoIa.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGIA) FROM CuGrupoIa c";
            query = em.createQuery(consulta, CuGrupoIa.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuGrupoIa> gruposIA(int idIA) {
        List<CuGrupoIa> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoIa c JOIN c.idInvestigacionGIA u WHERE u.idIA = :idIA";
            Query query = em.createQuery(consulta, CuGrupoIa.class);
            query.setParameter("idIA", idIA);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

    public List<CuGrupoIa> IAsGrupo(String Codigo) {
        List<CuGrupoIa> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoIa c JOIN c.idGrupoGIA u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoIa.class);
            query.setParameter("codigo", Codigo);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
