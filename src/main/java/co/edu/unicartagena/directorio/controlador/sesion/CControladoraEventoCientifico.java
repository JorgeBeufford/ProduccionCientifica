/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CEventoCientifico;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraEventoCientifico")
@SessionScoped
public class CControladoraEventoCientifico extends ControladorInicial implements Serializable {
    
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CEventoCientificoFacade ejbFacadeEC;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CEventoCientifico> eventosCientificos = null;
    private CEventoCientifico selected;
    private CEventoCientifico eventoCientifico;
    private boolean renderCreate = true;
    private boolean renderEdit = false;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.eventoCientifico = new CEventoCientifico();
    }
    
    public CEventoCientifico getSelected() {
        return selected;
    }
    
    public void setSelected(CEventoCientifico selected) {
        this.selected = selected;
    }
    
    public List<CEventoCientifico> getEventosCientificos() {
        if (eventosCientificos == null) {
            eventosCientificos = ejbFacadeEC.formacionesAcademicasUsuario(this.usuario.getCodigo());
        }
        return eventosCientificos;
    }
    
    public void setEventosCientificos(List<CEventoCientifico> eventosCientificos) {
        this.eventosCientificos = eventosCientificos;
    }
    
    public CEventoCientifico getEventoCientifico() {
        return eventoCientifico;
    }
    
    public void setEventoCientifico(CEventoCientifico eventoCientifico) {
        this.eventoCientifico = eventoCientifico;
    }
    
    public boolean isRenderCreate() {
        return renderCreate;
    }
    
    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }
    
    public boolean isRenderEdit() {
        return renderEdit;
    }
    
    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }
    
    public void crear() throws ELException{
        this.eventoCientifico.setIdEC(ejbFacadeEC.maximoValor() + 1);
        this.eventoCientifico.setIdUsuarioEC(this.usuario);
        this.ejbFacadeEC.create(eventoCientifico);
        this.eventoCientifico = new CEventoCientifico();
        this.eventosCientificos = null;
        
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El evento cientifico fue creado exitosamente", "El evento cientifico fue creado exitosamente");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }
    
    public void editar() throws ELException{
        this.ejbFacadeEC.edit(selected);
        this.eventosCientificos = null;
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento cientifico actualizado", "Evento cientifico actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() throws ELException{
        this.ejbFacadeEC.remove(selected); 
        this.eventosCientificos = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento cientifico eliminado", "Evento cientifico eliminado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }
}
