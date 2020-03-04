package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CContenido;
import co.edu.unicartagena.directorio.modelo.logica.CDireccionProfesional;
import co.edu.unicartagena.directorio.modelo.logica.CEventoCientifico;
import co.edu.unicartagena.directorio.modelo.logica.CExperienciaProfesional;
import co.edu.unicartagena.directorio.modelo.logica.CFormacionAcademica;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CReconocimiento;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioContenido;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEc;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioIdioma;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioLinea;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioTutoria;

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
@ManagedBean(name = "cControladoraPerfil")
@ViewScoped
public class CControladoraPerfil extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioEspecialidadFacade ejbFacadeUsuarioEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CDireccionProfesionalFacade ejbFacadeDireccion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPublicacionFacade ejbFacadeUsuarioPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioContenidoFacade ejbFacadeUsuarioContenido;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CFormacionAcademicaFacade ejbFacadeFormacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CExperienciaProfesionalFacade ejbFacadeExperiencia;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CReconocimientoFacade ejbFacadeReconocimiento;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioEcFacade ejbFacadeUsuarioEvento;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioTutoriaFacade ejbFacadeUsuarioTutoria;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGrupo;

    private CUsuario investigador;
    private List<CPublicacionBibliografica> articulos = null;
    private List<CPublicacionBibliografica> libros = null;
    private List<CPublicacionBibliografica> capituloLibros = null;
    private List<CPublicacionBibliografica> produccion = null;
    private List<CContenido> contenidosImpresos = null;
    private List<CContenido> contenidosMultimedias = null;
    private CDireccionProfesional direccion;
    private List<CFormacionAcademica> formaciones = null;
    private List<CExperienciaProfesional> experiencias = null;
    private List<CReconocimiento> reconocimientos = null;
    private List<CEventoCientifico> eventoCientificos = null;
    private List<CuUsuarioLinea> unionesUL = null;
    private List<CuUsuarioEspecialidad> unionesUE = null;
    private List<CuUsuarioIdioma> unionesUI = null;
    private List<CuUsuarioGi> unionesUGI = null;
    private List<CuUsuarioProyecto> unionesUPr = null;
    private List<CuUsuarioTutoria> unionesUT = null;
    private String codigo;
    private FacesContext context = FacesContext.getCurrentInstance();

    private List<CPublicacionBibliografica> publicacionesFiltradas;

    public CControladoraPerfil() {
        this.codigo = this.codigo = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("cod");
    }

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public boolean renderizarLink(String link) {
        return (link != null) && (!link.equals(""));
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

    public List<CPublicacionBibliografica> getArticulos() {
        if (articulos == null) {
            articulos = new ArrayList<>();
            for (CuUsuarioPublicacion articulo : this.ejbFacadeUsuarioPublicacion.publicacionesUsuario(this.getInvestigador().getCodigo())) {
                if (articulo.getPublicacion().equals("Articulo")) {
                    articulos.add(articulo.getIdPublicacionTU());
                }
            }
        }
        return articulos;
    }

    public List<CPublicacionBibliografica> articulosOrdenados() {
        Collections.sort(this.getArticulos());
        return articulos;
    }

    public void setArticulos(List<CPublicacionBibliografica> articulos) {
        this.articulos = articulos;
    }

    public List<CPublicacionBibliografica> getLibros() {
        if (libros == null) {
            libros = new ArrayList<>();
            for (CuUsuarioPublicacion libro : this.ejbFacadeUsuarioPublicacion.publicacionesUsuario(this.getInvestigador().getCodigo())) {
                if (libro.getPublicacion().equals("Libro")) {
                    libros.add(libro.getIdPublicacionTU());
                }
            }
        }
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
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
            for (CuUsuarioPublicacion capituloLibro : this.ejbFacadeUsuarioPublicacion.publicacionesUsuario(this.getInvestigador().getCodigo())) {
                if (capituloLibro.getPublicacion().equals("CapituloLibro")) {
                    capituloLibros.add(capituloLibro.getIdPublicacionTU());
                }
            }
        }
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            Collections.sort(capituloLibros);
        }
        return capituloLibros;
    }

    public void setCapituloLibros(List<CPublicacionBibliografica> capituloLibros) {
        this.capituloLibros = capituloLibros;
    }

    public List<CContenido> getContenidosImpresos() {
        if (contenidosImpresos == null) {
            contenidosImpresos = new ArrayList<>();
            for (CuUsuarioContenido impreso : this.ejbFacadeUsuarioContenido.publicacionesUsuario(this.getInvestigador().getCodigo())) {
                if (impreso.getIdContenidoEC().getTipoContenido().equals("Impreso")) {
                    contenidosImpresos.add(impreso.getIdContenidoEC());
                }
            }
        }
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            Collections.sort(contenidosImpresos);
        }
        return contenidosImpresos;
    }

    public void setContenidosImpresos(List<CContenido> contenidosImpresos) {
        this.contenidosImpresos = contenidosImpresos;
    }

    public List<CContenido> getContenidosMultimedias() {
        if (contenidosMultimedias == null) {
            contenidosMultimedias = new ArrayList<>();
            for (CuUsuarioContenido impreso : this.ejbFacadeUsuarioContenido.publicacionesUsuario(this.getInvestigador().getCodigo())) {
                if (impreso.getIdContenidoEC().getTipoContenido().equals("Multimedia")) {
                    contenidosMultimedias.add(impreso.getIdContenidoEC());
                }
            }
        }
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            Collections.sort(contenidosMultimedias);
        }
        return contenidosMultimedias;
    }

    public void setContenidosMultimedias(List<CContenido> contenidosMultimedias) {
        this.contenidosMultimedias = contenidosMultimedias;
    }

    public CDireccionProfesional getDireccion() {
        this.direccion = ejbFacadeDireccion.find(getCodigo());
        return direccion;
    }

    public void setDireccion(CDireccionProfesional direccion) {
        this.direccion = direccion;
    }

    public List<CFormacionAcademica> getFormaciones() {
        if (formaciones == null) {
            formaciones = this.ejbFacadeFormacion.formacionesAcademicasUsuario(this.getInvestigador().getCodigo());
        }
        Collections.sort(formaciones);
        return formaciones;
    }

    public void setFormaciones(List<CFormacionAcademica> formaciones) {
        this.formaciones = formaciones;
    }

    public List<CExperienciaProfesional> getExperiencias() {
        if (experiencias == null) {
            experiencias = this.ejbFacadeExperiencia.experienciasProfesionalUsuario(this.getInvestigador().getCodigo());
        }
        Collections.sort(experiencias);
        return experiencias;
    }

    public void setExperiencias(List<CExperienciaProfesional> experiencias) {
        this.experiencias = experiencias;
    }

    public List<CReconocimiento> getReconocimientos() {
        if (reconocimientos == null) {
            reconocimientos = this.ejbFacadeReconocimiento.reconocimientosUsuario(this.getInvestigador().getCodigo());
        }
        Collections.sort(reconocimientos);
        return reconocimientos;
    }

    public void setReconocimientos(List<CReconocimiento> reconocimientos) {
        this.reconocimientos = reconocimientos;
    }

    public List<CEventoCientifico> getEventoCientificos() {
        if (eventoCientificos == null) {
            eventoCientificos = new ArrayList<>();
            for (CuUsuarioEc usuarioEvento : this.ejbFacadeUsuarioEvento.eventosUsuario(this.getInvestigador().getCodigo())) {
                eventoCientificos.add(usuarioEvento.getIdEventoEC());
            }
        }
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            Collections.sort(eventoCientificos);
        }
        return eventoCientificos;
    }

    public void setEventoCientificos(List<CEventoCientifico> eventoCientificos) {
        this.eventoCientificos = eventoCientificos;
    }

    public List<CuUsuarioLinea> getUnionesUL() {
        if (unionesUL == null) {
            unionesUL = this.getInvestigador().getCuUsuarioLineaList();
        }
        return unionesUL;
    }

    public void setUnionesUL(List<CuUsuarioLinea> unionesUL) {
        this.unionesUL = unionesUL;
    }

    public List<CuUsuarioEspecialidad> getUnionesUE() {
        if (unionesUE == null) {
            unionesUE = ejbFacadeUsuarioEspecialidad.especializacioneUsuario(this.getInvestigador().getCodigo());
        }
        return unionesUE;
    }

    public void setUnionesUE(List<CuUsuarioEspecialidad> unionesUE) {
        this.unionesUE = unionesUE;
    }

    public List<CuUsuarioIdioma> getUnionesUI() {
        if (unionesUI == null) {
            unionesUI = this.getInvestigador().getCuUsuarioIdiomaList();
        }
        return unionesUI;
    }

    public void setUnionesUI(List<CuUsuarioIdioma> unionesUI) {
        this.unionesUI = unionesUI;
    }

    public List<CuUsuarioGi> getUnionesUGI() {
        if (unionesUGI == null) {
            unionesUGI = this.ejbFacadeUsuarioGrupo.gruposUsuario(this.getInvestigador().getCodigo());
        }
        return unionesUGI;
    }

    public List<CuUsuarioProyecto> getUnionesUPr() {
        if (unionesUPr == null) {
            unionesUPr = this.getInvestigador().getCuUsuarioProyectoList();
        }
        return unionesUPr;
    }

    public void setUnionesUPr(List<CuUsuarioProyecto> unionesUPr) {
        this.unionesUPr = unionesUPr;
    }

    public List<CuUsuarioTutoria> getUnionesUT() {
        if (this.unionesUT == null) {
            this.unionesUT = new ArrayList<>();
            for (CuUsuarioTutoria usuarioTutoria : this.ejbFacadeUsuarioTutoria.tutoriasUsuario(this.getInvestigador().getCodigo())) {
                this.unionesUT.add(usuarioTutoria);
            }
        }
        return unionesUT;
    }

    public List<CPublicacionBibliografica> getPublicacionesFiltradas() {
        return publicacionesFiltradas;
    }

    public void setPublicacionesFiltradas(List<CPublicacionBibliografica> publicacionesFiltradas) {
        this.publicacionesFiltradas = publicacionesFiltradas;
    }

    public void setUnionesUT(List<CuUsuarioTutoria> unionesUT) {
        this.unionesUT = unionesUT;
    }

    public void setUnionesUGI(List<CuUsuarioGi> unionesUGI) {
        this.unionesUGI = unionesUGI;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String direccionarArticulos() {
        return "articulos?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarLibros() {
        return "libros?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarCapitulosLibros() {
        return "capitulosLibros?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarContenidosImpresos() {
        return "contenidoImpreso?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarContenidosMultimedias() {
        return "contenidoMultimedia?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarEventoCientificos() {
        return "eventoCientifico?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarReconocimientos() {
        return "reconocimientos?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarProyectos() {
        return "proyectos?faces-redirect=true&cod=" + getCodigo();
    }

    public String direccionarTutorias() {
        return "trabajosDirigidos?faces-redirect=true&cod=" + getCodigo();
    }

    @Override
    public String direccionarGrupos(CGrupoDeInvestigacion grupo) {
        return "grupo.xhtml?faces-redirect=true&cod=" + grupo.getCodigo();
    }
}
