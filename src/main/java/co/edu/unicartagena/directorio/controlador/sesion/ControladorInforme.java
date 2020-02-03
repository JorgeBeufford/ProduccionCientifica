package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.Visibility;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorInforme")
@SessionScoped
public class ControladorInforme implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CPublicacionBibliograficaFacade ejbFacadePublicacion;
    private List<CPublicacionBibliografica> resultados = null;
    private List<CPublicacionBibliografica> articulos = null;
    private List<CPublicacionBibliografica> libros = null;
    private List<CPublicacionBibliografica> capituloLibros = null;
    private List<CPublicacionBibliografica> filtrados = null;    
    private boolean disabled = true;
    private List<Boolean> list;

    @PostConstruct
    public void init() {
        llenar();
        list = Arrays.asList(true, true, true, true, true, true, true, true, true);
    }
    
    public boolean isDisabled() {
        return disabled;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public List<CPublicacionBibliografica> getResultados() {
        return resultados;
    }

    public void onToggle(ToggleEvent e) {
        list.set((Integer) e.getData(), e.getVisibility() == Visibility.VISIBLE);
    }

    public List<CPublicacionBibliografica> getArticulos() {
        if (articulos == null) {
            articulos = new ArrayList<>();
            for (CPublicacionBibliografica articulo : getResultados()) {
                if (articulo.getPublicacionTipo().equals("Articulo")) {
                    articulos.add(articulo);
                }
            }
        }
        return articulos;
    }

    public List<CPublicacionBibliografica> getLibros() {
        if (libros == null) {
            libros = new ArrayList<>();
            for (CPublicacionBibliografica libro : getResultados()) {
                if (libro.getPublicacionTipo().equals("Libro")) {
                    libros.add(libro);
                }
            }
        }
        return libros;

    }

    public List<CPublicacionBibliografica> getCapitulosLibros() {
        if (capituloLibros == null) {
            capituloLibros = new ArrayList<>();
            for (CPublicacionBibliografica capituloLibro : getResultados()) {
                if (capituloLibro.getPublicacionTipo().equals("CapituloLibro")) {
                    capituloLibros.add(capituloLibro);
                }
            }
        }
        return capituloLibros;
    }

    public void llenar() {
        resultados = ejbFacadePublicacion.findAll();
        this.disabled = true;
    }

    public List<Boolean> getList() {
        return list;
    }

    public void setList(List<Boolean> list) {
        this.list = list;
    }

    public List<CPublicacionBibliografica> getFiltrados() {
        return filtrados;
    }

    public void setFiltrados(List<CPublicacionBibliografica> filtrados) {
        this.filtrados = filtrados;
    }
   
   
}
