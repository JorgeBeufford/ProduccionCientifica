/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CContenido;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraInformeContenidoMultimedia")
@SessionScoped
public class CControladoraInformeContenidoMultimedia extends ControladorInicial implements Serializable  {


    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CContenidoFacade ejbFacade;
    private List<CContenido> items = null;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = FacesContext.getCurrentInstance().getApplication().evaluateExpressionGet(FacesContext.getCurrentInstance(), "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public List<CContenido> getItems() {
        if (items == null) {
            items = ejbFacade.getByTipoContenido("Multimedia");
        }
        return items;
    }

    public void setItems(List<CContenido> items) {
        this.items = items;
    }
    
}
