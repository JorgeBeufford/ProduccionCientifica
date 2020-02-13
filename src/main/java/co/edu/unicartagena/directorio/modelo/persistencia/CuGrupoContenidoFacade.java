/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoContenido;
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
public class CuGrupoContenidoFacade extends AbstractFacade<CuGrupoContenido> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuGrupoContenidoFacade() {
        super(CuGrupoContenido.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idGC) FROM CuGrupoContenido c";
            query = em.createQuery(consulta, CuGrupoContenido.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuGrupoContenido> gruposContenido(int id) {
        List<CuGrupoContenido> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoContenido c JOIN c.idContenidoGC u WHERE u.idContenido = :id";
            Query query = em.createQuery(consulta, CuGrupoContenido.class);
            query.setParameter("id", id);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuGrupoContenido> contenidosGrupo(String codigo) {
        List<CuGrupoContenido> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuGrupoContenido c JOIN c.idGrupoGC u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuGrupoContenido.class);
            query.setParameter("codigo", codigo);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

}
