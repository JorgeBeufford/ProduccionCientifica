/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import java.io.IOException;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import org.apache.commons.codec.digest.DigestUtils;
import org.primefaces.PrimeFaces;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraForgot")
@SessionScoped
public class CControladoraForgot extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacadeSesion;

    private FacesContext context = FacesContext.getCurrentInstance();
    private CSesion sesion;
    private String contra;

    public CControladoraForgot() {
    }

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.sesion = this.usuario.getCSesion();
    }

    public CSesion getSesion() {
        return sesion;
    }

    public void setSesion(CSesion sesion) {
        this.sesion = sesion;
    }

    public void cambiarContraseña() throws InterruptedException {
        this.sesion.setContrasenia(DigestUtils.md5Hex(this.sesion.getContrasenia()));
        ejbFacadeSesion.edit(this.sesion);
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Contraseña cambiada", "Por favor vuelva a iniciar sesión");
        PrimeFaces.current().dialog().showMessageDynamic(message);
//        Thread.sleep(4000);
        this.cerrarSesion();
    }

    public void cancelar() {
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect("index");
        } catch (IOException ex) {
            Logger.getLogger(CControladoraForgot.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

}
