/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoProyecto;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioProyecto;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import javax.faces.bean.ViewScoped;
import javax.servlet.ServletContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "cControladoraBusquedaProyectos")
@ViewScoped
public class CControladoraBusquedaProyectos extends CControladoraBusqueda implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioProyectoFacade ejbFacadeUsuarioProyecto;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CProyectoFacade ejbFacadeProyecto;

    private String tipoProyecto;
    private String anioIniProyecto;
    private String anioFinProyecto;
    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CProyecto> resultados = null;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.granArea = null;
        this.area = null;
        this.especilidad = null;
    }

    public CControladoraBusquedaProyectos() {
        this.textoBusqueda = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("search");
        this.fac = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("fac");
        this.prog = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("prog");
        this.gArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("gArea");
        this.mArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("mArea");
        this.pEsp = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pEsp");
        this.anioIniProyecto = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("anioI");
        this.anioFinProyecto = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("anioF");
        this.tipoProyecto = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("tipo");
    }

    public List<CProyecto> resultadosProyectos() {
        List<CProyecto> proyectos = ejbFacadeProyecto.findAll();
        List<CProyecto> resultados = new ArrayList<>();

        if ((this.pEsp != null) && (!this.pEsp.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < proyectos.size()) {
                for (int j = 0; j < proyectos.get(i).getCuProyectoEspecialidadList().size(); j++) {
                    if (proyectos.get(i).getCuProyectoEspecialidadList().get(j).getIdEspecialidadPrE().equals(this.especilidad)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    proyectos.remove(i);
                } else {
                    i++;
                }
            }
        } else {
            if ((this.mArea != null) && (!this.mArea.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < proyectos.size()) {
                    for (int j = 0; j < proyectos.get(i).getCuProyectoEspecialidadList().size(); j++) {
                        if (proyectos.get(i).getCuProyectoEspecialidadList().get(j).getIdEspecialidadPrE().getIdArea().getIdArea().equals(Integer.parseInt(this.mArea))) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        proyectos.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            } else {
                if ((this.gArea != null) && (!this.gArea.equals(""))) {
                    boolean esta = false;
                    int i = 0;
                    while (i < proyectos.size()) {
                        for (int j = 0; j < proyectos.get(i).getCuProyectoEspecialidadList().size(); j++) {
                            if (proyectos.get(i).getCuProyectoEspecialidadList().get(j).getIdEspecialidadPrE().getIdArea().getIdGranArea().getIdGranArea().equals(Integer.parseInt(this.gArea))) {
                                esta = true;
                            }
                        }
                        if (!esta) {
                            proyectos.remove(i);
                        } else {
                            i++;
                            esta = false;
                        }
                    }
                }
            }
        }

        if ((this.prog != null) && (!this.prog.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < proyectos.size()) {
                for (int j = 0; j < proyectos.get(i).getCuGrupoProyectoList().size(); j++) {
                    if (proyectos.get(i).getCuGrupoProyectoList().get(j).getIdGrupoGPr().getIdGrupoPrograma().getCodigo().equals(this.prog)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    proyectos.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        } else {
            if ((this.fac != null) && (!this.fac.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < proyectos.size()) {
                    for (int j = 0; j < proyectos.get(i).getCuGrupoProyectoList().size(); j++) {
                        if (proyectos.get(i).getCuGrupoProyectoList().get(j).getIdGrupoGPr().getIdGrupoPrograma().getCodFacultadP().getCodigo().equals(this.fac)) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        proyectos.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            }
        }

        if ((this.anioFinProyecto != null) && (!this.anioFinProyecto.equals(""))) {
            int anioConverter;
            Calendar fecha = Calendar.getInstance();
            int i = 0;
            while (i < proyectos.size()) {
                if (proyectos.get(i).getFechaFinal() != null) {
                    fecha.setTime(proyectos.get(i).getFechaFinal());
                    anioConverter = fecha.get(Calendar.YEAR);
                    if (anioConverter == Integer.parseInt(anioFinProyecto)) {
                        i++;
                    } else {
                        proyectos.remove(i);
                    }
                } else {
                    proyectos.remove(i);
                }
            }
        }

        if ((this.anioIniProyecto != null) && (!this.anioIniProyecto.equals(""))) {
            int anioConverter;
            Calendar fecha = Calendar.getInstance();
            int i = 0;
            while (i < proyectos.size()) {
                fecha.setTime(proyectos.get(i).getFechaInicio());
                anioConverter = fecha.get(Calendar.YEAR);                
                if (anioConverter == Integer.parseInt(anioIniProyecto)) {
                    i++;
                } else {
                    proyectos.remove(i);
                }
            }
        }

        if ((this.tipoProyecto
                != null) && (!this.tipoProyecto.equals(
                        ""))) {
            int i = 0;
            while (i < proyectos.size()) {
                if (proyectos.get(i).getTipo().equals(this.tipoProyecto)) {
                    i++;
                } else {
                    proyectos.remove(i);
                }
            }
        }

        if (this.textoBusqueda == null) {
            return proyectos;
        }
        String[] palabras = this.palabras();

        for (CProyecto resultado : proyectos) {
            Calendar finicio = Calendar.getInstance(), ffinal = Calendar.getInstance();
            finicio.setTime(resultado.getFechaInicio());
            ffinal.setTime(resultado.getFechaInicio());

            if (palabras.length != 1) {
                for (String palabra : palabras) {

                    if ((resultado.getPalabrasClave().toUpperCase().contains(palabra)
                            || resultado.getTitulo().toUpperCase().contains(palabra)
                            || Integer.toString(finicio.get(Calendar.YEAR)).equalsIgnoreCase(palabra)
                            || Integer.toString(ffinal.get(Calendar.YEAR)).equalsIgnoreCase(palabra))
                            && (!resultados.contains(resultado))) {
                        resultados.add(resultado);
                        break;
                    }

                    for (CuUsuarioProyecto cuUsuarioPublicacion : resultado.getCuUsuarioProyectoList()) {
                        if ((cuUsuarioPublicacion.getIdUsuarioUPr().nombreCompleto().toUpperCase().contains(palabra)) && (!resultados.contains(resultado))) {
                            resultados.add(resultado);
                        }
                    }

                    for (CuGrupoProyecto cuGrupoPublicacionList : resultado.getCuGrupoProyectoList()) {
                        if ((cuGrupoPublicacionList.getIdGrupoGPr().getNombre().toUpperCase().contains(palabra)) && (!resultados.contains(resultado))) {
                            resultados.add(resultado);
                        }
                    }
                }
            } else {
                if (resultado.getPalabrasClave().toUpperCase().contains(textoBusqueda)
                        || resultado.getTitulo().toUpperCase().contains(textoBusqueda)
                        || Integer.toString(finicio.get(Calendar.YEAR)).equalsIgnoreCase(textoBusqueda)
                        || Integer.toString(ffinal.get(Calendar.YEAR)).equalsIgnoreCase(textoBusqueda)) {
                    resultados.add(resultado);
                }

                for (CuUsuarioProyecto cuUsuarioPublicacion : resultado.getCuUsuarioProyectoList()) {
                    if ((cuUsuarioPublicacion.getIdUsuarioUPr().nombreCompleto().toUpperCase().contains(textoBusqueda)) && (!resultados.contains(resultado))) {
                        resultados.add(resultado);
                    }
                }

                for (CuGrupoProyecto cuGrupoPublicacionList : resultado.getCuGrupoProyectoList()) {
                    if ((cuGrupoPublicacionList.getIdGrupoGPr().getNombre().toUpperCase().contains(textoBusqueda)
                            || cuGrupoPublicacionList.getIdGrupoGPr().getIdGrupoPrograma().getNombre().toUpperCase().contains(textoBusqueda)
                            || cuGrupoPublicacionList.getIdGrupoGPr().getIdGrupoPrograma().getCodFacultadP().getNombre().toUpperCase().contains(textoBusqueda)) && (!resultados.contains(resultado))) {
                        resultados.add(resultado);
                    }
                }
            }
        }
        return resultados;
    }

    public void busquedaAvanzada() throws IOException {
        ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
        String realPath = servletContext.getContextPath();

        String direccion = realPath + "/resultadosBusquedaProyectos.xhtml?";

        if ((this.textoBusqueda != null) && (!this.textoBusqueda.equals(""))) {
            direccion += "search=" + this.textoBusqueda;
        }
        if (this.especilidad != null) {
            direccion += "&pEsp=" + this.pEsp;
        } else if (this.area != null) {
            direccion += "&mArea=" + this.mArea;
        } else if (this.granArea != null) {
            direccion += "&gArea=" + this.gArea;
        }

        if (this.programa != null) {
            direccion += "&prog=" + this.prog;
        } else if (this.facultad != null) {
            direccion += "&fac=" + this.fac;
        }

        if ((this.anioIniProyecto != null) && (!this.anioIniProyecto.equals(""))) {
            direccion += "&anioI=" + this.anioIniProyecto;
        }

        if ((this.anioFinProyecto != null) && (!this.anioFinProyecto.equals(""))) {
            direccion += "&anioF=" + this.anioFinProyecto;
        }

        if ((this.tipoProyecto != null) && (this.tipoProyecto.equals(""))) {
            direccion += "&tipo=" + this.tipoProyecto;
        }
        FacesContext.getCurrentInstance().getExternalContext().redirect(direccion);
    }

    public void cualquierMomento() throws IOException {
        this.anioFinProyecto = null;
        this.anioIniProyecto = null;

        busquedaAvanzada();
    }

    public List<CProyecto> getResultados() {
        if (resultados == null) {
            this.resultados = this.resultadosProyectos();
        }
        return resultados;
    }

    public void setResultados(List<CProyecto> resultados) {
        this.resultados = resultados;
    }

    public String getTipoProyecto() {
        return tipoProyecto;
    }

    public void setTipoProyecto(String tipoProyecto) {
        this.tipoProyecto = tipoProyecto;
    }

    public String getAnioIniProyecto() {
        return anioIniProyecto;
    }

    public void setAnioIniProyecto(String anioIniProyecto) {
        this.anioIniProyecto = anioIniProyecto;
    }

    public String getAnioFinProyecto() {
        return anioFinProyecto;
    }

    public void setAnioFinProyecto(String anioFinProyecto) {
        this.anioFinProyecto = anioFinProyecto;
    }

}
