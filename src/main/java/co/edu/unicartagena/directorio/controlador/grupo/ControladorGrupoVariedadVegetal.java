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
@ManagedBean(name = "controladorGrupoVariedadVegetal")
@ViewScoped
public class ControladorGrupoVariedadVegetal extends ControladoraGestionGrupo implements Serializable {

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
                if (raza.getIdInvestigacionGIA().getTipoIA().equals("Variedad Vegetal")) {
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
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Variedad vegetal eliminada", "Variedad vegetal eliminada del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar variedad vegetal del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
