/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuTutoriaGrupo;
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
public class CuTutoriaGrupoFacade extends AbstractFacade<CuTutoriaGrupo> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuTutoriaGrupoFacade() {
        super(CuTutoriaGrupo.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idTG) FROM CuTutoriaGrupo c";
            query = em.createQuery(consulta, CuTutoriaGrupo.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuTutoriaGrupo> gruposTutoria(int id) {
        List<CuTutoriaGrupo> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuTutoriaGrupo c JOIN c.idTutoriaTG u WHERE u.idTutoria = :id";
            Query query = em.createQuery(consulta, CuTutoriaGrupo.class);
            query.setParameter("id", id);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }    
    
    public List<CuTutoriaGrupo> tutoriasGrupo(String Codigo) {
        List<CuTutoriaGrupo> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuTutoriaGrupo c JOIN c.idGrupoTG u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuTutoriaGrupo.class);
            query.setParameter("codigo", Codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
}
