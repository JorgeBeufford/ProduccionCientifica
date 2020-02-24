package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.controlador.grupo.ControladoraGestionGrupo;
import co.edu.unicartagena.directorio.modelo.logica.CSesion;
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
@ManagedBean(name = "controladorLogin")
@RequestScoped
public class ControladorLogin extends ControladorInicial implements Serializable {
    
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB    
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGrupo;
    private CSesion selected;
    
    @PostConstruct
    @Override
    public void init() {
        this.selected = new CSesion();
        this.usuario = null;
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
    
    public String iniciarSesion() {
        CSesion sesion = null;
        String redireccion = null;
        FacesContext context = FacesContext.getCurrentInstance();
        try {
            sesion = ejbFacade.iniciarSesion(selected);
            if (sesion != null) {
                
                this.usuario = ejbFacadeUsuario.find(sesion.getCodigo());
//                context.getExternalContext().getSessionMap().put(usuario.getCodigo(), usuario);
                ControladorInicial ci = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class);
                ci.setUsuario(usuario);
                if (ci.getUsuario().getAdministra() == 0) {
                    if (this.ejbFacadeUsuarioGrupo.grupoLider(this.usuario) != null) {
                        ControladoraGestionGrupo cgg = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class);
                        cgg.setGrupo(this.ejbFacadeUsuarioGrupo.grupoLider(this.usuario).getCodigoGI());
                    }
                    redireccion = "Investigador/inicio?faces-redirect=true";
                } else if (ci.getUsuario().getAdministra() == 1) {
                    redireccion = "Administracion/inicio?faces-redirect=true";
                }
            } else {
                FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, "Advertencia", "Correo o contraseña incorrecta");
                context.addMessage(null, facesMsg);
            }
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error", "Error al iniciar sesión");
            context.addMessage(null, facesMsg);
        }
        return redireccion;
    }
}
