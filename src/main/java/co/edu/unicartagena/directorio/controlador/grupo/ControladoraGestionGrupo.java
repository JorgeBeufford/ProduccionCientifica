/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.grupo;

import co.edu.unicartagena.directorio.controlador.sesion.ControladorInicial;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CLinea;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;

import javax.faces.bean.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladoraGestionGrupo")
@SessionScoped
public class ControladoraGestionGrupo extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGI;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoLineaFacade ejbFacadeGrupoLinea;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CLineaFacade ejbFacadeLinea;

    protected CGrupoDeInvestigacion grupo;
    private List<CuUsuarioGi> miembros = null;
    private List<CuGrupoLinea> unionesGL = null;
    private List<CUsuario> usuariosDisponibles = null;
    private CuGrupoLinea linea;
    private CLinea lineaDeInvestigacion;
    private CuUsuarioGi miembro;
    private List<String> cargos = null;
    private CUsuario salvador;
    private String cargoSalvador;

    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.lineaDeInvestigacion = new CLinea();
    }

    public void editar() {
        try {
            this.ejbFacade.edit(grupo);
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Información del grupo actualizada", "Grupo actualizado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible actualizar información del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }

    }

    public List<CuUsuarioGi> getMiembros() {
        if (this.miembros == null) {
            this.miembros = ejbFacadeUsuarioGI.findAll();
            int i = 0;
            while (i < this.miembros.size()) {
                if (!this.miembros.get(i).getCodigoGI().getCodigo().equals(this.grupo.getCodigo())) {
                    this.miembros.remove(i);
                } else {
                    i++;
                }
            }
        }
        return miembros;
    }

    public void setMiembros(List<CuUsuarioGi> miembros) {
        this.miembros = miembros;
    }

    public List<CuGrupoLinea> getUnionesGL() {
        if (this.unionesGL == null) {
            this.unionesGL = ejbFacadeGrupoLinea.findAll();
            int i = 0;
            while (i < this.unionesGL.size()) {
                if (!this.unionesGL.get(i).getCodigoGL().getCodigo().equals(this.grupo.getCodigo())) {
                    this.unionesGL.remove(i);
                } else {
                    i++;
                }
            }
        }
        return unionesGL;
    }

    public void setUnionesGL(List<CuGrupoLinea> unionesGL) {
        this.unionesGL = unionesGL;
    }

    public List<String> getCargos() {
        if (this.cargos == null) {
            this.cargos = new ArrayList<>();
            this.cargos.add("Integrante");
            this.cargos.add("Estudiante");
            this.cargos.add("Lider");

            try {
                for (CuUsuarioGi item : this.getMiembros()) {
                    if (item.getCargo().equals("Lider")) {
                        this.cargos.remove("Lider");
                    }
                }
            } catch (NullPointerException e) {

            }
        }
        return cargos;
    }

    public void setCargos(List<String> cargos) {
        this.cargos = cargos;
    }

    public void editarCargo() {
        this.ejbFacadeUsuarioGI.edit(miembro);
    }

    public List<CUsuario> getUsuariosDisponibles() {
        if (this.usuariosDisponibles == null) {
            this.usuariosDisponibles = ejbFacadeUsuario.findAll();
            this.usuariosDisponibles.remove(this.usuario);
            this.usuariosDisponibles.remove(this.ejbFacadeUsuario.find("123456789"));
            for (CuUsuarioGi item : ejbFacadeUsuarioGI.findAll()) {
                if (item.getCodigoGI().getCodigo().equals(this.grupo.getCodigo())) {
                    if (this.usuariosDisponibles.contains(item.getCodigoUsuario())) {
                        this.usuariosDisponibles.remove(item.getCodigoUsuario());
                    }
                }
            }
        }
        return usuariosDisponibles;
    }

    public void setUsuariosDisponibles(List<CUsuario> usuariosDisponibles) {
        this.usuariosDisponibles = usuariosDisponibles;
    }

    public void insertarLinea() {
        try {
            this.lineaDeInvestigacion.setIdLinea(ejbFacadeLinea.maximoValor() + 1);
            this.ejbFacadeLinea.create(lineaDeInvestigacion);
            this.linea = new CuGrupoLinea();
            this.linea.setIdGL(ejbFacadeGrupoLinea.maximoValor() + 1);
            this.linea.setIdLineaGL(lineaDeInvestigacion);
            this.linea.setCodigoGL(grupo);
            this.ejbFacadeGrupoLinea.create(linea);            
            this.linea = new CuGrupoLinea();
            this.lineaDeInvestigacion = new CLinea();
            this.unionesGL = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Línea agregada", "Línea agregada al grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible agregar nueva línea al grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public void eliminarLinea() {
        try {
            this.ejbFacadeGrupoLinea.remove(this.linea);
            this.unionesGL = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Línea Eliminada", "Línea eliminada del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar línea del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public void nuevoMiembro() {
        try {
            this.ejbFacadeUsuarioGI.create(new CuUsuarioGi(ejbFacadeUsuarioGI.maximoValor() + 1, this.grupo, this.salvador, this.cargoSalvador));
            this.miembro = new CuUsuarioGi();
            this.miembros = null;
            this.usuariosDisponibles = null;
            this.cargos = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Nuevo miembro agregado", "Nuevo miembro agregado al grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible agregar miembro al grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public void eliminarMiembro() {
        try {
            this.ejbFacadeUsuarioGI.remove(miembro);
            this.miembros = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Miembro eliminado", "Miembro eliminado del grupo");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Lo sentimos", "No es posible eliminar miembro del grupo");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public CLinea getLineaDeInvestigacion() {
        return lineaDeInvestigacion;
    }

    public void setLineaDeInvestigacion(CLinea lineaDeInvestigacion) {
        this.lineaDeInvestigacion = lineaDeInvestigacion;
    }

    public CuUsuarioGi getMiembro() {
        return miembro;
    }

    public void setMiembro(CuUsuarioGi miembro) {
        this.miembro = miembro;
    }

    public CGrupoDeInvestigacion getGrupo() {
        return grupo;
    }

    public void setGrupo(CGrupoDeInvestigacion grupo) {
        this.grupo = grupo;
    }

    public CuGrupoLinea getLinea() {
        return linea;
    }

    public void setLinea(CuGrupoLinea linea) {
        this.linea = linea;
    }

    public CUsuario getSalvador() {
        return salvador;
    }

    public void setSalvador(CUsuario salvador) {
        this.salvador = salvador;
    }

    public String getCargoSalvador() {
        return cargoSalvador;
    }

    public void setCargoSalvador(String cargoSalvador) {
        this.cargoSalvador = cargoSalvador;
    }
}
