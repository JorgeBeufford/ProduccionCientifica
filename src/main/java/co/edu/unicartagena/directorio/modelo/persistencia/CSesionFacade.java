/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import org.apache.commons.codec.digest.DigestUtils;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Stateless
public class CSesionFacade extends AbstractFacade<CSesion> {

    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CSesion getByCorreo(String correo){
        TypedQuery<CSesion> query = em.createNamedQuery("CSesion.findByCorreo", CSesion.class);
        query.setParameter("correo", correo);
        
        List<CSesion> resultado=query.setMaxResults(1).getResultList();
        if(!resultado.isEmpty()){
            return resultado.get(0);
        }
        return null;
    }
    public CSesion iniciarSesion(CSesion se) {
        
        se.setContrasenia(DigestUtils.md5Hex(se.getContrasenia()));
        CSesion sesion = null;
        String consulta;

        try {
            consulta = "FROM CSesion c WHERE c.correo = ?1 AND c.contrasenia = ?2";
            Query query = em.createQuery(consulta, CSesion.class);
            query.setParameter(1, se.getCorreo());
            query.setParameter(2, se.getContrasenia());

            List<CSesion> resultado = query.getResultList();
            if (!resultado.isEmpty()) {
                sesion = resultado.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return sesion;
    }

    public CSesionFacade() {
        super(CSesion.class);
    }

}
