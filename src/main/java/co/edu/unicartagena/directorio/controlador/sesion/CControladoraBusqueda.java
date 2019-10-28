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
import java.util.Calendar;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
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
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioPublicacionFacade ejbFacadeUsuarioPublicacion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CGrupoDeInvestigacionFacade ejbFacadeGrupo;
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

    private String líneaInvestigacionInvestigador;
    private String grupoInvestigacion;

    private String líneaInvestigacionGrupo;
    private String liderGrupo;
    private String clasificacion;

    private String tipoProducto;

    protected String pais;
    private String autor;

    private String tipoProyecto;
    private int anioIniProyecto;
    private int anioFinProyecto;
    private String institutoProyecto;
    private String contratoProyecto;

    private String tipoTutoria;
    private int anioIniTutoria;
    private int anioFinTutoria;
    private String nombreEstudiante;
    private String tipoOrientacion;
    private String estadoTutoria;

    private boolean renderInvestigador = false;
    private boolean renderGrupo = false;
    private boolean renderProducto = false;
    private boolean renderBibliografico = false;
    private boolean renderProyecto = false;
    private boolean renderTut = false;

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

    public void renderizarProducto() {
        switch (tipoProducto) {
            case "TP":
                renderBibliografico = true;
                renderProyecto = true;
                renderTut = true;
                break;
            case "PB":
                renderBibliografico = false;
                renderProyecto = true;
                renderTut = true;
                break;
            case "PR":
                renderBibliografico = true;
                renderProyecto = false;
                renderTut = true;
                break;
            case "TU":
                renderBibliografico = true;
                renderProyecto = true;
                renderTut = false;
                break;
        }
    }

    public List<CUsuario> resultadosInvestigador() {
        textoBusqueda = textoBusqueda.replace("  ", " ");
        while (textoBusqueda.substring(0, 1).equals(" ")) {
            textoBusqueda = textoBusqueda.substring(1, textoBusqueda.length());
        }
        String[] palabras = textoBusqueda.split(" ");
        List<CUsuario> investigadores = ejbFacadeUsuario.findAll();
        investigadores.remove(ejbFacadeUsuario.find("123456789"));
        List<CUsuario> resultados = new ArrayList<>();

        if (this.especilidad != null) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioEspecialidadList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioEspecialidadList().get(j).getIdEspecialidadUE().equals(this.especilidad)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                }
            }
        }

        if ((this.líneaInvestigacionInvestigador != null) && (!this.líneaInvestigacionInvestigador.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioLineaList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioLineaList().get(j).getIdLineaUL().getNombre().equalsIgnoreCase(líneaInvestigacionInvestigador)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                }
            }
        }

        if (this.programa != null) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioGiList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioGiList().get(j).getCodigoGI().getIdGrupoPrograma().equals(programa)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                }
            }
        } else if (this.facultad != null) {
            boolean esta = false;
            int i = 0;
            while (i < investigadores.size()) {
                for (int j = 0; j < investigadores.get(i).getCuUsuarioGiList().size(); j++) {
                    if (investigadores.get(i).getCuUsuarioGiList().get(j).getCodigoGI().getIdGrupoPrograma().getCodFacultadP().equals(facultad)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    investigadores.remove(i);
                } else {
                    i++;
                }
            }
        }

        if (!textoBusqueda.equals("")) {
            for (CUsuario resultado : investigadores) {
                if (palabras.length != 0) {
                    for (String palabra : palabras) {
                        if (resultado.nombreCompleto().contains(palabra.toUpperCase())) {
                            resultados.add(resultado);
                            break;
                        }
                    }
                } else {
                    if (resultado.nombreCompleto().contains(textoBusqueda.toUpperCase())) {
                        resultados.add(resultado);
                    }
                }
            }

            for (CUsuario investigadore : investigadores) {
                for (int j = 0; j < investigadore.getCuUsuarioGiList().size(); j++) {
                    if ((investigadore.getCuUsuarioGiList().get(j).getCodigoGI().getNombre().toUpperCase().contains(textoBusqueda.toUpperCase())) && (!resultados.contains(investigadore))) {
                        resultados.add(investigadore);
                        break;
                    }
                }
            }
        } else {
            return investigadores;
        }

        return resultados;
    }

    public List<CProyecto> resultadosProyectos() {
        textoBusqueda = textoBusqueda.toUpperCase();
        textoBusqueda = textoBusqueda.replace("  ", " ");
        String[] palabras = textoBusqueda.split(" ");
        List<CuUsuarioProyecto> publicaciones = ejbFacadeUsuarioProyecto.findAll();
        List<CProyecto> resultados = new ArrayList<>();

        if (this.especilidad != null) {
            boolean esta = false;
            int i = 0;
            while (i < publicaciones.size()) {
                for (int j = 0; j < publicaciones.get(i).getIdProyectoUPr().getCuProyectoEspecialidadList().size(); j++) {
                    if (publicaciones.get(i).getIdProyectoUPr().getCuProyectoEspecialidadList().get(j).getIdEspecialidadPrE().equals(this.especilidad)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    publicaciones.remove(i);
                } else {
                    i++;
                }
            }
        }

        if (this.programa != null) {
            int i = 0;
            while (i < publicaciones.size()) {
                if (publicaciones.get(i).getIdUsuarioUPr().getPrograma().equals(this.programa.getNombre())) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if (this.anioFinProyecto != 0) {
            int anioConverter;
            Calendar fecha = Calendar.getInstance();
            int i = 0;
            while (i < publicaciones.size()) {
                fecha.setTime(publicaciones.get(i).getIdProyectoUPr().getFechaInicio());
                anioConverter = fecha.get(Calendar.YEAR);
                if (anioConverter == anioFinProyecto) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if (this.anioIniProyecto != 0) {
            int anioConverter;
            Calendar fecha = Calendar.getInstance();
            int i = 0;
            while (i < publicaciones.size()) {
                fecha.setTime(publicaciones.get(i).getIdProyectoUPr().getFechaFinal());
                anioConverter = fecha.get(Calendar.YEAR);
                if (anioConverter == anioIniProyecto) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if ((this.tipoProyecto != null) && (!this.tipoProyecto.equals(""))) {
            int i = 0;
            while (i < publicaciones.size()) {
                if (publicaciones.get(i).getIdProyectoUPr().getTipo().equals(this.tipoProyecto)) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        for (CuUsuarioProyecto resultado : publicaciones) {
            if (palabras.length != 0) {
                for (String palabra : palabras) {
                    if (resultado.getIdProyectoUPr().getPalabrasClave().toUpperCase().contains(palabra) || resultado.getIdUsuarioUPr().nombreCompleto().contains(palabra) || resultado.getIdProyectoUPr().getTitulo().toUpperCase().contains(palabra)) {
                        if (!resultados.contains(resultado.getIdProyectoUPr())) {
                            resultados.add(resultado.getIdProyectoUPr());
                        }
                        break;
                    }
                }
            } else if (resultado.getIdProyectoUPr().getPalabrasClave().toUpperCase().contains(textoBusqueda) || resultado.getIdUsuarioUPr().nombreCompleto().contains(textoBusqueda) || resultado.getIdProyectoUPr().getTitulo().toUpperCase().contains(textoBusqueda)) {
                if (!resultados.contains(resultado.getIdProyectoUPr())) {
                    resultados.add(resultado.getIdProyectoUPr());
                }
            }
        }
        return resultados;
    }

    public List<CGrupoDeInvestigacion> resultadosGrupos() {
        textoBusqueda = textoBusqueda.toUpperCase();
        textoBusqueda = textoBusqueda.replace("  ", " ");
        String[] palabras = textoBusqueda.split(" ");
        List<CGrupoDeInvestigacion> grupos = ejbFacadeGrupo.findAll();
        List<CGrupoDeInvestigacion> resultados = new ArrayList<>();

        if ((this.líneaInvestigacionGrupo != null) && (!this.líneaInvestigacionGrupo.equals(""))) {
            int i = 0;
            boolean esta = false;
            while (i < grupos.size()) {
                for (int j = 0; j < grupos.get(i).getCuGrupoLineaList().size(); j++) {
                    if (grupos.get(i).getCuGrupoLineaList().get(j).getIdLineaGL().getNombre().equals(this.líneaInvestigacionGrupo)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    grupos.remove(i);
                } else {
                    i++;
                }
            }
        }

        if (this.programa != null) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getIdGrupoPrograma().equals(this.programa)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        }

        if ((this.clasificacion != null) && (this.clasificacion.equals(""))) {
            int i = 0;
            while (i < grupos.size()) {
                if (grupos.get(i).getClasificacion().equals(this.clasificacion)) {
                    i++;
                } else {
                    grupos.remove(i);
                }
            }
        }

        for (CGrupoDeInvestigacion resultado : grupos) {
            if (palabras.length != 0) {
                for (String palabra : palabras) {
                    if (resultado.getNombre().toUpperCase().contains(palabra)) {
                        if (!resultados.contains(resultado)) {
                            resultados.add(resultado);
                        }
                        break;
                    }
                }
            } else if (resultado.getNombre().toUpperCase().contains(textoBusqueda)) {
                if (!resultados.contains(resultado)) {
                    resultados.add(resultado);
                }
            }
        }

        for (CGrupoDeInvestigacion resultado : grupos) {
            for (CuUsuarioGi integranteGrupo : resultado.getCuUsuarioGiList()) {
                if (palabras.length != 0) {
                    for (String palabra : palabras) {
                        if (integranteGrupo.getCodigoUsuario().nombreCompleto().contains(palabra)) {
                            if (!resultados.contains(resultado)) {
                                resultados.add(resultado);
                            }
                            break;
                        }
                    }
                } else if (integranteGrupo.getCodigoUsuario().nombreCompleto().contains(textoBusqueda)) {
                    if (!resultados.contains(resultado)) {
                        resultados.add(resultado);
                    }
                }
            }
        }

        return resultados;
    }

//    public void direccionarResultadosGestionInformacion() throws IOException {
//        String redireccion = "";
//        switch (buscarPor) {
//            case "IN":
//                redireccion = "/Directorio/faces/resultadosBusquedaInvestigador.xhtml?search=" + textoBusqueda;
//                break;
//            case "PB":
//                redireccion = "/Directorio/faces/resultadosBusquedaPublicacion.xhtml?search=" + textoBusqueda;
//                break;
//            case "PY":
//                redireccion = "/Directorio/faces/resultadosBusquedaProyectos.xhtml?search=" + textoBusqueda;
//                break;
//            case "GI":
//                redireccion = "/Directorio/faces/resultadosBusquedaGrupos.xhtml?search=" + textoBusqueda;
//                break;
//        }
//        FacesContext.getCurrentInstance().getExternalContext().redirect(redireccion);
//    }
    public String direccionarPerfil(CUsuario usuario) {
        try {
            return "/Directorio/faces/ficha.xhtml?faces-redirect=true&cod=" + usuario.getCodigo();
        } catch (NullPointerException e) {
            return "";
        }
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

    public List<CUsuario> investigadoresResultadoPublicacion(CPublicacionBibliografica publicacion) {
        List<CUsuario> resultadosUsuarios = new ArrayList<>();
        for (CuUsuarioPublicacion union : publicacion.getCuUsuarioPublicacionList()) {
            resultadosUsuarios.add(union.getIdUsuarioTU());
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

    public boolean isRenderInvestigador() {
        return renderInvestigador;
    }

    public void setRenderInvestigador(boolean renderInvestigador) {
        this.renderInvestigador = renderInvestigador;
    }

    public boolean isRenderGrupo() {
        return renderGrupo;
    }

    public void setRenderGrupo(boolean renderGrupo) {
        this.renderGrupo = renderGrupo;
    }

    public boolean isRenderProducto() {
        return renderProducto;
    }

    public void setRenderProducto(boolean renderProducto) {
        this.renderProducto = renderProducto;
    }

    public boolean isRenderBibliografico() {
        return renderBibliografico;
    }

    public void setRenderBibliografico(boolean renderBibliografico) {
        this.renderBibliografico = renderBibliografico;
    }

    public boolean isRenderProyecto() {
        return renderProyecto;
    }

    public void setRenderProyecto(boolean renderProyecto) {
        this.renderProyecto = renderProyecto;
    }

    public boolean isRenderTut() {
        return renderTut;
    }

    public void setRenderTut(boolean renderTut) {
        this.renderTut = renderTut;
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

    public String getLíneaInvestigacionInvestigador() {
        return líneaInvestigacionInvestigador;
    }

    public void setLíneaInvestigacionInvestigador(String líneaInvestigacionInvestigador) {
        this.líneaInvestigacionInvestigador = líneaInvestigacionInvestigador;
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

    public String getTipoProyecto() {
        return tipoProyecto;
    }

    public void setTipoProyecto(String tipoProyecto) {
        this.tipoProyecto = tipoProyecto;
    }

    public int getAnioIniProyecto() {
        return anioIniProyecto;
    }

    public void setAnioIniProyecto(int anioIniProyecto) {
        this.anioIniProyecto = anioIniProyecto;
    }

    public int getAnioFinProyecto() {
        return anioFinProyecto;
    }

    public void setAnioFinProyecto(int anioFinProyecto) {
        this.anioFinProyecto = anioFinProyecto;
    }

    public String getInstitutoProyecto() {
        return institutoProyecto;
    }

    public void setInstitutoProyecto(String institutoProyecto) {
        this.institutoProyecto = institutoProyecto;
    }

    public String getContratoProyecto() {
        return contratoProyecto;
    }

    public void setContratoProyecto(String contratoProyecto) {
        this.contratoProyecto = contratoProyecto;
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
