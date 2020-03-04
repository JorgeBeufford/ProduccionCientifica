package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.controlador.grupo.ControladoraGestionGrupo;
import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CFacultad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CPrograma;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import co.edu.unicartagena.directorio.modelo.logica.CuProyectoEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuPublicacionEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.ServletContext;
//import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorInicial")
@SessionScoped
public class ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacadeSesion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CFacultadFacade ejbFacadeFacultad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGrupo;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPublicacionFacade ejbFacadeUsuarioPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioProyectoFacade ejbFacadeUsuarioProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoPublicacionFacade ejbFacadeGrupoPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuGrupoProyectoFacade ejbFacadeGrupoProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuProyectoEspecialidadFacade ejbFacadeEspecialidadProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuPublicacionEspecialidadFacade ejbFacadeEspecialidadPublicacion;

    protected CUsuario usuario;
    private List<CFacultad> facultades = null;
    private List<String> images;
    protected CGranArea granArea;
    protected CArea area;
    protected CEspecialidad especilidad;
    protected List<CEspecialidad> especialidades;
    protected List<CGrupoDeInvestigacion> grupos;
    protected String textoBusqueda;
    protected String buscarPor;
    protected boolean renderCreate = true;
    protected boolean renderEdit = false;
    protected String contexto;

    @PostConstruct
    public void init() {
        this.usuario = null;
//        images = new ArrayList<>();
//        for (int i = 1; i <= 4; i++) {
//            images.add("" + i + ".png");
//        }
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public String getTextoBusqueda() {
        return textoBusqueda;
    }

    public void setTextoBusqueda(String textoBusqueda) {
        this.textoBusqueda = textoBusqueda;
    }

    public String getBuscarPor() {
        return buscarPor;
    }

    public void setBuscarPor(String buscarPor) {
        this.buscarPor = buscarPor;
    }

    public CUsuario getUsuario() {
        try {
            if (this.usuario.getCuUsuarioGiList().isEmpty()) {
                this.usuario.setCuUsuarioGiList(this.ejbFacadeUsuarioGrupo.gruposUsuario(this.usuario.getCodigo()));
            }
        } catch (NullPointerException e) {

        }
        return usuario;
    }

    public void setUsuario(CUsuario usuario) {
        this.usuario = usuario;
    }

    public CGranArea getGranArea() {
        return granArea;
    }

    public void setGranArea(CGranArea granArea) {
        this.granArea = granArea;
    }

    public CArea getArea() {
        return area;
    }

    public void setArea(CArea area) {
        this.area = area;
    }

    public CEspecialidad getEspecilidad() {
        return especilidad;
    }

    public void setEspecilidad(CEspecialidad especilidad) {
        this.especilidad = especilidad;
    }

    public List<CEspecialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<CEspecialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public List<CGrupoDeInvestigacion> getGrupos() {
        return grupos;
    }

    public void setGrupos(List<CGrupoDeInvestigacion> grupos) {
        this.grupos = grupos;
    }

    public String getContexto() {
        ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
        String realPath = servletContext.getContextPath(); // Sustituye "/" por el directorio ej: "/upload"            
        return realPath;
    }

    public boolean isRenderCreate() {
        return renderCreate;
    }

    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    public boolean isRenderEdit() {
        return renderEdit;
    }

    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }

    public List<CUsuario> completeCoautor(String query) {
        List<CUsuario> allCoautores = this.ejbFacadeUsuario.findAll();
        allCoautores.remove(this.usuario);
        Map<String, CUsuario> map = new HashMap<>();

        for (CUsuario allCoautore : allCoautores) {
            map.put(allCoautore.getNombres(), allCoautore);
        }
        map.remove("Vicerrectoría de investigación");

        List<CUsuario> filteredCoautores = new ArrayList<>();

        for (CUsuario skin : map.values()) {
            if (skin.nombreCompleto().toUpperCase().contains(query.toUpperCase())) {
                filteredCoautores.add(skin);
            }
        }
        return filteredCoautores;
    }

    public void aniadirEspecialidad() {
        especialidades.add(especilidad);
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
    }

    public String insertarFacultad(List<CGrupoDeInvestigacion> Grupos) {
        String facultad = "";
        if (!grupos.isEmpty()) {
            for (CGrupoDeInvestigacion grupo : Grupos) {
                if (!facultad.contains(grupo.getIdGrupoPrograma().getCodFacultadP().getNombre())) {
                    facultad = facultad.concat(grupo.getIdGrupoPrograma().getCodFacultadP().getNombre() + ", ");
                }
            }
            facultad = facultad.substring(0, facultad.length() - 2);
        }
        return facultad;
    }

    public List<CFacultad> getFacultades() {
        this.facultades = this.ejbFacadeFacultad.findAll();
        int i = 0;
        while (i < facultades.size()) {
            if (facultades.get(i).getCProgramaList().isEmpty()) {
                facultades.remove(i);
            } else {
                i++;
            }
        }
        Collections.sort(facultades);
        return facultades;
    }

    public List<CGrupoDeInvestigacion> conseguirGrupo(CFacultad facultad) {
        List<CGrupoDeInvestigacion> grupos = new ArrayList<>();
        for (CPrograma programa : facultad.getCProgramaList()) {
            for (CGrupoDeInvestigacion grupo : programa.getCGrupoDeInvestigacionList()) {
                grupos.add(grupo);
            }
        }
        return grupos;
    }

    public void setFacultades(List<CFacultad> facultades) {
        this.facultades = facultades;
    }

    public void verificarInvestigador() throws IOException {
        if ((this.usuario == null) || (this.usuario.getAdministra() != 0)) {
            FacesContext.getCurrentInstance().getExternalContext().redirect(this.getContexto() + "/login.xhtml");
        }
    }

    public void verficarActivo() throws IOException {
        if (this.usuario != null) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("index.xhtml");
        }
    }

    public void verificarAdministracion() throws IOException {
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            FacesContext.getCurrentInstance().getExternalContext().redirect(this.getContexto() + "/login.xhtml");
        }
    }

    public void cerrarSesion() {
        try {
            this.usuario.getCSesion().setUltimaSesion(new Date());
            if (this.usuario.getCSesion().getPrimeraSesion()) {
                this.usuario.getCSesion().setPrimeraSesion(false);
            }
        } catch (NullPointerException e) {

        }
        try {
            this.ejbFacadeSesion.edit(this.usuario.getCSesion());
        } catch (EJBException e) {

        }
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
    }

    public String templateInicial() {
        if (this.usuario == null) {
            return "./templates/plantillaPrincipal.xhtml";
        } else {
            if (this.usuario.getAdministra() == 0) {
                return "./templates/plantillaInvestigador.xhtml";
            } else {
                return "./templates/plantillaAdministracion.xhtml";
            }
        }
    }

    public List<CUsuario> investigadoresResultadoGrupo(CGrupoDeInvestigacion grupo) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioGi union : this.ejbFacadeUsuarioGrupo.usuariosGrupo(grupo.getCodigo())) {
            resultadosUsuarios.add(union.getCodigoUsuario());
        }
        return resultadosUsuarios;
    }

    public List<CUsuario> investigadoresResultadoProyecto(CProyecto proyecto) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioProyecto union : this.ejbFacadeUsuarioProyecto.usuariosProyecto(proyecto.getIdProyecto())) {
            resultadosUsuarios.add(union.getIdUsuarioUPr());
        }
        return resultadosUsuarios;
    }

    public List<CGrupoDeInvestigacion> gruposResultadoPublicacion(CPublicacionBibliografica resultados) {
        List<CGrupoDeInvestigacion> gruposResultados = new ArrayList<>();
        for (CuGrupoPublicacion union : this.ejbFacadeGrupoPublicacion.gruposPublicacion(resultados.getIdPublicacion())) {
            gruposResultados.add(union.getIdGrupoGP());
        }
        return gruposResultados;
    }

    public List<CGrupoDeInvestigacion> gruposResultadoProyecto(CProyecto resultados) {
        List<CGrupoDeInvestigacion> gruposResultados = new ArrayList<>();
        for (CuGrupoProyecto union : this.ejbFacadeGrupoProyecto.gruposProyecto(resultados.getIdProyecto())) {
            gruposResultados.add(union.getIdGrupoGPr());
        }
        return gruposResultados;
    }

    public List<CUsuario> investigadoresResultadoPublicacion(CPublicacionBibliografica publicacion) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioPublicacion union : this.ejbFacadeUsuarioPublicacion.usuariosPublicacion(publicacion.getIdPublicacion())) {
            resultadosUsuarios.add(union.getIdUsuarioTU());
        }
        return resultadosUsuarios;
    }

    public List<CEspecialidad> especialidadesResultadoPublicacion(CPublicacionBibliografica resultado) {
        List<CEspecialidad> especialidadesResultados = new ArrayList<>();
        for (CuPublicacionEspecialidad union : this.ejbFacadeEspecialidadPublicacion.especialidadesPublicacion(resultado.getIdPublicacion())) {
            especialidadesResultados.add(union.getIdEspecialidadPE());
        }
        return especialidadesResultados;
    }

    public List<CEspecialidad> especialidadesResultadoProyecto(CProyecto resultado) {
        List<CEspecialidad> especialidadesResultados = new ArrayList<>();
        for (CuProyectoEspecialidad union : this.ejbFacadeEspecialidadProyecto.especialidadesProyecto(resultado.getIdProyecto())) {
            especialidadesResultados.add(union.getIdEspecialidadPrE());
        }
        return especialidadesResultados;
    }

    public List<String> palabrasClaveResultadoPublicacion(CPublicacionBibliografica resultado) {
        List<String> palabrasClave = new ArrayList<>();
        palabrasClave.addAll(Arrays.asList(resultado.getPalabrasClave().split(",")));
        palabrasClave.remove(" ");
        palabrasClave.remove("");
        for (int i = 0; i < palabrasClave.size(); i++) {
            while (palabrasClave.get(i).substring(0, 1).equals(" ")) {
                palabrasClave.set(i, palabrasClave.get(i).substring(1, palabrasClave.get(i).length()));
            }
        }
        return palabrasClave;
    }

    public List<String> palabrasClaveResultadoProyecto(CProyecto resultado) {
        List<String> palabrasClave = new ArrayList<>();
        palabrasClave.addAll(Arrays.asList(resultado.getPalabrasClave().split(",")));
        palabrasClave.remove(" ");
        palabrasClave.remove("");
        for (int i = 0; i < palabrasClave.size(); i++) {
            while (palabrasClave.get(i).substring(0, 1).equals(" ")) {
                palabrasClave.set(i, palabrasClave.get(i).substring(1, palabrasClave.get(i).length()));
            }
        }
        return palabrasClave;
    }

    public void buscarPorPalabraClave(String palabraClave, String buscarPor) throws IOException {
        this.textoBusqueda = palabraClave;
        this.buscarPor = buscarPor;
        direccionarResultados();
    }

    public String buscarPorPalabraClavePublicaciones(String palabraClave) throws IOException {
        String search = palabraClave;
        return "resultadosBusquedaPublicacion.xhtml?search=" + search;
    }

    public String buscarPorPalabraClaveProyectos(String palabraClave) throws IOException {
        String search = palabraClave;
        return "resultadosBusquedaProyectos.xhtml?search=" + search;
    }

    public String direccionarGrupos(CGrupoDeInvestigacion grupo) {
        return "grupo.xhtml?cod=" + grupo.getCodigo();
    }

    public String direccionarPerfil() {
        return "ficha.xhtml?cod=" + this.usuario.getCodigo();
    }

    public String direccionarPerfil(CUsuario usuario) {
        try {
            ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
            String realPath = servletContext.getContextPath(); // Sustituye "/" por el directorio ej: "/upload"            
            return realPath + "/ficha.xhtml?cod=" + usuario.getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
    }

    public String direccionarResultados() throws IOException {
        String redireccion = "";
        switch (buscarPor) {
            case "IN":
                redireccion = "/resultadosBusquedaInvestigador?faces-redirect=true&amp;search=" + textoBusqueda;
                break;
            case "PB":
                redireccion = "/resultadosBusquedaPublicacion?faces-redirect=true&amp;search=" + textoBusqueda;
                break;
            case "PY":
                redireccion = "/resultadosBusquedaProyectos?faces-redirect=true&amp;search=" + textoBusqueda;
                break;
            case "GI":
                redireccion = "/resultadosBusquedaGrupos?faces-redirect=true&amp;search=" + textoBusqueda;
                break;
        }
        return redireccion;
    }

    public String buscar() throws IOException {
        FacesContext context = FacesContext.getCurrentInstance();
        CControladoraBusqueda cb = context.getApplication().evaluateExpressionGet(context, "#{cControladoraBusqueda}", CControladoraBusqueda.class);
        cb.setTextoBusqueda(textoBusqueda);
        cb.setBuscarPor(buscarPor);
        return cb.direccionarResultados();
    }

    public String gestionInformacionBuscar() throws IOException {
        FacesContext context = FacesContext.getCurrentInstance();
        CControladoraBusqueda cb = context.getApplication().evaluateExpressionGet(context, "#{cControladoraBusqueda}", CControladoraBusqueda.class);
        cb.setTextoBusqueda(textoBusqueda);
        cb.setBuscarPor(buscarPor);
        return cb.direccionarResultados();
    }

    public boolean renderizarReporte() {
        try {
            return this.usuario.getAdministra() == 1;
        } catch (NullPointerException e) {
            return false;
        }
    }

    public boolean renderizarGestionGupo() {
        FacesContext context = FacesContext.getCurrentInstance();
        ControladoraGestionGrupo cgg = context.getApplication().evaluateExpressionGet(context, "#{controladoraGestionGrupo}", ControladoraGestionGrupo.class);

        return cgg.getGrupo() != null;
    }
}
