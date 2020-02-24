/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPatente;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorGrupoPatente")
@ViewScoped
public class ControladorGrupoPatente extends ControladoraGestionGrupo implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPatenteFacade ejbFacade;

    private List<CuGrupoPatente> items = null;
    private CuGrupoPatente selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.grupo = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class).getGrupo();
    }

    public List<CuGrupoPatente> getItems() {
        if (this.items == null) {
            this.items = this.ejbFacade.patentesGrupo(this.grupo.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuGrupoPatente> items) {
        this.items = items;
    }

    public CuGrupoPatente getSelected() {
        return selected;
    }

    public void setSelected(CuGrupoPatente selected) {
        this.selected = selected;
    }

    public void eliminar() {
        try {
            this.ejbFacade.remove(selected);
            this.items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Patente eliminada", "Patente eliminada del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar patente del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

}
