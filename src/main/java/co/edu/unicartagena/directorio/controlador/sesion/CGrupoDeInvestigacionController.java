package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CLinea;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import org.primefaces.event.CellEditEvent;

@Named("cGrupoDeInvestigacionController")
@SessionScoped
public class CGrupoDeInvestigacionController extends ControladorInicial implements Serializable {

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


    private List<CGrupoDeInvestigacion> items = null;
    private CGrupoDeInvestigacion selected;
    private boolean render = false;
    private boolean renderEdit = false;
    private List<CGrupoDeInvestigacion> gruposFiltrados;
    private List<CuUsuarioGi> miembros = null;
    private List<CuGrupoLinea> unionesGL = null;
    private CuGrupoLinea linea;
    private CLinea lineaDeInvestigacion;
    private CuUsuarioGi miembro;
    
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }
    
    public CGrupoDeInvestigacionController() {
    }

    public List<CGrupoDeInvestigacion> getGruposFiltrados() {
        return gruposFiltrados;
    }

    public void setGruposFiltrados(List<CGrupoDeInvestigacion> gruposFiltrados) {
        this.gruposFiltrados = gruposFiltrados;
    }

    public List<CGrupoDeInvestigacion> completeGrupo(String query) {
        List<CGrupoDeInvestigacion> allGrupos = this.getItems();
        Map<String, CGrupoDeInvestigacion> map = new HashMap<>();

        for (CGrupoDeInvestigacion allGrupo : allGrupos) {
            map.put(allGrupo.getNombre(), allGrupo);
        }

        this.gruposFiltrados = new ArrayList<>();

        for (CGrupoDeInvestigacion skin : map.values()) {
            if (skin.getNombre().toUpperCase().contains(query.toUpperCase())) {
                this.gruposFiltrados.add(skin);
            }
        }
        return this.gruposFiltrados;
    }

    public CGrupoDeInvestigacion getSelected() {
        return selected;
    }

    public void setSelected(CGrupoDeInvestigacion selected) {
        this.selected = selected;
    }

    public CuUsuarioGi getMiembro() {
        return miembro;
    }

    public void setMiembro(CuUsuarioGi miembro) {
        this.miembro = miembro;
    }

    public CLinea getLineaDeInvestigacion() {
        return lineaDeInvestigacion;
    }

    public void setLineaDeInvestigacion(CLinea lineaDeInvestigacion) {
        this.lineaDeInvestigacion = lineaDeInvestigacion;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CGrupoDeInvestigacionFacade getFacade() {
        return ejbFacade;
    }

    public CGrupoDeInvestigacion prepareCreate() {
        selected = new CGrupoDeInvestigacion();
        selected.getIdGrupoPrograma().setNombre("Derecho");
        setRender(true);
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CGrupoDeInvestigacionCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CGrupoDeInvestigacionUpdated"));
        setRenderEdit(false);
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CGrupoDeInvestigacionDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CGrupoDeInvestigacion> getItems() {
        if (items == null) {
            setRender(false);
            setRenderEdit(false);
            items = getFacade().findAll();
        }
        return items;
    }

    public boolean isRender() {
        return render;
    }

    public void setRender(boolean render) {
        this.render = render;
    }

    public boolean isRenderEdit() {
        return renderEdit;
    }

    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            this.miembros = null;
        }
    }

    public List<CuUsuarioGi> getMiembros() {
        if (this.miembros == null) {
            this.miembros = ejbFacadeUsuarioGI.findAll();
            int i = 0;
            while (i < this.miembros.size()) {
                if (!this.miembros.get(i).getCodigoGI().getCodigo().equals(this.selected.getCodigo())) {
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
        if(this.unionesGL == null){
            this.unionesGL = ejbFacadeGrupoLinea.findAll();
            int i = 0;
            while (i < this.unionesGL.size()) {
                if (!this.unionesGL.get(i).getCodigoGL().getCodigo().equals(this.selected.getCodigo())) {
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

    public CuGrupoLinea getLinea() {
        return linea;
    }

    public void setLinea(CuGrupoLinea linea) {
        this.linea = linea;
    }
    
    public List<String> cargos() {
        List<String> palabras = new ArrayList<>();
        palabras.add("Lider");
        palabras.add("Integrante");
        for (CuUsuarioGi item : miembros) {
            if (item.getCodigoGI().getCodigo().equals(selected.getCodigo())) {
                if (item.getCargo().equals("Lider")) {
                    palabras.remove("Lider");
                }
            }
        }
        return palabras;
    }

    public void editarCargo(){
        this.ejbFacadeUsuarioGI.edit(miembro);
    }
    
    public List<CUsuario> getUsuariosDisponibles() {
        List<CUsuario> usuarios = ejbFacadeUsuario.findAll();
        usuarios.remove(this.usuario);
        for (CuUsuarioGi item : ejbFacadeUsuarioGI.findAll()) {
            if (item.getCodigoGI().getCodigo().equals(selected.getCodigo())) {
                if (usuarios.contains(item.getCodigoUsuario())) {
                    usuarios.remove(item.getCodigoUsuario());
                }
            }
        }
        return usuarios;
    }
    
    public CuUsuarioGi prepararMiembro(CGrupoDeInvestigacion grupo){
        miembro = new CuUsuarioGi();
        miembro.setCodigoGI(grupo);
        miembro.setIdUGI(ejbFacadeUsuarioGI.maximoValor() + 1);
        initializeEmbeddableKey();
        return miembro;
    }
    
    public CuGrupoLinea prepararLinea(CGrupoDeInvestigacion grupo) {
        this.lineaDeInvestigacion = new CLinea();
        this.lineaDeInvestigacion.setIdLinea(ejbFacadeLinea.maximoValor()+1);
        linea = new CuGrupoLinea();
        linea.setCodigoGL(grupo);
        linea.setIdGL(ejbFacadeGrupoLinea.maximoValor()+1);
        initializeEmbeddableKey();
        return linea;
    }
    
    public void insertarLinea(){
        this.ejbFacadeLinea.create(lineaDeInvestigacion);
        this.linea.setIdLineaGL(lineaDeInvestigacion);
        this.ejbFacadeGrupoLinea.create(linea);
        this.linea = null;
        this.lineaDeInvestigacion = null;
        this.unionesGL = null;
    }
    
    public void eliminarLinea(){
        this.ejbFacadeGrupoLinea.remove(linea);
        this.unionesGL = null;
    }
    
    public void nuevoMiembro(){
        this.ejbFacadeUsuarioGI.create(miembro);
        this.miembros = null;
    }
    
    public void eliminarMiembro(){
        this.ejbFacadeUsuarioGI.remove(miembro);
        this.miembros = null;
    }
    
    @Override
    public String direccionarGrupos(CGrupoDeInvestigacion grupo) {
        return "/Directorio/faces/grupo.xhtml?faces-redirect=true&cod=" + grupo.getCodigo();
    }

    private void persist(PersistAction persistAction, String successMessage) {
        if (selected != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    getFacade().edit(selected);
                } else {
                    getFacade().remove(selected);
                }
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
                String msg = "";
                Throwable cause = ex.getCause();
                if (cause != null) {
                    msg = cause.getLocalizedMessage();
                }
                if (msg.length() > 0) {
                    JsfUtil.addErrorMessage(msg);
                } else {
                    JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
                }
            } catch (Exception ex) {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
            }
        }
    }

    public CGrupoDeInvestigacion getCGrupoDeInvestigacion(java.lang.String id) {
        return getFacade().find(id);
    }

    public List<CGrupoDeInvestigacion> getItemsAvailableSelectMany() {
        List<CGrupoDeInvestigacion> grupos = null;
        grupos = getFacade().findAll();
        Collections.sort(grupos);
        return grupos;
    }

    public List<CGrupoDeInvestigacion> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CGrupoDeInvestigacion.class)
    public static class CGrupoDeInvestigacionControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CGrupoDeInvestigacionController controller = (CGrupoDeInvestigacionController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cGrupoDeInvestigacionController");
            return controller.getCGrupoDeInvestigacion(getKey(value));
        }

        java.lang.String getKey(String value) {
            java.lang.String key;
            key = value;
            return key;
        }

        String getStringKey(java.lang.String value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof CGrupoDeInvestigacion) {
                CGrupoDeInvestigacion o = (CGrupoDeInvestigacion) object;
                return getStringKey(o.getCodigo());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CGrupoDeInvestigacion.class.getName()});
                return null;
            }
        }

    }

    @FacesConverter(value = "cGrupoDeInvestigacionConverter", forClass = CGrupoDeInvestigacion.class)
    public static class CGrupoDeInvestigacionConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CGrupoDeInvestigacionController controller = (CGrupoDeInvestigacionController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cGrupoDeInvestigacionController");
            return controller.getCGrupoDeInvestigacion(getKey(value));
        }

        java.lang.String getKey(String value) {
            java.lang.String key;
            key = value;
            return key;
        }

        String getStringKey(java.lang.String value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof CGrupoDeInvestigacion) {
                CGrupoDeInvestigacion o = (CGrupoDeInvestigacion) object;
                return getStringKey(o.getCodigo());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CGrupoDeInvestigacion.class.getName()});
                return null;
            }
        }

    }

}
