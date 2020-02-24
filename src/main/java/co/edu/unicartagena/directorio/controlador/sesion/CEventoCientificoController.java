package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CEventoCientifico;
import co.edu.unicartagena.directorio.modelo.persistencia.CEventoCientificoFacade;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.Visibility;

@Named("cEventoCientificoController")
@ViewScoped
public class CEventoCientificoController implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CEventoCientificoFacade ejbFacade;
    private List<CEventoCientifico> items = null;
    private List<Boolean> list;
    
    @PostConstruct
    public void init() {
        list = Arrays.asList(true, true, true, true, true, true, true, true, true, true);
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public void onToggle(ToggleEvent e) {
        list.set((Integer) e.getData(), e.getVisibility() == Visibility.VISIBLE);
    }
    
    private CEventoCientificoFacade getFacade() {
        return ejbFacade;
    }

    public List<CEventoCientifico> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
    }


    public CEventoCientifico getCEventoCientifico(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<CEventoCientifico> getItemsAvailableSelectMany() {
        return getFacade().findAll();
    }

    public List<CEventoCientifico> getItemsAvailableSelectOne() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = CEventoCientifico.class)
    public static class CEventoCientificoControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            CEventoCientificoController controller = (CEventoCientificoController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "cEventoCientificoController");
            return controller.getCEventoCientifico(getKey(value));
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
            if (object instanceof CEventoCientifico) {
                CEventoCientifico o = (CEventoCientifico) object;
                return getStringKey(o.getIdEC());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), CEventoCientifico.class.getName()});
                return null;
            }
        }

    }

}
