package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CuContenidoEspecialidad;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.persistencia.CuContenidoEspecialidadFacade;

import java.io.Serializable;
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

@Named("cuContenidoEspecialidadController")
@SessionScoped
public class CuContenidoEspecialidadController implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuContenidoEspecialidadFacade ejbFacade;
    private List<CuContenidoEspecialidad> items = null;
    private CuContenidoEspecialidad selected;

    public CuContenidoEspecialidadController() {
    }

    public CuContenidoEspecialidad getSelected() {
        return selected;
    }

    public void setSelected(CuContenidoEspecialidad selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CuContenidoEspecialidadFacade getFacade() {
        return ejbFacade;
    }

    public CuContenidoEspecialidad prepareCreate() {
        selected = new CuContenidoEspecialidad();
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CuContenidoEspecialidadCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CuContenidoEspecialidadUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CuContenidoEspecialidadDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CuContenidoEspecialidad> getItems() {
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

    public CuContenidoEspecialidad getCuContenidoEspecialidad(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CuContenidoEspecialidad> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CuContenidoEspecialidad> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CuContenidoEspecialidad.class)
    public static class CuContenidoEspecialidadControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CuContenidoEspecialidadController controller = (CuContenidoEspecialidadController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cuContenidoEspecialidadController");
            return controller.getCuContenidoEspecialidad(getKey(value));
        }

        java.lang.Integer getKey(String value) {
            java.lang.Integer key;
            key = Integer.valueOf(value);
            return key;
        }

        String getStringKey(java.lang.Integer value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof CuContenidoEspecialidad) {
                CuContenidoEspecialidad o = (CuContenidoEspecialidad) object;
                return getStringKey(o.getIdCE());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CuContenidoEspecialidad.class.getName()});
                return null;
            }
        }

    }

}
