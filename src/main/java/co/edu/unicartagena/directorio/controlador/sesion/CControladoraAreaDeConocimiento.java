/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEspecialidad;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraAreaDeConocimiento")
@SessionScoped
public class CControladoraAreaDeConocimiento extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioEspecialidadFacade ejbFacadeUsuarioEspecialidad;

    private FacesContext context = FacesContext.getCurrentInstance();
    private CuUsuarioEspecialidad selected;
    private List<CuUsuarioEspecialidad> items = null;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.especialidades = new ArrayList<>();
    }

    public List<CuUsuarioEspecialidad> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioEspecialidad.especializacioneUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioEspecialidad> items) {
        this.items = items;
    }

    public void crear() {
        for (CEspecialidad especialidade : especialidades) {
            this.ejbFacadeUsuarioEspecialidad.create(new CuUsuarioEspecialidad(this.ejbFacadeUsuarioEspecialidad.maximoValor() + 1, usuario, especialidade));
        }
        this.items = null;
        this.especialidades = new ArrayList<>();
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Área agregada", "Área agregada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        this.ejbFacadeUsuarioEspecialidad.remove(selected);
        this.selected = null;
        this.items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Área eliminada", "Área eliminada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public CuUsuarioEspecialidad getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioEspecialidad selected) {
        this.selected = selected;
    }    
}
