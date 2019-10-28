package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CLinea;
import co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoLineaFacade;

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

@Named("cuGrupoLineaController")
@SessionScoped
public class CuGrupoLineaController implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoLineaFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CLineaFacade ejbFacadeLinea;
    
    private List<CuGrupoLinea> items = null;
    private CuGrupoLinea selected;

    public CuGrupoLineaController() {
    }

    public CuGrupoLinea getSelected() {
        return selected;
    }

    public void setSelected(CuGrupoLinea selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CuGrupoLineaFacade getFacade() {
        return ejbFacade;
    }

    public CuGrupoLinea prepareCreate(CGrupoDeInvestigacion grupo) {
        selected = new CuGrupoLinea();
        selected.setCodigoGL(grupo);
        selected.setIdGL(ejbFacade.maximoValor()+1);
        initializeEmbeddableKey();
        return selected;
    }

    public List<CLinea> getLineasAvailableSelectOne(){
        List<CLinea> lineas = ejbFacadeLinea.getByActivo();
        for (CuGrupoLinea item : getItems()) {
            if(item.getCodigoGL().getCodigo().equals(selected.getCodigoGL().getCodigo())){
                lineas.remove(item.getIdLineaGL());
            }
        }
        return lineas;
    }
    
    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CuGrupoLineaCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CuGrupoLineaUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CuGrupoLineaDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CuGrupoLinea> getItems() {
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

    public CuGrupoLinea getCuGrupoLinea(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CuGrupoLinea> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CuGrupoLinea> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CuGrupoLinea.class)
    public static class CuGrupoLineaControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CuGrupoLineaController controller = (CuGrupoLineaController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cuGrupoLineaController");
            return controller.getCuGrupoLinea(getKey(value));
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
            if (object instanceof CuGrupoLinea) {
                CuGrupoLinea o = (CuGrupoLinea) object;
                return getStringKey(o.getIdGL());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CuGrupoLinea.class.getName()});
                return null;
            }
        }

    }

}
