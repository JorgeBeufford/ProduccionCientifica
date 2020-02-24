/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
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
public class CuUsuarioGiFacade extends AbstractFacade<CuUsuarioGi> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CuUsuarioGiFacade() {
        super(CuUsuarioGi.class);
    }
    
    public int maximoValor() {
        String consulta;
        Query query;
        try {
            consulta = "SELECT MAX(c.idUGI) FROM CuUsuarioGi c";
            query = em.createQuery(consulta, CuUsuarioGi.class);

        } catch (Exception e) {
            throw e;
        }
        if (query.getSingleResult() != null) {
            return (int) query.getSingleResult();
        } else {
            return 0;
        }
    }
    
    public List<CuUsuarioGi> gruposUsuario(String codigo) {
        List<CuUsuarioGi> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioGi c JOIN c.codigoUsuario u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioGi.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }
    
    public List<CuUsuarioGi> usuariosGrupo(String codigo) {
        List<CuUsuarioGi> resultados = null;
        String consulta;
        try {
            consulta = "SELECT c FROM CuUsuarioGi c JOIN c.codigoGI u WHERE u.codigo = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioGi.class);
            query.setParameter("codigo", codigo);
            resultados= query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return resultados;
    }    
    
    public CuUsuarioGi grupoLider(CUsuario usuario){
        
        CuUsuarioGi usuarioGI = null;
        
        String consulta;
        try {
            consulta = "FROM CuUsuarioGi c WHERE c.cargo LIKE :lider AND c.codigoUsuario = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioGi.class);
            query.setParameter("lider", "Lider");
            query.setParameter("codigo", usuario);

            List<CuUsuarioGi> resultado = query.getResultList();
            if (!resultado.isEmpty()) {
                usuarioGI = resultado.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return usuarioGI;
    }
    
    public CuUsuarioGi grupoLider(CGrupoDeInvestigacion grupo){
        
        CuUsuarioGi usuarioGI = null;
        
        String consulta;
        try {
            consulta = "FROM CuUsuarioGi c WHERE c.cargo LIKE :lider AND c.codigoGI = :codigo";
            Query query = em.createQuery(consulta, CuUsuarioGi.class);
            query.setParameter("lider", "Lider");
            query.setParameter("codigo", grupo);

            List<CuUsuarioGi> resultado = query.getResultList();
            if (!resultado.isEmpty()) {
                usuarioGI = resultado.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return usuarioGI;
    }
}
