/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CReconocimiento;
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
public class CReconocimientoFacade extends AbstractFacade<CReconocimiento> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CReconocimientoFacade() {
        super(CReconocimiento.class);
    }

    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idReconocimiento) FROM CReconocimiento c";
            query = em.createQuery(consulta, CReconocimiento.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CReconocimiento> reconocimientosUsuario(String codigo){
        List<CReconocimiento> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CReconocimiento c JOIN c.idUsuarioR u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CReconocimiento.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();

        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
}
