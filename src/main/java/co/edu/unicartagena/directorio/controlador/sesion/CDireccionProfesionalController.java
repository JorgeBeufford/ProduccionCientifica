package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CDireccionProfesional;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.persistencia.CDireccionProfesionalFacade;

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

@Named("cDireccionProfesionalController")
@SessionScoped
public class CDireccionProfesionalController extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CDireccionProfesionalFacade ejbFacade;
    private CDireccionProfesional selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

     public CDireccionProfesional getSelected() {
        if(this.usuario.getCDireccionProfesional()!= null){
            selected = this.usuario.getCDireccionProfesional();
        }
        return selected;
    }

    public void setSelected(CDireccionProfesional selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CDireccionProfesionalFacade getFacade() {
        return ejbFacade;
    }

    public CDireccionProfesional prepareCreate() {
        selected = new CDireccionProfesional();
        selected.setIdUsuario(usuario.getCodigo());
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CDireccionProfesionalCreated"));
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CDireccionProfesionalUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CDireccionProfesionalDeleted"));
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

    public CDireccionProfesional getCDireccionProfesional(java.lang.String id) {
        return getFacade().find(id);
    }

    public List<CDireccionProfesional> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CDireccionProfesional> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CDireccionProfesional.class)
    public static class CDireccionProfesionalControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CDireccionProfesionalController controller = (CDireccionProfesionalController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cDireccionProfesionalController");
            return controller.getCDireccionProfesional(getKey(value));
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
            if (object instanceof CDireccionProfesional) {
                CDireccionProfesional o = (CDireccionProfesional) object;
                return getStringKey(o.getIdUsuario());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CDireccionProfesional.class.getName()});
                return null;
            }
        }

    }

}
