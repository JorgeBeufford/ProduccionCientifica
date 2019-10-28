package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import java.util.ArrayList;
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
public class CPublicacionBibliograficaFacade extends AbstractFacade<CPublicacionBibliografica> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CPublicacionBibliograficaFacade() {
        super(CPublicacionBibliografica.class);
    }

    public List<CPublicacionBibliografica> articulos() {
        List<CPublicacionBibliografica> resultados = null;
        try {
            TypedQuery<CPublicacionBibliografica> query = em.createNamedQuery("CPublicacionBibliografica.findByPublicacionTipo", CPublicacionBibliografica.class);
            query.setParameter("publicacionTipo", "Articulo");
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }

    public ArrayList<CPublicacionBibliografica> informe(int fechaMin, int fechaMax) {
        List<CPublicacionBibliografica> resultados = new ArrayList<>();
        String consulta;

        try {
            consulta = "SELECT c FROM CPublicacionBibliografica c WHERE (c.anio BETWEEN :anio1 AND :anio2) AND (c.publicacionTipo = :Articulo)";
            Query query = em.createQuery(consulta, CPublicacionBibliografica.class);
            query.setParameter("anio1", fechaMin);
            query.setParameter("anio2", fechaMax);
            query.setParameter("Articulo", "Articulo");
            resultados = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        if (!resultados.isEmpty()) {
            return (ArrayList<CPublicacionBibliografica>) resultados;
        } else {
            return null;
        }
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idPublicacion) FROM CPublicacionBibliografica c";
            query = em.createQuery(consulta, CPublicacionBibliografica.class);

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
