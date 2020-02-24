/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEc;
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
public class CuUsuarioEcFacade extends AbstractFacade<CuUsuarioEc> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioEcFacade() {
        super(CuUsuarioEc.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUEC) FROM CuUsuarioEc c";
            query = em.createQuery(consulta, CuUsuarioEc.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CuUsuarioEc> eventosUsuario(String codigo) {
        List<CuUsuarioEc> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioEc c JOIN c.idUsuarioUEC u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioEc.class);
            query.setParameter("codigo", codigo);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

    public List<CuUsuarioEc> usuariosEvento(int idEC) {
        List<CuUsuarioEc> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioEc c JOIN c.idEventoEC u WHERE u.idEC = :idEC";
            Query query = em.createQuery(consulta, CuUsuarioEc.class);
            query.setParameter("idEC", idEC);
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

}
