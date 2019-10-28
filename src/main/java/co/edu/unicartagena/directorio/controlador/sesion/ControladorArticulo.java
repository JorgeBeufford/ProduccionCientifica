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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;
import javax.faces.model.SelectItemGroup;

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
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CGranAreaFacade ejbFacadeGranArea;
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

    private boolean renderCreate = true;
    private boolean renderEdit = false;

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

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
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
        this.items = null;
        this.grupos = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El artículo fue creado exitosamente", "El artículo fue creado exitosamente");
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
        this.items = null;
        this.grupos = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El libro fue creado exitosamente", "El libro fue creado exitosamente");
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
        this.items = null;
        this.grupos = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "El capítulo de libro fue creado exitosamente", "El capítulo de libro fue creado exitosamente");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() throws ELException {
        this.ejbFacadePublicacion.edit(this.selected.getIdPublicacionTU());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto actualizado", "Producto actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() throws ELException {
        this.ejbFacadeUsuarioPublicacion.remove(this.selected);
        items = null;
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Producto eliminado", "Producto eliminado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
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

    public boolean isRenderCreate() {
        return renderCreate;
    }

    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    public boolean isRenderEdit() {
        return renderEdit;
    }

    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }

    public List<CUsuario> completeCoautor(String query) {
        List<CUsuario> allCoautores = this.ejbFacadeUsuario.findAll();
        allCoautores.remove(this.usuario);
        Map<String, CUsuario> map = new HashMap<>();

        for (CUsuario allCoautore : allCoautores) {
            map.put(allCoautore.getNombres(), allCoautore);
        }
        map.remove(VICERRECTORIA);

        List<CUsuario> filteredCoautores = new ArrayList<>();

        for (CUsuario skin : map.values()) {
            if (skin.nombreCompleto().toUpperCase().contains(query.toUpperCase())) {
                filteredCoautores.add(skin);
            }
        }
        return filteredCoautores;
    }
    
    public List<SelectItem> categorias() {
        List<SelectItem> categorias = new ArrayList<>();
        SelectItemGroup[] granAreas;
        SelectItemGroup[] areasGrupo;
        SelectItem[] especialidadesItems;
        int i = 0, j = 0, k = 0;

        granAreas = new SelectItemGroup[this.ejbFacadeGranArea.count()];
        for (CGranArea findGranArea : this.ejbFacadeGranArea.findAll()) {
            granAreas[i] = new SelectItemGroup(findGranArea.getNombre());

            areasGrupo = new SelectItemGroup[findGranArea.getCAreaList().size()];
            for (CArea findArea : findGranArea.getCAreaList()) {
                areasGrupo[j] = new SelectItemGroup(findArea.getNombre());

                especialidadesItems = new SelectItem[findArea.getCEspecialidadList().size()];
                for (CEspecialidad findEspecialidad : findArea.getCEspecialidadList()) {
                    especialidadesItems[k] = new SelectItem(findEspecialidad.getNombre());
                    k++;
                }
                k = 0;
                areasGrupo[j].setSelectItems(especialidadesItems);
                j++;
            }
            j = 0;
            granAreas[i].setSelectItems(areasGrupo);
            categorias.add(granAreas[i]);
            i++;
        }
        return categorias;
    }
}
