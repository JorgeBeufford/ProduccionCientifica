package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CContenido;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil.PersistAction;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.persistencia.CContenidoFacade;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.el.ELException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@Named("cContenidoController")
@SessionScoped
public class CContenidoController extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CContenidoFacade ejbFacade;
    private List<CContenido> items = null;
    private CContenido selected;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CUsuario> usuarios = new ArrayList<>();

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public CContenido getSelected() {
        return selected;
    }

    public void setSelected(CContenido selected) {
        this.selected = selected;
    }

    public List<CUsuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<CUsuario> usuarios) {
        this.usuarios = usuarios;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private CContenidoFacade getFacade() {
        return ejbFacade;
    }

    public CContenido prepareCreateImpreso() {
        selected = new CContenido();
        selected.setIdUsuario(usuario);
        selected.setIdContenido(ejbFacade.maximoValor() + 1);
        selected.setTipoContenido("Impreso");
        initializeEmbeddableKey();
        return selected;
    }

    public CContenido prepareCreateMultimedia() {
        selected = new CContenido();
        selected.setIdUsuario(usuario);
        selected.setIdContenido(ejbFacade.maximoValor() + 1);
        selected.setTipoContenido("Multimedia");
        initializeEmbeddableKey();
        return selected;
    }

    public void coautores() {
        String coautores = "";
        for (int i = 0; i < getUsuarios().size(); i++) {
            coautores = coautores.concat(getUsuarios().get(i).getNombreCitaciones());
            if (i != (getUsuarios().size() - 1)) {
                coautores = coautores.concat(", ");
            }
        }
        selected.setCoautores(coautores);
    }

    public void crearcontenido() {
        coautores();
        try {
            ejbFacade.create(selected);
            items = null;
        } catch (ELException e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Aviso", "Error al realizar registro");
            context.addMessage(null, facesMsg);
        }
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("CContenidoCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("CContenidoUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("CContenidoDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<CContenido> getItems(String tipo) {
        if (items == null) {
            items = getFacade().contenidosUsuario(this.usuario.getCodigo());
            int i = 0;
            while (i < items.size()) {
                if (!items.get(i).getTipoContenido().equals(tipo)) {
                    items.remove(i);
                } else {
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

    public CContenido getCContenido(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CContenido> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CContenido> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CContenido.class)
    public static class CContenidoControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CContenidoController controller = (CContenidoController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cContenidoController");
            return controller.getCContenido(getKey(value));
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
            if (object instanceof CContenido) {
                CContenido o = (CContenido) object;
                return getStringKey(o.getIdContenido());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CContenido.class.getName()});
                return null;
            }
        }

    }
}
