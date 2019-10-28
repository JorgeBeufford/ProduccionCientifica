package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CExperienciaProfesional;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.persistencia.CExperienciaProfesionalFacade;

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

@Named("cExperienciaProfesionalController")
@SessionScoped
public class CExperienciaProfesionalController extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CExperienciaProfesionalFacade ejbFacade;
    private List<CExperienciaProfesional> items = null;
    private CExperienciaProfesional selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public CExperienciaProfesional getSelected() {
        return selected;
    }

    public void setSelected(CExperienciaProfesional selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CExperienciaProfesionalFacade getFacade() {
        return ejbFacade;
    }

    public CExperienciaProfesional prepareCreate() {
        selected = new CExperienciaProfesional();
        selected.setIdUsuarioEx(usuario);
        selected.setIdExperiencia(ejbFacade.maximoValor()+1);
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CExperienciaProfesionalCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CExperienciaProfesionalUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CExperienciaProfesionalDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CExperienciaProfesional> getItems() {
        if (items == null) {
            items = getFacade().experienciasProfesionalUsuario(this.usuario.getCodigo());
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

    public CExperienciaProfesional getCExperienciaProfesional(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CExperienciaProfesional> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CExperienciaProfesional> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CExperienciaProfesional.class)
    public static class CExperienciaProfesionalControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CExperienciaProfesionalController controller = (CExperienciaProfesionalController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cExperienciaProfesionalController");
            return controller.getCExperienciaProfesional(getKey(value));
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
            if (object instanceof CExperienciaProfesional) {
                CExperienciaProfesional o = (CExperienciaProfesional) object;
                return getStringKey(o.getIdExperiencia());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CExperienciaProfesional.class.getName()});
                return null;
            }
        }

    }

}
