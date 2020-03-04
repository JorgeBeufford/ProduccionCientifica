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
import java.util.Arrays;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.Visibility;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraInformeContenidoImpreso")
@ViewScoped
public class CControladoraInformeContenidoImpreso extends ControladorInicial implements Serializable  {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CContenidoFacade ejbFacade;
    
    private List<CContenido> items = null;
    private List<Boolean> list;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = FacesContext.getCurrentInstance().getApplication().evaluateExpressionGet(FacesContext.getCurrentInstance(), "#{controladorInicial}", ControladorInicial.class).getUsuario();
        list = Arrays.asList(true, true, true, true, true, true, true, true, true, true, true);
    }

    public List<CContenido> getItems() {
        if (items == null) {
            items = ejbFacade.getByTipoContenido("Impreso");
        }
        return items;
    }

    public void setItems(List<CContenido> items) {
        this.items = items;
    }
    
    public void onToggle(ToggleEvent e) {
        list.set((Integer) e.getData(), e.getVisibility() == Visibility.VISIBLE);
    }

    public List<Boolean> getList() {
        return list;
    }

    public void setList(List<Boolean> list) {
        this.list = list;
    }
    
}
