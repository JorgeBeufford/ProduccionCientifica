package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CPrograma;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import co.edu.unicartagena.directorio.modelo.persistencia.CProgramaFacade;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@Named("cProgramaController")
@SessionScoped
public class CProgramaController implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeGrupoUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPublicacionFacade ejbFacadeUsuarioPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CProgramaFacade ejbFacade;
    private List<CPrograma> items = null;
    private List<CPublicacionBibliografica> publicaciones = null;
    private CPrograma selected;
    private CPrograma programa;

    public CProgramaController() {
    }

    public CPrograma getPrograma() {
        return programa;
    }

    public void setPrograma(CPrograma programa) {
        this.programa = programa;
    }

    public void actualizarPublicaciones() {
        this.publicaciones = null;
    }

    public List<CPublicacionBibliografica> articulos() {
        List<CPublicacionBibliografica> articulos = new ArrayList<>();
        for(CPublicacionBibliografica articulo : this.getPublicaciones()){
            if(articulo.getPublicacionTipo().equals("Articulo"))
                articulos.add(articulo);
        }
        return articulos;
    }

    public List<CPublicacionBibliografica> libros() {
        List<CPublicacionBibliografica> libros = new ArrayList<>();
        for(CPublicacionBibliografica libro : this.getPublicaciones()){
            if(libro.getPublicacionTipo().equals("Libro"))
                libros.add(libro);
        }
        return libros;
    }
    
    public List<CPublicacionBibliografica> capitulosLibros() {
        List<CPublicacionBibliografica> capitulosLibros = new ArrayList<>();
        for(CPublicacionBibliografica capituloLibro : this.getPublicaciones()){
            if(capituloLibro.getPublicacionTipo().equals("CapituloLibro"))
                capitulosLibros.add(capituloLibro);
        }
        return capitulosLibros;
    }
    
    public List<CProyecto> proyectos(){
        List<CProyecto> proyectos = new ArrayList<>();
        try {
                for (CGrupoDeInvestigacion cGrupoDeInvestigacionList : this.getPrograma().getCGrupoDeInvestigacionList()) {
                    for (CuGrupoProyecto proyes : cGrupoDeInvestigacionList.getCuGrupoProyectoList()) {
                        if ((!proyectos.contains(proyes.getIdProyectoGPr()))) {
                            proyectos.add(proyes.getIdProyectoGPr());
                        }
                    }
                }
            } catch (NullPointerException e) {

            }
        return proyectos;
    }

    public List<CPublicacionBibliografica> getPublicaciones() {
        if (publicaciones == null) {
            publicaciones = new ArrayList<>();
            try {
                for (CGrupoDeInvestigacion cGrupoDeInvestigacionList : this.getPrograma().getCGrupoDeInvestigacionList()) {
                    for (CuGrupoPublicacion publicaciones : cGrupoDeInvestigacionList.getCuGrupoPublicacionList()) {
                        if ((!this.publicaciones.contains(publicaciones.getIdPublicacionGP()))) {
                            this.publicaciones.add(publicaciones.getIdPublicacionGP());
                        }
                    }
                }
            } catch (NullPointerException e) {

            }
        }
        return publicaciones;
    }      
    
    public void setPublicaciones(List<CPublicacionBibliografica> publicaciones) {
        this.publicaciones = publicaciones;
    }

    public CPrograma getSelected() {
        return selected;
    }

    public void setSelected(CPrograma selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CProgramaFacade getFacade() {
        return ejbFacade;
    }

    public CPrograma prepareCreate() {
        selected = new CPrograma();
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CProgramaCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CProgramaUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CProgramaDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CPrograma> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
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

    public CPrograma getCPrograma(java.lang.String id) {
        return getFacade().find(id);
    }

    public List<CPrograma> getItemsAvailableSelectMany() {
        List<CPrograma> programas = null;
        programas = getFacade().findAll();
        Collections.sort(programas);
        return programas;
    }

    public List<CPrograma> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CPrograma.class)
    public static class CProgramaControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CProgramaController controller = (CProgramaController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cProgramaController");
            return controller.getCPrograma(getKey(value));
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
            if (object instanceof CPrograma) {
                CPrograma o = (CPrograma) object;
                return getStringKey(o.getCodigo());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CPrograma.class.getName()});
                return null;
            }
        }
    }
}
