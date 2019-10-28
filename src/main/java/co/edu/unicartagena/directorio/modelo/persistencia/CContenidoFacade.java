/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CContenido;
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
public class CContenidoFacade extends AbstractFacade<CContenido> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CContenidoFacade() {
        super(CContenido.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idContenido) FROM CContenido c";
            query = em.createQuery(consulta, CContenido.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }

    public List<CContenido> getByTipoContenido(String tipo) {
        TypedQuery<CContenido> query = em.createNamedQuery("CContenido.findByTipoContenido", CContenido.class);
        query.setParameter("tipoContenido", tipo);

        List<CContenido> resultado = query.getResultList();
        return resultado;
    }
    
    public List<CContenido> contenidosUsuario(String codigo){
        List<CContenido> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CContenido c JOIN c.idUsuario u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CContenido.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
