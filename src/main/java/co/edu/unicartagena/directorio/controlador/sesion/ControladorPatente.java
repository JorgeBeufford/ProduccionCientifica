/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CPatente;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPatente;
import co.edu.unicartagena.directorio.modelo.logica.CuPatenteEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPatente;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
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
@ManagedBean(name = "controladorPatente")
@SessionScoped
public class ControladorPatente extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CPatenteFacade ejbFacadePatente;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPatenteFacade ejbFacadeGrupoPatente;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuPatenteEspecialidadFacade ejbFacadePatenteEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPatenteFacade ejbFacadeUsuarioPatente;

    private List<CuUsuarioPatente> items = null;
    private CuUsuarioPatente selected;
    private CPatente patente;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> inventores;
    private String coautoresExternos;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.patente = new CPatente();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.inventores = new ArrayList<>();
    }

    public void crear() {
        if (inventores == null) {
            inventores = new ArrayList<>();
        }
        inventores.add(this.usuario);

        String Inventores = "";
        for (int i = 0; i < inventores.size(); i++) {
            Inventores = Inventores.concat(inventores.get(i).getNombreCitaciones());
            if (i != inventores.size() - 1) {
                Inventores = Inventores.concat(", ");
            }
        }
        
        if ((this.patente.getCoautoresExt() != null) && (!this.patente.getCoautoresExt().equals(""))) {
            Inventores += ", " + patente.getCoautoresExt();
        }
        
        this.patente.setInventores(Inventores);

        this.ejbFacadePatente.create(patente);

        for (CUsuario inventor : inventores) {
            this.ejbFacadeUsuarioPatente.create(new CuUsuarioPatente(this.ejbFacadeUsuarioPatente.maximoValor() + 1, inventor, patente));
        }

        for (CEspecialidad especialidad : this.especialidades) {
            this.ejbFacadePatenteEspecialidad.create(new CuPatenteEspecialidad(this.ejbFacadePatenteEspecialidad.maximoValor() + 1, especialidad, patente));
        }

        for (CGrupoDeInvestigacion grupo : this.grupos) {
            this.ejbFacadeGrupoPatente.create(new CuGrupoPatente(this.ejbFacadeGrupoPatente.maximoValor() + 1, grupo, patente));
        }

        this.patente = new CPatente();
        this.especialidades = new ArrayList<>();
        this.inventores = new ArrayList<>();
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Patente registrada", "Patente registrada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacadePatente.edit(this.selected.getIdPatentePU());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Patente actualizada", "Patente actualizada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        try {
            this.ejbFacadeUsuarioPatente.remove(selected);
            CPatente producto = this.ejbFacadePatente.find(this.selected.getIdPatentePU().getNumPatente());

            List<CuUsuarioPatente> usuarioPatente = this.ejbFacadeUsuarioPatente.usuariosPatente(selected.getIdPatentePU().getNumPatente());

            if (!usuarioPatente.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioPatente.size(); i++) {
                    NuevosCoautores += usuarioPatente.get(i).getIdUsuarioPU().getNombreCitaciones();
                    if (i != usuarioPatente.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setInventores(NuevosCoautores);
                this.ejbFacadePatente.edit(producto);
            } else {
                for (CuPatenteEspecialidad cuPatenteEspecialidadList : this.ejbFacadePatenteEspecialidad.especialidadesPatente(producto.getNumPatente())) {
                    this.ejbFacadePatenteEspecialidad.remove(cuPatenteEspecialidadList);
                }
                
                for (CuGrupoPatente cuGrupoPatenteList : this.ejbFacadeGrupoPatente.gruposPatente(producto.getNumPatente())) {
                    this.ejbFacadeGrupoPatente.remove(cuGrupoPatenteList);
                }
                this.ejbFacadePatente.remove(producto);
            }            
            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Patente eliminada", "Patente eliminada");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar producto", "No es posible eliminar producto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public List<CUsuario> getInventores() {
        return inventores;
    }

    public void setInventores(List<CUsuario> inventores) {
        this.inventores = inventores;
    }

    public CPatente getPatente() {
        return patente;
    }

    public void setPatente(CPatente patente) {
        this.patente = patente;
    }

    public List<CuUsuarioPatente> getItems() {
        if (this.items == null) {
            items = this.ejbFacadeUsuarioPatente.patentesUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioPatente> items) {
        this.items = items;
    }

    public CuUsuarioPatente getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioPatente selected) {
        this.selected = selected;
    }

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }
    
}
