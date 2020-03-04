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
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import co.edu.unicartagena.directorio.modelo.logica.CuPublicacionEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "controladorLibro")
@SessionScoped
public class ControladorLibro extends ControladorInicial implements Serializable, IControladora {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CPublicacionBibliograficaFacade ejbFacadePublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPublicacionFacade ejbFacadeUsuarioPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuPublicacionEspecialidadFacade ejbFacadePublicacionEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPublicacionFacade ejbFacadeGrupoPublicacion;

    private List<CuUsuarioPublicacion> items = null;
    private CuUsuarioPublicacion selected;
    private FacesContext context = FacesContext.getCurrentInstance();    
    private CPublicacionBibliografica libro;  
    private List<CUsuario> coautores;
    private String coautoresExternos;
    
    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.libro = new CPublicacionBibliografica();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }
    
    public void crearLibro() throws ELException {
        int idLibro;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        libro.setPublicacionTipo("Libro");
        libro.setFacultad(insertarFacultad(grupos));

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }

        if ((this.libro.getCoautoresExt() != null) && (!this.libro.getCoautoresExt().equals(""))) {
            Coautores += ", " + libro.getCoautoresExt();
        }

        libro.setCoautores(Coautores);

        this.ejbFacadePublicacion.create(new CPublicacionBibliografica(idLibro = ejbFacadePublicacion.maximoValor() + 1, libro));
        this.libro.setIdPublicacion(idLibro);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioPublicacion.create(new CuUsuarioPublicacion(ejbFacadeUsuarioPublicacion.maximoValor() + 1, "Libro", true, libro, coautore));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadePublicacionEspecialidad.create(new CuPublicacionEspecialidad(ejbFacadePublicacionEspecialidad.maximoValor() + 1, libro, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoPublicacion.create(new CuGrupoPublicacion(ejbFacadeGrupoPublicacion.maximoValor() + 1, grupo, libro));
        }

        this.libro = new CPublicacionBibliografica();
        this.especialidades = new ArrayList<>();
        this.coautores = null;
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Libro registrado", "Libro registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }
    
    public void editar() throws ELException {
        try {
            this.ejbFacadePublicacion.edit(this.selected.getIdPublicacionTU());
            this.setRenderEdit(false);
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Libro editado", "Libro editado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos", "No es posible editar libro");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        }
    }
    
    public void eliminar() throws ELException {
        try {
            this.ejbFacadeUsuarioPublicacion.remove(this.selected);

            CPublicacionBibliografica producto = this.ejbFacadePublicacion.find(this.selected.getIdPublicacionTU().getIdPublicacion());

            List<CuUsuarioPublicacion> usuarioPublicaciones = this.ejbFacadeUsuarioPublicacion.usuariosPublicacion(producto.getIdPublicacion());
            if (!usuarioPublicaciones.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioPublicaciones.size(); i++) {
                    NuevosCoautores += usuarioPublicaciones.get(i).getIdUsuarioTU().getNombreCitaciones();
                    if (i != usuarioPublicaciones.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadePublicacion.edit(producto);
            } else {

                for (CuPublicacionEspecialidad cuPublicacionEspecialidadList : this.ejbFacadePublicacionEspecialidad.especialidadesPublicacion(producto.getIdPublicacion())) {
                    this.ejbFacadePublicacionEspecialidad.remove(cuPublicacionEspecialidadList);
                }

                for (CuGrupoPublicacion cuGrupoPublicacionList : this.ejbFacadeGrupoPublicacion.gruposPublicacion(producto.getIdPublicacion())) {
                    this.ejbFacadeGrupoPublicacion.remove(cuGrupoPublicacionList);
                }
                this.ejbFacadePublicacion.remove(producto);
            }
            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto eliminado", "Producto eliminado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar producto", "No es posible eliminar producto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
    
    public List<CuUsuarioPublicacion> getLibros() {
        List<CuUsuarioPublicacion> libros = new ArrayList<>();
        for (CuUsuarioPublicacion libro : getItems()) {
            if (libro.getPublicacion().equals("Libro")) {
                libros.add(libro);
            }
        }
        return libros;
    }
    
    public List<CuUsuarioPublicacion> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioPublicacion.publicacionesUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioPublicacion> items) {
        this.items = items;
    }
    
    @Override
    public boolean isRenderCreate() {
        return renderCreate;
    }

    @Override
    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    @Override
    public boolean isRenderEdit() {
        try {
            if ((this.renderEdit) && (this.selected == null)) {
                this.setRenderEdit(false);
            }
        } catch (NullPointerException e) {
            this.setRenderEdit(false);
        }
        return renderEdit;
    }

    @Override
    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }

    public CPublicacionBibliografica getLibro() {
        return libro;
    }

    public void setLibro(CPublicacionBibliografica libro) {
        this.libro = libro;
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

    public CuUsuarioPublicacion getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioPublicacion selected) {
        this.selected = selected;
    }
    
    
}
