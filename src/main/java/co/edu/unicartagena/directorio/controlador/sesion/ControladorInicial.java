package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CFacultad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CPrograma;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import org.primefaces.model.chart.DonutChartModel;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorInicial")
@SessionScoped
public class ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacadeSesion;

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

    private DonutChartModel donutModel1;
    private DonutChartModel donutModel2;

    @PostConstruct
    public void init() {
        this.createDonutModels();
        this.usuario = null;
        images = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            images.add("" + i + ".png");
        }
    }

    private void createDonutModels() {
        donutModel1 = initDonutModel();
        donutModel1.setTitle("Donut Chart");
        donutModel1.setLegendPosition("w");

        donutModel2 = initDonutModel();
        donutModel2.setTitle("Custom Options");
        donutModel2.setLegendPosition("e");
        donutModel2.setSliceMargin(5);
        donutModel2.setShowDataLabels(true);
        donutModel2.setDataFormat("value");
        donutModel2.setShadow(false);
    }

    private DonutChartModel initDonutModel() {
        DonutChartModel model = new DonutChartModel();

        Map<String, Number> circle1 = new LinkedHashMap<>();
        circle1.put("Brand 1", 150);
        circle1.put("Brand 2", 400);
        circle1.put("Brand 3", 200);
        circle1.put("Brand 4", 10);
        model.addCircle(circle1);

        Map<String, Number> circle2 = new LinkedHashMap<>();
        circle2.put("Brand 1", 540);
        circle2.put("Brand 2", 125);
        circle2.put("Brand 3", 702);
        circle2.put("Brand 4", 421);
        model.addCircle(circle2);

        Map<String, Number> circle3 = new LinkedHashMap<>();
        circle3.put("Brand 1", 40);
        circle3.put("Brand 2", 325);
        circle3.put("Brand 3", 402);
        circle3.put("Brand 4", 421);
        model.addCircle(circle3);

        return model;
    }

    public DonutChartModel getDonutModel1() {
        return donutModel1;
    }

    public void setDonutModel1(DonutChartModel donutModel1) {
        this.donutModel1 = donutModel1;
    }

    public DonutChartModel getDonutModel2() {
        return donutModel2;
    }

    public void setDonutModel2(DonutChartModel donutModel2) {
        this.donutModel2 = donutModel2;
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

    public void aniadirEspecialidad() {
        especialidades.add(especilidad);
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
    }

    public String insertarFacultad(List<CGrupoDeInvestigacion> Grupos) {
        String facultad = "";
        for (CGrupoDeInvestigacion grupo : Grupos) {
            if (!facultad.contains(grupo.getIdGrupoPrograma().getCodFacultadP().getNombre())) {
                facultad = facultad.concat(grupo.getIdGrupoPrograma().getCodFacultadP().getNombre() + ", ");
            }
        }
        facultad = facultad.substring(0, facultad.length() - 2);
        return facultad;
    }

    public List<CFacultad> getFacultades() {
        FacesContext context = FacesContext.getCurrentInstance();
        CFacultadController cfc = context.getApplication().evaluateExpressionGet(context, "#{cFacultadController}", CFacultadController.class);
        this.facultades = cfc.getItemsAvailableSelectMany();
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
            FacesContext.getCurrentInstance().getExternalContext().redirect("/Directorio/faces/login.xhtml");
        }
    }

    public void verficarActivo() throws IOException {
        if (this.usuario != null) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("index.xhtml");
        }
    }

    public void verificarAdministracion() throws IOException {
        if ((this.usuario == null) || (this.usuario.getAdministra() != 1)) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("/Directorio/faces/login.xhtml");
        }
    }

    public void cerrarSesion() {
        try {
            this.usuario.getCSesion().setUltimaSesion(new Date());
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

    public List<CGrupoDeInvestigacion> gruposResultadoPublicacion(CPublicacionBibliografica resultados) {
        List<CGrupoDeInvestigacion> gruposResultados = new ArrayList<>();
        for (CuGrupoPublicacion union : resultados.getCuGrupoPublicacionList()) {
            gruposResultados.add(union.getIdGrupoGP());
        }
        return gruposResultados;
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

    public String direccionarGrupos(CGrupoDeInvestigacion grupo) {
        return "grupo.xhtml?cod=" + grupo.getCodigo();
    }

    public String direccionarPerfil() {
        return "ficha.xhtml?cod=" + this.usuario.getCodigo();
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
}
