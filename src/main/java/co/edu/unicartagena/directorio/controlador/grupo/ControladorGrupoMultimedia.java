/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoContenido;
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
@ManagedBean(name = "controladorGrupoMultimedia")
@ViewScoped
public class ControladorGrupoMultimedia extends ControladoraGestionGrupo implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoContenidoFacade ejbFacadeGrupoContenido;

    private List<CuGrupoContenido> items = null;
    private CuGrupoContenido selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.grupo = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class).getGrupo();
    }

    public List<CuGrupoContenido> getItems() {
        if (this.items == null) {
            this.items = new ArrayList<>();
            for (CuGrupoContenido impreso : this.ejbFacadeGrupoContenido.contenidosGrupo(this.grupo.getCodigo())) {
                if (impreso.getIdContenidoGC().getTipoContenido().equals("Multimedia")) {
                    this.items.add(impreso);
                }
            }
        }
        return items;
    }

    public void setItems(List<CuGrupoContenido> items) {
        this.items = items;
    }

    public CuGrupoContenido getSelected() {
        return selected;
    }

    public void setSelected(CuGrupoContenido selected) {
        this.selected = selected;
    }

    public void eliminar() {
        try {
            this.ejbFacadeGrupoContenido.remove(selected);
            this.items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Contenido multimedia eliminado", "Contenido multimedia eliminado del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar contenido multimedia del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
