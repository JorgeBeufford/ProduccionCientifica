package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CFacultad;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CPrograma;
import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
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
@ManagedBean(name = "cControladoraBusqueda")
@ViewScoped
public class CControladoraBusqueda extends ControladorInicial implements Serializable {
        
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioProyectoFacade ejbFacadeUsuarioProyecto;

    private FacesContext context = FacesContext.getCurrentInstance();
    protected String fac;
    protected String prog;
    protected String gArea;
    protected String mArea;
    protected String pEsp;

    protected CFacultad facultad;
    protected CPrograma programa;
    
    private String grupoInvestigacion;

    private String líneaInvestigacionGrupo;
    private String liderGrupo;
    private String clasificacion;

    private String tipoProducto;

    protected String pais;
    private String autor;  

    private String tipoTutoria;
    private int anioIniTutoria;
    private int anioFinTutoria;
    private String nombreEstudiante;
    private String tipoOrientacion;
    private String estadoTutoria;


    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.granArea = null;
        this.area = null;
        this.especilidad = null;
    }

    public String[] palabras() {
        textoBusqueda = textoBusqueda.toUpperCase();
        while (textoBusqueda.substring(0, 1).equals(" ")) {
            textoBusqueda = textoBusqueda.substring(1, textoBusqueda.length());
        }
        this.textoBusqueda = this.textoBusqueda.replace("  ", " ");
        String[] palabras = this.textoBusqueda.split(" ");
        List<String> nuevasPalabras = new ArrayList<>();

        for (String palabra : palabras) {
            if ((!palabra.equalsIgnoreCase("a")) && (!palabra.equalsIgnoreCase("e")) && (!palabra.equalsIgnoreCase("y"))
                    && (!palabra.equalsIgnoreCase("o")) && (!palabra.equalsIgnoreCase("u"))
                    && (!palabra.equalsIgnoreCase("de")) && (!palabra.equalsIgnoreCase("para"))
                    && (!palabra.equalsIgnoreCase("con")) && (!palabra.equalsIgnoreCase("el"))
                    && (!palabra.equalsIgnoreCase("la")) && (!palabra.equalsIgnoreCase("los"))
                    && (!palabra.equalsIgnoreCase("las")) && (!palabra.equalsIgnoreCase("del"))
                    && (!palabra.equalsIgnoreCase("un")) && (!palabra.equalsIgnoreCase("una"))
                    && (!palabra.equalsIgnoreCase("unos")) && (!palabra.equalsIgnoreCase("unas"))
                    && (!palabra.equalsIgnoreCase("en")) && (!palabra.equalsIgnoreCase("por"))
                    && (!palabra.equalsIgnoreCase("to")) && (!palabra.equalsIgnoreCase("and"))
                    && (!palabra.equalsIgnoreCase("or")) && (!palabra.equalsIgnoreCase("of"))
                    && (!palabra.equalsIgnoreCase("for")) && (!palabra.equalsIgnoreCase("with"))
                    && (!palabra.equalsIgnoreCase("the")) && (!palabra.equalsIgnoreCase("an"))
                    && (!palabra.equalsIgnoreCase("in")) && (!palabra.equalsIgnoreCase("que"))
                    && (!palabra.equalsIgnoreCase("that")) && (!palabra.equalsIgnoreCase("on"))) {
                nuevasPalabras.add(palabra);
            }
        }

        return nuevasPalabras.toArray(new String[nuevasPalabras.size()]);
    }         

    public List<CGrupoDeInvestigacion> gruposResultadoInvestigador(CUsuario investigador) {
        List<CGrupoDeInvestigacion> gruposResultados = new ArrayList<>();
        for (CuUsuarioGi union : investigador.getCuUsuarioGiList()) {
            gruposResultados.add(union.getCodigoGI());
        }
        return gruposResultados;
    }

    public List<CUsuario> investigadoresResultadoGrupo(CGrupoDeInvestigacion grupo) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioGi union : grupo.getCuUsuarioGiList()) {
            resultadosUsuarios.add(union.getCodigoUsuario());
        }
        return resultadosUsuarios;
    }    

    public List<CUsuario> investigadoresResultadoProyecto(CProyecto proyecto) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioProyecto union : proyecto.getCuUsuarioProyectoList()) {
            resultadosUsuarios.add(union.getIdUsuarioUPr());
        }
        return resultadosUsuarios;
    }

    public boolean renderizarTabla() {
        try {
            return this.usuario.getAdministra() == 1;
        } catch (NullPointerException e) {
            return false;
        }
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public CFacultad getFacultad() {
        return facultad;
    }

    public void setFacultad(CFacultad facultad) {
        this.facultad = facultad;
    }

    public CPrograma getPrograma() {
        return programa;
    }

    public void setPrograma(CPrograma programa) {
        this.programa = programa;
    }

    public String getGrupoInvestigacion() {
        return grupoInvestigacion;
    }

    public void setGrupoInvestigacion(String grupoInvestigacion) {
        this.grupoInvestigacion = grupoInvestigacion;
    }

    public String getLíneaInvestigacionGrupo() {
        return líneaInvestigacionGrupo;
    }

    public void setLíneaInvestigacionGrupo(String líneaInvestigacionGrupo) {
        this.líneaInvestigacionGrupo = líneaInvestigacionGrupo;
    }

    public String getLiderGrupo() {
        return liderGrupo;
    }

    public void setLiderGrupo(String liderGrupo) {
        this.liderGrupo = liderGrupo;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    
    public String getTipoTutoria() {
        return tipoTutoria;
    }

    public void setTipoTutoria(String tipoTutoria) {
        this.tipoTutoria = tipoTutoria;
    }

    public int getAnioIniTutoria() {
        return anioIniTutoria;
    }

    public void setAnioIniTutoria(int anioIniTutoria) {
        this.anioIniTutoria = anioIniTutoria;
    }

    public int getAnioFinTutoria() {
        return anioFinTutoria;
    }

    public void setAnioFinTutoria(int anioFinTutoria) {
        this.anioFinTutoria = anioFinTutoria;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getTipoOrientacion() {
        return tipoOrientacion;
    }

    public void setTipoOrientacion(String tipoOrientacion) {
        this.tipoOrientacion = tipoOrientacion;
    }

    public String getEstadoTutoria() {
        return estadoTutoria;
    }

    public void setEstadoTutoria(String estadoTutoria) {
        this.estadoTutoria = estadoTutoria;
    }

    public String getFac() {
        return fac;
    }

    public void setFac(String fac) {
        this.fac = fac;
    }

    public String getProg() {
        return prog;
    }

    public void setProg(String prog) {
        this.prog = prog;
    }

    public String getgArea() {
        return gArea;
    }

    public void setgArea(String gArea) {
        this.gArea = gArea;
    }

    public String getmArea() {
        return mArea;
    }

    public void setmArea(String mArea) {
        this.mArea = mArea;
    }

    public String getpEsp() {
        return pEsp;
    }

    public void setpEsp(String pEsp) {
        this.pEsp = pEsp;
    }

}
