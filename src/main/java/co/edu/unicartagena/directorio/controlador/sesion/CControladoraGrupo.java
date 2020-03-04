package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CContenido;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CReconocimiento;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoContenido;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoLinea;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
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
@ManagedBean(name = "cControladoraGrupo")
@ViewScoped
public class CControladoraGrupo extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade ejbFacadeGrupo;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGI;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoLineaFacade ejbFacadeGrupoLinea;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CReconocimientoFacade ejbFacadeReconocimiento;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPublicacionFacade ejbFacadeGrupoPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoProyectoFacade ejbFacadeGrupoProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoContenidoFacade ejbFacaadeGrupoContenido;

    private String codigo;
    private CGrupoDeInvestigacion grupo;
    private List<CPublicacionBibliografica> articulos = null;
    private List<CPublicacionBibliografica> libros = null;
    private List<CPublicacionBibliografica> capituloLibros = null;
    private List<CPublicacionBibliografica> unionesUP = null;
    private List<CuUsuarioGi> unionesUGI = null;
    private List<CuGrupoLinea> unionesGL = null;
    private List<CReconocimiento> reconocimientos = null;
    private List<CProyecto> unionesUPr = null;
    private List<CContenido> impresos = null;
    private List<CContenido> multimedias = null;
    private List<CuGrupoContenido> unionesCC = null;
    private FacesContext context = FacesContext.getCurrentInstance();

    public CControladoraGrupo() {
        this.codigo = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("cod");
    }

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public CGrupoDeInvestigacion getGrupo() {
        this.grupo = ejbFacadeGrupo.find(getCodigo());
        return grupo;
    }

    public void setGrupo(CGrupoDeInvestigacion grupo) {
        this.grupo = grupo;
    }

    public List<CuUsuarioGi> getUnionesUGI() {
        if (unionesUGI == null) {
            unionesUGI = ejbFacadeUsuarioGI.findAll();
            int i = 0;
            while (i < unionesUGI.size()) {
                if (!unionesUGI.get(i).getCodigoGI().getCodigo().equals(getCodigo())) {
                    unionesUGI.remove(i);
                } else {
                    i++;
                }
            }
        }
        return unionesUGI;
    }

    public void setUnionesUGI(List<CuUsuarioGi> unionesUGI) {
        this.unionesUGI = unionesUGI;
    }

    public List<CuGrupoLinea> getUnionesGL() {
        if (unionesGL == null) {
            unionesGL = this.ejbFacadeGrupoLinea.lineasGrupo(this.getGrupo().getCodigo());
        }
        return unionesGL;
    }

    public void setUnionesGL(List<CuGrupoLinea> unionesGL) {
        this.unionesGL = unionesGL;
    }

    public List<CPublicacionBibliografica> getUnionesUP() {
        if (unionesUP == null) {
            unionesUP = new ArrayList<>();
            for (CuGrupoPublicacion unionesUP1 : ejbFacadeGrupoPublicacion.findAll()) {
                if (unionesUP1.getIdGrupoGP().equals(this.getGrupo())) {
                    unionesUP.add(unionesUP1.getIdPublicacionGP());
                }
            }
        }
        return unionesUP;
    }

    public void setUnionesUP(List<CPublicacionBibliografica> unionesUP) {
        this.unionesUP = unionesUP;
    }

    public List<CPublicacionBibliografica> getArticulos() {
        if (articulos == null) {
            articulos = new ArrayList<>();
            for (CPublicacionBibliografica articulo : this.getUnionesUP()) {
                if (articulo.getPublicacionTipo().equals("Articulo")) {
                    articulos.add(articulo);
                }
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(articulos);
        }
        return articulos;
    }

    public void setArticulos(List<CPublicacionBibliografica> articulos) {
        this.articulos = articulos;
    }

    public List<CPublicacionBibliografica> getLibros() {
        if (libros == null) {
            libros = new ArrayList<>();
            for (CPublicacionBibliografica libro : this.getUnionesUP()) {
                if (libro.getPublicacionTipo().equals("Libro")) {
                    libros.add(libro);
                }
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(libros);
        }
        return libros;
    }

    public void setLibros(List<CPublicacionBibliografica> libros) {
        this.libros = libros;
    }

    public List<CPublicacionBibliografica> getCapituloLibros() {
        if (capituloLibros == null) {
            capituloLibros = new ArrayList<>();
            for (CPublicacionBibliografica capituloLibro : this.getUnionesUP()) {
                if (capituloLibro.getPublicacionTipo().equals("CapituloLibro")) {
                    capituloLibros.add(capituloLibro);
                }
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(capituloLibros);
        }
        return capituloLibros;
    }

    public void setCapituloLibros(List<CPublicacionBibliografica> capituloLibros) {
        this.capituloLibros = capituloLibros;
    }

    public List<CReconocimiento> getReconocimientos() {
        if (reconocimientos == null) {
            reconocimientos = new ArrayList<>();
            for (CuUsuarioGi unionesUGI1 : getUnionesUGI()) {
                for (CReconocimiento reconocimiento : ejbFacadeReconocimiento.findAll()) {
                    if (reconocimiento.getIdUsuarioR().getCodigo().equals(unionesUGI1.getCodigoUsuario().getCodigo())) {
                        reconocimientos.add(reconocimiento);
                    }
                }
            }
        }
        Collections.sort(reconocimientos);
        return reconocimientos;
    }

    public void setReconocimientos(List<CReconocimiento> reconocimientos) {
        this.reconocimientos = reconocimientos;
    }

    public List<CProyecto> getUnionesUPr() {
        if (unionesUPr == null) {
            unionesUPr = new ArrayList<>();
            for (CuGrupoProyecto cuGrupoProyecto : this.ejbFacadeGrupoProyecto.proyectosGrupo(this.codigo)) {
                unionesUPr.add(cuGrupoProyecto.getIdProyectoGPr());
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(unionesUPr);
        }
        return unionesUPr;
    }

    public void setUnionesUPr(List<CProyecto> unionesUPr) {
        this.unionesUPr = unionesUPr;
    }

    public List<CContenido> getImpresos() {
        if (this.impresos == null) {
            this.impresos = new ArrayList<>();
            for (CuGrupoContenido impreso : this.getUnionesCC()) {
                if (impreso.getIdContenidoGC().getTipoContenido().equals("Impreso")) {
                    this.impresos.add(impreso.getIdContenidoGC());
                }
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(impresos);
        }
        return impresos;
    }

    public void setImpresos(List<CContenido> impresos) {
        this.impresos = impresos;
    }

    public List<CContenido> getMultimedias() {
        if (this.multimedias == null) {
            this.multimedias = new ArrayList<>();
            for (CuGrupoContenido impreso : this.getUnionesCC()) {
                if (impreso.getIdContenidoGC().getTipoContenido().equals("Multimedia")) {
                    this.multimedias.add(impreso.getIdContenidoGC());
                }
            }
        }
        if (!this.renderizarReporte()) {
            Collections.sort(multimedias);
        }
        return multimedias;
    }

    public void setMultimedias(List<CContenido> multimedias) {
        this.multimedias = multimedias;
    }

    public List<CuGrupoContenido> getUnionesCC() {
        if (this.unionesCC == null) {
            this.unionesCC = this.ejbFacaadeGrupoContenido.contenidosGrupo(this.codigo);
        }
        return unionesCC;
    }

    public void setUnionesCC(List<CuGrupoContenido> unionesCC) {
        this.unionesCC = unionesCC;
    }

    public CUsuario lider() {
        CUsuario lider = null;
        for (CuUsuarioGi unionesUGI1 : getUnionesUGI()) {
            if (unionesUGI1.getCargo().equals("Lider")) {
                lider = unionesUGI1.getCodigoUsuario();
            }
        }
        return lider;
    }

    public String direccionarLider() {
        try {
            return "ficha?faces-redirect=true&cod=" + lider().getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
    }

    public String direccionarIntegrantes(CUsuario usuario) {
        try {
            return "ficha?faces-redirect=true&cod=" + usuario.getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
    }
}
