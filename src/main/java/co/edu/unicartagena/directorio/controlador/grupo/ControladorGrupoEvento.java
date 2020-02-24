/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.modelo.logica.CuEcGi;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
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
@ManagedBean(name = "controladorGrupoEvento")
@ViewScoped
public class ControladorGrupoEvento extends ControladoraGestionGrupo implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuEcGiFacade ejbFacade;

    private List<CuEcGi> items = null;
    private CuEcGi selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.grupo = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class).getGrupo();
    }

    public List<CuEcGi> getItems() {
        if (this.items == null) {
            this.items = this.ejbFacade.eventosGrupo(this.grupo.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuEcGi> items) {
        this.items = items;
    }

    public CuEcGi getSelected() {
        return selected;
    }

    public void setSelected(CuEcGi selected) {
        this.selected = selected;
    }

    public void eliminar() {
        try {
            this.ejbFacade.remove(selected);
            this.items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento científico eliminado", "Evento científico eliminado del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar evento científico del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
