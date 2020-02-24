/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.controlador.sesion.IControladora;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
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
@ManagedBean(name = "controladorGrupoArticulo")
@ViewScoped
public class ControladorGrupoArticulo extends ControladoraGestionGrupo implements Serializable, IControladora {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPublicacionFacade ejbFacadeGrupoPublicacion;

    private List<CuGrupoPublicacion> items = null;
    private CuGrupoPublicacion selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.grupo = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class).getGrupo();
    }

    public List<CuGrupoPublicacion> getItems() {
        if (this.items == null) {
            this.items = new ArrayList<>();
            for (CuGrupoPublicacion articulo : this.ejbFacadeGrupoPublicacion.publicacionesGrupo(this.grupo.getCodigo())) {
                if (articulo.getIdPublicacionGP().getPublicacionTipo().equals("Articulo")) {
                    items.add(articulo);
                }
            }
        }
        return items;
    }

    public void setItems(List<CuGrupoPublicacion> items) {
        this.items = items;
    }

    public CuGrupoPublicacion getSelected() {
        return selected;
    }

    public void setSelected(CuGrupoPublicacion selected) {
        this.selected = selected;
    }

    public void eliminar() {
        try {
            this.ejbFacadeGrupoPublicacion.remove(selected);
            this.items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Artículo eliminado", "Artículo eliminado del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar artículo del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

}
