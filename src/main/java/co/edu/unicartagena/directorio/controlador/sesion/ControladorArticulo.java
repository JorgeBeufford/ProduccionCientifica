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

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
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
@ManagedBean(name = "controladorArticulo")
@SessionScoped
public class ControladorArticulo extends ControladorInicial implements Serializable, IControladora {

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
    private CPublicacionBibliografica articulo;
    private CPublicacionBibliografica libro;
    private CPublicacionBibliografica capituloLibro;
    private List<CUsuario> coautores;
    private String coautoresExternos;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.articulo = new CPublicacionBibliografica();
        this.libro = new CPublicacionBibliografica();
        this.capituloLibro = new CPublicacionBibliografica();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }

    public CuUsuarioPublicacion getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioPublicacion selected) {
        this.selected = selected;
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

    public void crearArticulo() throws ELException {
        int idArticulo;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        articulo.setPublicacionTipo("Articulo");
        articulo.setFacultad(insertarFacultad(grupos));

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }

        if ((this.articulo.getCoautoresExt() != null) && (!this.articulo.getCoautoresExt().equals(""))) {
            Coautores += ", " + articulo.getCoautoresExt();
        }
        articulo.setCoautores(Coautores);

        this.ejbFacadePublicacion.create(new CPublicacionBibliografica(idArticulo = ejbFacadePublicacion.maximoValor() + 1, articulo));
        this.articulo.setIdPublicacion(idArticulo);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioPublicacion.create(new CuUsuarioPublicacion(ejbFacadeUsuarioPublicacion.maximoValor() + 1, "Articulo", true, articulo, coautore));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadePublicacionEspecialidad.create(new CuPublicacionEspecialidad(ejbFacadePublicacionEspecialidad.maximoValor() + 1, articulo, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoPublicacion.create(new CuGrupoPublicacion(ejbFacadeGrupoPublicacion.maximoValor() + 1, grupo, articulo));
        }

        this.articulo = new CPublicacionBibliografica();
        this.especialidades = new ArrayList<>();
        this.coautores = new ArrayList<>();
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Artículo Registrado", "Artículo Registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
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

        if (this.coautoresExternos != null) {
            Coautores += this.coautoresExternos;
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

    public void crearCapituloLibro() throws ELException {
        int idCapituloDeLibro;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        capituloLibro.setPublicacionTipo("CapituloLibro");
        capituloLibro.setFacultad(insertarFacultad(grupos));

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }

        if (this.coautoresExternos != null) {
            Coautores += this.coautoresExternos;
        }

        capituloLibro.setCoautores(Coautores);

        this.ejbFacadePublicacion.create(new CPublicacionBibliografica(idCapituloDeLibro = ejbFacadePublicacion.maximoValor() + 1, capituloLibro));
        this.capituloLibro.setIdPublicacion(idCapituloDeLibro);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioPublicacion.create(new CuUsuarioPublicacion(ejbFacadeUsuarioPublicacion.maximoValor() + 1, "CapituloLibro", true, capituloLibro, coautore));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadePublicacionEspecialidad.create(new CuPublicacionEspecialidad(ejbFacadePublicacionEspecialidad.maximoValor() + 1, capituloLibro, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoPublicacion.create(new CuGrupoPublicacion(ejbFacadeGrupoPublicacion.maximoValor() + 1, grupo, capituloLibro));
        }

        this.capituloLibro = new CPublicacionBibliografica();
        this.especialidades = new ArrayList<>();
        this.coautores = null;
        this.coautoresExternos = null;
        this.items = null;
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Capítulo de libro registrado", "Capítulo de libro registrad");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() throws ELException {
        try {
            this.ejbFacadePublicacion.edit(this.selected.getIdPublicacionTU());
            this.setRenderEdit(false);
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto actualizado", "Producto actualizado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos", "No es posible editar artículo");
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

    public List<CuUsuarioPublicacion> getArticulos() {
        List<CuUsuarioPublicacion> articulos = new ArrayList<>();
        for (CuUsuarioPublicacion articulo : getItems()) {
            if (articulo.getPublicacion().equals("Articulo")) {
                articulos.add(articulo);
            }
        }
        return articulos;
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

    public List<CuUsuarioPublicacion> getCapitulosLibros() {
        List<CuUsuarioPublicacion> capitulosLibros = new ArrayList<>();
        for (CuUsuarioPublicacion capitulo : getItems()) {
            if (capitulo.getPublicacion().equals("CapituloLibro")) {
                capitulosLibros.add(capitulo);
            }
        }
        return capitulosLibros;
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

    public CPublicacionBibliografica getArticulo() {
        return articulo;
    }

    public void setArticulo(CPublicacionBibliografica articulo) {
        this.articulo = articulo;
    }

    public CPublicacionBibliografica getLibro() {
        return libro;
    }

    public void setLibro(CPublicacionBibliografica libro) {
        this.libro = libro;
    }

    public CPublicacionBibliografica getCapituloLibro() {
        return capituloLibro;
    }

    public void setCapituloLibro(CPublicacionBibliografica capituloLibro) {
        this.capituloLibro = capituloLibro;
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
