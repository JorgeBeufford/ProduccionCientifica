
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraProduccionIndividual")
@ViewScoped
public class CControladoraProduccionIndividual implements Serializable {

    private String codigo;
    private CUsuario investigador;
    private List<CPublicacionBibliografica> produccion = null;

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;

    public CControladoraProduccionIndividual() {
        this.codigo = this.codigo = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("cod");
    }
    
    @PostConstruct
    public void init() {

    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public CUsuario getInvestigador() {
        this.investigador = ejbFacadeUsuario.find(getCodigo());
        return investigador;
    }

    public void setInvestigador(CUsuario investigador) {
        this.investigador = investigador;
    }

    public List<CPublicacionBibliografica> getProduccion() {
        if (this.produccion == null) {
            this.produccion = new ArrayList<>();
            for (CuUsuarioPublicacion articulo : this.getInvestigador().getCuUsuarioPublicacionList()) {
                this.produccion.add(articulo.getIdPublicacionTU());
            }
        }
        return produccion;
    }

    public void setProduccion(List<CPublicacionBibliografica> produccion) {
        this.produccion = produccion;
    }

}
