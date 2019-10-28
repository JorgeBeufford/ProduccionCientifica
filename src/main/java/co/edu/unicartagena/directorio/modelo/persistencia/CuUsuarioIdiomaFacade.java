/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIdioma;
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
public class CuUsuarioIdiomaFacade extends AbstractFacade<CuUsuarioIdioma> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioIdiomaFacade() {
        super(CuUsuarioIdioma.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUI) FROM CuUsuarioIdioma c";
            query = em.createQuery(consulta, CuUsuarioIdioma.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioIdioma> idiomasUsuario(String codigo){
        List<CuUsuarioIdioma> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioIdioma c JOIN c.idUsuarioUI u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioIdioma.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
