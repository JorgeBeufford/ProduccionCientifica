package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade;

import java.io.Serializable;
import java.util.List;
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

@Named("cUsuarioController")
@SessionScoped
public class CUsuarioController extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGI;

    private List<CUsuario> items = null;
    private CUsuario selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    public CUsuarioController() {
    }

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        initializeEmbeddableKey();
    }

    public CUsuario getSelected() {
        return selected;
    }

    public void setSelected(CUsuario selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public String direccionarProduccion(CUsuario usuario) {
        try {
            return "/Directorio/faces/produccionIndividual.xhtml?faces-redirect=true&cod=" + usuario.getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
    }

    public String direccionarPerfil(CUsuario usuario) {
        try {
            return "/Directorio/faces/ficha.xhtml?faces-redirect=true&cod=" + usuario.getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
    }

    private CUsuarioFacade getFacade() {
        return ejbFacade;
    }

    public CUsuario prepareCreate() {
        selected = new CUsuario();
        initializeEmbeddableKey();
        return selected;
    }

    public List<CuUsuarioGi> getUnionesUGI(CUsuario usuario) {
        List<CuUsuarioGi> unionesUGI = null;
        if (unionesUGI == null) {
            unionesUGI = ejbFacadeUsuarioGI.findAll();
            int i = 0;
            while (i < unionesUGI.size()) {
                if (!unionesUGI.get(i).getCodigoUsuario().getCodigo().equals(usuario.getCodigo())) {
                    unionesUGI.remove(i);
                } else {
                    i++;
                }
            }
        }
        return unionesUGI;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CUsuarioCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CUsuarioUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CUsuarioDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CUsuario> getItems() {
        if (items == null) {
            items = getFacade().findAll();
            items.remove(this.usuario);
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

    public CUsuario getCUsuario(java.lang.String id) {
        return getFacade().find(id);
    }

    public List<CUsuario> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CUsuario> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CUsuario.class)
    public static class CUsuarioControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CUsuarioController controller = (CUsuarioController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cUsuarioController");
            return controller.getCUsuario(getKey(value));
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
            if (object instanceof CUsuario) {
                CUsuario o = (CUsuario) object;
                return getStringKey(o.getCodigo());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CUsuario.class.getName()});
                return null;
            }
        }

    }

    @FacesConverter(value = "cUsuarioConverter", forClass = CUsuario.class)
    public static class CUsuarioConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CUsuarioController controller = (CUsuarioController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cUsuarioController");
            return controller.getCUsuario(getKey(value));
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
            if (object instanceof CUsuario) {
                CUsuario o = (CUsuario) object;
                return getStringKey(o.getCodigo());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CUsuario.class.getName()});
                return null;
            }
        }

    }

}
