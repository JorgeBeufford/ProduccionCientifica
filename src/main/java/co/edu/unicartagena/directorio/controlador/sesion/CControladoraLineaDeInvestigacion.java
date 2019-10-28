package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CLinea;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioLinea;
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
@Named(value = "cControladoraLineaDeInvestigacion")
@SessionScoped
public class CControladoraLineaDeInvestigacion extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioLineaFacade ejbFacadeUsuarioLinea;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CLineaFacade ejbFacade;

    private CLinea linea;
    private CLinea selected;
    private CuUsuarioLinea usuarioLinea;
    private List<CuUsuarioLinea> items = null;
    private List<CLinea> lineas = null;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.linea = new CLinea();
        this.usuarioLinea = new CuUsuarioLinea();
    }

    public void crear() {
        this.linea.setIdLinea(this.ejbFacade.maximoValor() + 1);
        this.ejbFacade.create(linea);

        this.usuarioLinea.setIdUL(ejbFacadeUsuarioLinea.maximoValor() + 1);
        this.usuarioLinea.setIdLineaUL(linea);
        this.usuarioLinea.setIdUsuarioUL(this.usuario);
        this.ejbFacadeUsuarioLinea.create(usuarioLinea);

        this.linea = new CLinea();
        this.usuarioLinea = new CuUsuarioLinea();
        this.items = null;
        
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Linea agregada", "Linea agregada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacade.edit(selected);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Linea editada", "Linea editada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        this.ejbFacade.remove(selected);
        this.items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Linea eiiminada", "Linea eliminada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public CuUsuarioLinea getUsuarioLinea() {
        return usuarioLinea;
    }

    public void setUsuarioLinea(CuUsuarioLinea usuarioLinea) {
        this.usuarioLinea = usuarioLinea;
    }

    public List<CuUsuarioLinea> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioLinea.lineasUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public List<CLinea> getLineas() {
        this.lineas = new ArrayList<>();
        for (CuUsuarioLinea uniones : this.getItems()) {
            lineas.add(uniones.getIdLineaUL());
        }
        return lineas;
    }

    public void setLineas(List<CLinea> lineas) {
        this.lineas = lineas;
    }

    public void setItems(List<CuUsuarioLinea> items) {
        this.items = items;
    }

    public FacesContext getContext() {
        return context;
    }

    public void setContext(FacesContext context) {
        this.context = context;
    }

    public CLinea getLinea() {
        return linea;
    }

    public void setLinea(CLinea linea) {
        this.linea = linea;
    }

    public CLinea getSelected() {
        return selected;
    }

    public void setSelected(CLinea selected) {
        this.selected = selected;
    }

}
