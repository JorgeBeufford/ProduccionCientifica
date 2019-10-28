package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioLinea;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioLineaFacade;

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

@Named("cuUsuarioLineaController")
@SessionScoped
public class CuUsuarioLineaController extends ControladorInicial implements Serializable {

     @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioLineaFacade ejbFacade;
    private List<CuUsuarioLinea> items = null;
    private CuUsuarioLinea selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public CuUsuarioLinea getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioLinea selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CuUsuarioLineaFacade getFacade() {
        return ejbFacade;
    }

    public CuUsuarioLinea prepareCreate() {
        selected = new CuUsuarioLinea();
        selected.setIdUsuarioUL(usuario);
        selected.setIdUL(ejbFacade.maximoValor()+1);
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioLineaCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioLineaUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioLineaDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CuUsuarioLinea> getItems() {
        if (items == null) {
            items = getFacade().findAll();
            int i=0;
            while (i<items.size()) {
                if (!items.get(i).getIdUsuarioUL().getCodigo().equals(this.usuario.getCodigo())) {
                    items.remove(i);
                } else{
                    i++;
                }
            }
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

    public CuUsuarioLinea getCuUsuarioLinea(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CuUsuarioLinea> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CuUsuarioLinea> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CuUsuarioLinea.class)
    public static class CuUsuarioLineaControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CuUsuarioLineaController controller = (CuUsuarioLineaController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cuUsuarioLineaController");
            return controller.getCuUsuarioLinea(getKey(value));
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
            if (object instanceof CuUsuarioLinea) {
                CuUsuarioLinea o = (CuUsuarioLinea) object;
                return getStringKey(o.getIdUL());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CuUsuarioLinea.class.getName()});
                return null;
            }
        }

    }

}
