/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraForgot")
@RequestScoped
public class CControladoraForgot extends ControladorInicial implements Serializable{

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacadeSesion;
    
    private FacesContext context = FacesContext.getCurrentInstance();
    private String contrasenia;
    
    public CControladoraForgot() {
    }
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    public void cambiarContraseña(){
        CSesion sesion = ejbFacadeSesion.find(this.usuario.getCodigo());
        sesion.setContrasenia(contrasenia);
        ejbFacadeSesion.edit(sesion);
        this.cerrarSesion();
    }
    
}
