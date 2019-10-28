package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorRegistro")
@RequestScoped
public class ControladorRegistro extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacade;
    private CSesion selected;

    @PostConstruct
    @Override
    public void init() {
        selected = new CSesion();
    }

    public CSesion getSelected() {
        return selected;
    }

    public void setSelected(CSesion selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public CSesionFacade getFacade() {
        return ejbFacade;
    }

    public void prepareCreate() {
        FacesContext context = FacesContext.getCurrentInstance();
        this.usuario = new CUsuario();
        usuario.setCorreoInstitucional(selected.getCorreo());
        usuario.setAdministra(0);
        ControladorFormularioRegistro cfr = context.getApplication().evaluateExpressionGet(context, "#{controladorFormularioRegistro}", ControladorFormularioRegistro.class);
        cfr.setSelected(usuario);
        cfr.setSesion(selected);
//        EnviarMail mail = new EnviarMail();
//        mail.submitEmail();
        initializeEmbeddableKey();
    }

    public String registro() {
        CSesion sesion = null;
        String redireccion = null;
        try {
            sesion = ejbFacade.getByCorreo(selected.getCorreo());
            if (sesion == null) {
                prepareCreate();
                redireccion = "formularioRegistro?faces-redirect=true";
            } else {
                FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, "Advertencia", "Correo institucional ya existente");
                FacesContext.getCurrentInstance().addMessage(null, facesMsg);
            }
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error", "Error al realizar registro");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
        return redireccion;
    }
}
