package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade;

import java.io.Serializable;
import java.util.ArrayList;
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

@Named("cuUsuarioGiController")
@SessionScoped
public class CuUsuarioGiController extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacade;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;

    private List<CuUsuarioGi> items = null;
    private CuUsuarioGi selected;
    private FacesContext context = FacesContext.getCurrentInstance();

    public CuUsuarioGiController() {
    }

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }
    public CuUsuarioGi getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioGi selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CuUsuarioGiFacade getFacade() {
        return ejbFacade;
    }

    public CuUsuarioGi prepareCreate(CGrupoDeInvestigacion grupo) {
        selected = new CuUsuarioGi();
        selected.setCodigoGI(grupo);
        selected.setIdUGI(ejbFacade.maximoValor() + 1);
        initializeEmbeddableKey();
        return selected;
    }

    public List<String> cargos() {
        List<String> palabras = new ArrayList<>();
        palabras.add("Lider");
        palabras.add("Integrante");
        for (CuUsuarioGi item : getItems()) {
            if (item.getCodigoGI().getCodigo().equals(selected.getCodigoGI().getCodigo())) {
                if (item.getCargo().equals("Lider")) {
                    palabras.remove("Lider");
                }
            }
        }
        return palabras;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioGiCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioGiUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CuUsuarioGiDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CuUsuarioGi> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }

    public void setItems(List<CuUsuarioGi> items) {
        this.items = items;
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

    public List<CUsuario> getUsuariosAvailableSelectOne() {
        List<CUsuario> usuarios = ejbFacadeUsuario.findAll();
        usuarios.remove(this.usuario);
        for (CuUsuarioGi item : getItems()) {
            if (item.getCodigoGI().getCodigo().equals(selected.getCodigoGI().getCodigo())) {
                if (usuarios.contains(item.getCodigoUsuario())) {
                    usuarios.remove(item.getCodigoUsuario());
                }
            }
        }
        return usuarios;
    }
    public CuUsuarioGi getCuUsuarioGi(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CuUsuarioGi> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CuUsuarioGi> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CuUsuarioGi.class)
    public static class CuUsuarioGiControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CuUsuarioGiController controller = (CuUsuarioGiController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cuUsuarioGiController");
            return controller.getCuUsuarioGi(getKey(value));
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
            if (object instanceof CuUsuarioGi) {
                CuUsuarioGi o = (CuUsuarioGi) object;
                return getStringKey(o.getIdUGI());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CuUsuarioGi.class.getName()});
                return null;
            }
        }

    }

}
