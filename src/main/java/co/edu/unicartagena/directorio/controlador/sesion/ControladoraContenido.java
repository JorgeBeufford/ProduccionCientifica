/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CContenido;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuContenidoEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoContenido;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioContenido;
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
@Named(value = "controladoraContenido")
@SessionScoped
public class ControladoraContenido extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CContenidoFacade ejbFacadeContenido;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioContenidoFacade ejbFacadeUsuarioContenido;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuContenidoEspecialidadFacade ejbFacadeContenidoEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoContenidoFacade ejbFacadeGrupoContenido;

    private List<CuUsuarioContenido> items = null;
    private CuUsuarioContenido selected;
    private CContenido impreso;
    private CContenido multimedia;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> coautores = new ArrayList<>();
    private String coautoresExternos;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.impreso = new CContenido();
        this.multimedia = new CContenido();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }

    public void crearImpreso() {
        int idImpreso;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        impreso.setTipoContenido("Impreso");

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
        
        if ((this.impreso.getCoautoresExt() != null) && (!this.impreso.getCoautoresExt().equals(""))) {
            Coautores += ", " + impreso.getCoautoresExt();
        }
        
        impreso.setCoautores(Coautores);

        this.ejbFacadeContenido.create(new CContenido(idImpreso = ejbFacadeContenido.maximoValor() + 1, impreso));
        this.impreso.setIdContenido(idImpreso);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioContenido.create(new CuUsuarioContenido(ejbFacadeUsuarioContenido.maximoValor() + 1, coautore, this.impreso));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadeContenidoEspecialidad.create(new CuContenidoEspecialidad(this.ejbFacadeContenidoEspecialidad.maximoValor() + 1, this.impreso, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoContenido.create(new CuGrupoContenido(ejbFacadeGrupoContenido.maximoValor() + 1, grupo, this.impreso));
        }

        this.impreso = new CContenido();
        this.especialidades = new ArrayList<>();
        this.coautores = new ArrayList<>();
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Contenido impreso registrado", "Contenido impreso registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void crearMultimedia() {

        int idMultimedia;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        multimedia.setTipoContenido("Multimedia");

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
        
        if ((this.multimedia.getCoautoresExt() != null) && (!this.multimedia.getCoautoresExt().equals(""))) {
            Coautores += ", " + multimedia.getCoautoresExt();
        }
        
        multimedia.setCoautores(Coautores);

        this.ejbFacadeContenido.create(new CContenido(idMultimedia = ejbFacadeContenido.maximoValor() + 1, multimedia));
        this.multimedia.setIdContenido(idMultimedia);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioContenido.create(new CuUsuarioContenido(ejbFacadeUsuarioContenido.maximoValor() + 1, coautore, this.multimedia));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadeContenidoEspecialidad.create(new CuContenidoEspecialidad(this.ejbFacadeContenidoEspecialidad.maximoValor() + 1, this.multimedia, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoContenido.create(new CuGrupoContenido(ejbFacadeGrupoContenido.maximoValor() + 1, grupo, this.multimedia));
        }

        this.multimedia = new CContenido();
        this.especialidades = new ArrayList<>();
        this.coautores = new ArrayList<>();
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Contenido multimedia registrado", "Contenido multimedia registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);

    }

    public void editar() {
        this.ejbFacadeContenido.edit(this.selected.getIdContenidoEC());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto actualizado", "Producto actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        this.ejbFacadeUsuarioContenido.remove(this.selected);

        CContenido producto = this.ejbFacadeContenido.find(this.selected.getIdContenidoEC().getIdContenido());

        List<CuUsuarioContenido> usuarioContenidos = this.ejbFacadeUsuarioContenido.usuariosPublicacion(producto.getIdContenido());
        if (!usuarioContenidos.isEmpty()) {
            String NuevosCoautores = "";
            for (int i = 0; i < usuarioContenidos.size(); i++) {
                NuevosCoautores += usuarioContenidos.get(i).getIdUsuarioUC().getNombreCitaciones();
                if (i != usuarioContenidos.size() - 1) {
                    NuevosCoautores += ", ";
                }
            }
            producto.setCoautores(NuevosCoautores);
            this.ejbFacadeContenido.edit(producto);
        } else {

            for (CuContenidoEspecialidad cuContenidoEspecialidadList : this.ejbFacadeContenidoEspecialidad.especialidadesContenido(producto.getIdContenido())) {
                this.ejbFacadeContenidoEspecialidad.remove(cuContenidoEspecialidadList);
            }

            for (CuGrupoContenido cuGrupoContenidoList : this.ejbFacadeGrupoContenido.gruposContenido(producto.getIdContenido())) {
                this.ejbFacadeGrupoContenido.remove(cuGrupoContenidoList);
            }
            this.ejbFacadeContenido.remove(producto);
        }
        this.selected = null;
        items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto eliminado", "Producto eliminado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public List<CuUsuarioContenido> getItems() {
        if (this.items == null) {
            this.items = ejbFacadeUsuarioContenido.publicacionesUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioContenido> items) {
        this.items = items;
    }

    public List<CuUsuarioContenido> getImpresos() {
        List<CuUsuarioContenido> impresos = new ArrayList<>();
        for (CuUsuarioContenido impreso : this.getItems()) {
            if (impreso.getIdContenidoEC().getTipoContenido().equals("Impreso")) {
                impresos.add(impreso);
            }
        }
        return impresos;
    }

    public List<CuUsuarioContenido> getMultimedias() {
        List<CuUsuarioContenido> multimedias = new ArrayList<>();
        for (CuUsuarioContenido impreso : this.getItems()) {
            if (impreso.getIdContenidoEC().getTipoContenido().equals("Multimedia")) {
                multimedias.add(impreso);
            }
        }
        return multimedias;
    }

    public CuUsuarioContenido getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioContenido selected) {
        this.selected = selected;
    }

    public CContenido getImpreso() {
        return impreso;
    }

    public void setImpreso(CContenido impreso) {
        this.impreso = impreso;
    }

    public CContenido getMultimedia() {
        return multimedia;
    }

    public void setMultimedia(CContenido multimedia) {
        this.multimedia = multimedia;
    }

    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
    }

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }

}
