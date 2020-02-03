package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import java.io.Serializable;
import java.util.Date;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import org.apache.commons.codec.digest.DigestUtils;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "controladoraForgot")
@RequestScoped
public class ControladoraForgot extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;

    private String correo;
    private Date fechaNacimiento;
    private CSesion selected;

    @PostConstruct
    @Override
    public void init() {
        this.selected = null;
        this.usuario = null;
    }

    public String recuperarContrasenia() {
        FacesContext context = FacesContext.getCurrentInstance();
        String redireccion = null;
        try {
            this.selected = ejbFacade.getByCorreo(correo);
            if (this.selected != null) {
                this.usuario = ejbFacadeUsuario.find(selected.getCodigo());
                if (this.usuario.getFechaNacimiento().equals(DigestUtils.md5Hex(this.fechaNacimiento.toString()))) {
                    ControladorInicial ci = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class);
                    ci.setUsuario(this.usuario);
                    redireccion = "forgotSesion?faces-redirect=true";
                } else {
                    System.out.println(this.fechaNacimiento.toString());
                    FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, "Advertencia", "Datos incorrectos");
                    context.addMessage(null, facesMsg);
                }
            } else {
                FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, "Advertencia", "Datos incorrectos");
                context.addMessage(null, facesMsg);
            }
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error", "Error al recuperar contraseña");
            context.addMessage(null, facesMsg);
        }
        return redireccion;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public CSesion getSelected() {
        return selected;
    }

    public void setSelected(CSesion selected) {
        this.selected = selected;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

}
