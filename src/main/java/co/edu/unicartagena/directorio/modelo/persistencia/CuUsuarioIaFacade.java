/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIa;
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
public class CuUsuarioIaFacade extends AbstractFacade<CuUsuarioIa> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioIaFacade() {
        super(CuUsuarioIa.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUIA) FROM CuUsuarioIa c";
            query = em.createQuery(consulta, CuUsuarioIa.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioIa> investigacionesAnimalUsuario(String codigo){
        List<CuUsuarioIa> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioIa c JOIN c.idUsuarioUIA u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioIa.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioIa> usuariosInvestigacionAnimal(int idIA){
        List<CuUsuarioIa> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioIa c JOIN c.idInvestigacionUIA u WHERE u.idIA = :idIA";
            Query query = em.createQuery(consulta, CuUsuarioIa.class);
            query.setParameter("idIA", idIA);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
