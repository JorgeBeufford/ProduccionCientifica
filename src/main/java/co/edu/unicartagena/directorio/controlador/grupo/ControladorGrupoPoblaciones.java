/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoIa;
import java.io.Serializable;
import java.util.ArrayList;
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
@ManagedBean(name = "controladorGrupoPoblaciones")
@ViewScoped
public class ControladorGrupoPoblaciones extends ControladoraGestionGrupo implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoIaFacade ejbFacadeGrupoIA;

    private List<CuGrupoIa> items = null;
    private CuGrupoIa selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.grupo = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class).getGrupo();
    }

    public List<CuGrupoIa> getItems() {
        if (this.items == null) {
            this.items = new ArrayList<>();
            for (CuGrupoIa raza : this.ejbFacadeGrupoIA.IAsGrupo(this.grupo.getCodigo())) {
                if (raza.getIdInvestigacionGIA().getTipoIA().equals("Población Mejorada")) {
                    this.items.add(raza);
                }
            }
        }
        return items;
    }

    public void setItems(List<CuGrupoIa> items) {
        this.items = items;
    }

    public CuGrupoIa getSelected() {
        return selected;
    }

    public void setSelected(CuGrupoIa selected) {
        this.selected = selected;
    }

    public void eliminar() {
        try {
            this.ejbFacadeGrupoIA.remove(selected);
            this.items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Población mejorada eliminada", "Población mejorada eliminada del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar población mejorada del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
