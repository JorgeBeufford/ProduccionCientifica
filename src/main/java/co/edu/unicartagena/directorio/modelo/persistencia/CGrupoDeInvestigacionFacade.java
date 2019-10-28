/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.modelo.persistencia;

import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Stateless
public class CGrupoDeInvestigacionFacade extends AbstractFacade<CGrupoDeInvestigacion> {
    @PersistenceContext(unitName = "vicerrectoriaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CGrupoDeInvestigacionFacade() {
        super(CGrupoDeInvestigacion.class);
    }
    
}
