/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CFormacionAcademica;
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
public class CFormacionAcademicaFacade extends AbstractFacade<CFormacionAcademica> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CFormacionAcademicaFacade() {
        super(CFormacionAcademica.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idFormacion) FROM  CFormacionAcademica c";
            query = em.createQuery(consulta, CFormacionAcademica.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CFormacionAcademica> formacionesAcademicasUsuario(String codigo){
        List<CFormacionAcademica> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CFormacionAcademica c JOIN c.idUsuarioFA u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CFormacionAcademica.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
