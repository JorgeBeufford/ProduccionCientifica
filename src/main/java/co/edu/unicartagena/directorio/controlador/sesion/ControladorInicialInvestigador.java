/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.controlador.grupo.ControladoraGestionGrupo;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "controladorInicialInvestigador")
@SessionScoped
public class ControladorInicialInvestigador extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGrupo;

    private CuUsuarioGi miembro;
    private List<CuUsuarioGi> gruposUsuario = null;
    private List<String> cargos;
    private String nuevoCargo;

    @PostConstruct
    @Override
    public void init() {
        FacesContext context = FacesContext.getCurrentInstance();
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        try {
            if (this.usuario.getCSesion().getPrimeraSesion()) {
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Usuario registrado", "Bienvenido " + this.usuario.getNombres()));
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Usuario registrado", "Bienvenido " + this.usuario.getNombres()));
            }
        } catch (NullPointerException e) {

        }
    }

    public List<String> getCargos() {
        this.cargos = new ArrayList<>();
        this.cargos.add("Integrante");
        this.cargos.add("Estudiante");
        this.cargos.add("Lider");

        return this.cargos;
    }

    public void setCargos(List<String> cargos) {
        this.cargos = cargos;
    }

    public void editarCargo(CuUsuarioGi gruposUsuario1) throws InterruptedException {
        FacesContext context = FacesContext.getCurrentInstance();
        ControladoraGestionGrupo cgg = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class);
        if (this.nuevoCargo.equals("Lider")) {
            if ((this.ejbFacadeUsuarioGrupo.grupoLider(gruposUsuario1.getCodigoGI()) == null) && (this.ejbFacadeUsuarioGrupo.grupoLider(this.usuario) == null)) {
                gruposUsuario1.setCargo(this.nuevoCargo);
                this.ejbFacadeUsuarioGrupo.edit(gruposUsuario1);
                this.gruposUsuario = null;
                this.nuevoCargo = new String();
                cgg.setGrupo(gruposUsuario1.getCodigoGI());
                context.getPartialViewContext().getRenderIds().add("foo:bar");
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Cargo actualizado", "Cargo actualizado"));
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Cargo actualizado", "Cargo actualizado"));
            } else {
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_FATAL, "No puede ser líder de este grupo de investigación", "El grupo ya tiene líder o usted ya es líder de un grupo"));
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_FATAL, "No puede ser líder de este grupo de investigación", "El grupo ya tiene líder o usted ya es líder de un grupo"));
            }
        } else {
            gruposUsuario1.setCargo(this.nuevoCargo);
            this.ejbFacadeUsuarioGrupo.edit(gruposUsuario1);
            this.gruposUsuario = null;
            this.nuevoCargo = new String();
            if (cgg.getGrupo().equals(gruposUsuario1.getCodigoGI())) {
                cgg.setGrupo(null);
            }
            context.getPartialViewContext().getRenderIds().add("foo:bar");
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Cargo actualizado", "Cargo actualizado"));
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Cargo actualizado", "Cargo actualizado"));
        }
    }

    public CuUsuarioGi getMiembro() {
        return miembro;
    }

    public void setMiembro(CuUsuarioGi miembro) {
        this.miembro = miembro;
    }

    public List<CuUsuarioGi> getGruposUsuario() {
        try {
            if (this.gruposUsuario == null) {
                this.gruposUsuario = this.ejbFacadeUsuarioGrupo.gruposUsuario(this.usuario.getCodigo());
            }
        } catch (NullPointerException e) {
        }
        return gruposUsuario;
    }

    public void setGruposUsuario(List<CuUsuarioGi> gruposUsuario) {
        this.gruposUsuario = gruposUsuario;
    }

    public String getNuevoCargo() {
        return nuevoCargo;
    }

    public void setNuevoCargo(String nuevoCargo) {
        this.nuevoCargo = nuevoCargo;
    }
}
