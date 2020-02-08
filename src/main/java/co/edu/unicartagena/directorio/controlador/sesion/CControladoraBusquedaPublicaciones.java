/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CPublicacionBibliografica;
import co.edu.unicartagena.directorio.modelo.logica.CuGrupoPublicacion;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioPublicacion;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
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
@ManagedBean(name = "cControladoraBusquedaPublicaciones")
@ViewScoped
public class CControladoraBusquedaPublicaciones extends CControladoraBusqueda implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CPublicacionBibliograficaFacade ejbFacadePublicacion;

    private FacesContext context = FacesContext.getCurrentInstance();

    private String anioMenor;
    private String anioMayor;
    private String revista;

    private List<CPublicacionBibliografica> publicaciones = null;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.granArea = null;
        this.area = null;
        this.especilidad = null;
    }

    public CControladoraBusquedaPublicaciones() {
        this.textoBusqueda = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("search");
        this.revista = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("revista");
        this.fac = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("fac");
        this.prog = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("prog");
        this.gArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("gArea");
        this.mArea = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("mArea");
        this.pEsp = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pEsp");
        this.anioMenor = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("anioMenor");
        this.anioMayor = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("anioMayor");
        this.pais = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("pais");
    }

    public List<CPublicacionBibliografica> resultadoPublicaciones() {
        List<CPublicacionBibliografica> publicaciones = ejbFacadePublicacion.findAll();
        List<CPublicacionBibliografica> resultados = new ArrayList<>();

        if ((this.revista != null) && (!this.revista.equals(""))) {
            int i = 0;
            while (i < publicaciones.size()) {
                try {
                    if (publicaciones.get(i).getNombreDivulgador().equalsIgnoreCase(this.revista)) {
                        i++;
                    } else {
                        publicaciones.remove(i);
                    }
                } catch (NullPointerException e) {
                    publicaciones.remove(i);
                }
            }
        }

        if ((this.pEsp != null) && (!this.pEsp.equals(""))) {
            boolean esta = false;
            int i = 0;
            while (i < publicaciones.size()) {
                for (int j = 0; j < publicaciones.get(i).getCuPublicacionEspecialidadList().size(); j++) {
                    if (publicaciones.get(i).getCuPublicacionEspecialidadList().get(j).getIdEspecialidadPE().getIdEspecialidad().equals(Integer.parseInt(this.pEsp))) {
                        esta = true;
                    }
                }
                if (!esta) {
                    publicaciones.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        } else {
            if ((this.mArea != null) && (!this.mArea.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < publicaciones.size()) {
                    for (int j = 0; j < publicaciones.get(i).getCuPublicacionEspecialidadList().size(); j++) {
                        if (publicaciones.get(i).getCuPublicacionEspecialidadList().get(j).getIdEspecialidadPE().getIdArea().getIdArea().equals(Integer.parseInt(this.mArea))) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        publicaciones.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            } else {
                if ((this.gArea != null) && (!this.gArea.equals(""))) {
                    boolean esta = false;
                    int i = 0;
                    while (i < publicaciones.size()) {
                        for (int j = 0; j < publicaciones.get(i).getCuPublicacionEspecialidadList().size(); j++) {
                            if (publicaciones.get(i).getCuPublicacionEspecialidadList().get(j).getIdEspecialidadPE().getIdArea().getIdGranArea().getIdGranArea().equals(Integer.parseInt(this.gArea))) {
                                esta = true;
                            }
                        }
                        if (!esta) {
                            publicaciones.remove(i);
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
            while (i < publicaciones.size()) {
                for (int j = 0; j < publicaciones.get(i).getCuGrupoPublicacionList().size(); j++) {
                    if (publicaciones.get(i).getCuGrupoPublicacionList().get(j).getIdGrupoGP().getIdGrupoPrograma().getCodigo().equals(this.prog)) {
                        esta = true;
                    }
                }
                if (!esta) {
                    publicaciones.remove(i);
                } else {
                    i++;
                    esta = false;
                }
            }
        } else {
            if ((this.fac != null) && (!this.fac.equals(""))) {
                boolean esta = false;
                int i = 0;
                while (i < publicaciones.size()) {
                    for (int j = 0; j < publicaciones.get(i).getCuGrupoPublicacionList().size(); j++) {
                        if (publicaciones.get(i).getCuGrupoPublicacionList().get(j).getIdGrupoGP().getIdGrupoPrograma().getCodFacultadP().getCodigo().equals(this.fac)) {
                            esta = true;
                        }
                    }
                    if (!esta) {
                        publicaciones.remove(i);
                    } else {
                        i++;
                        esta = false;
                    }
                }
            }
        }

        if ((this.anioMenor != null) && (!this.anioMenor.equals(""))) {
            int i = 0;
            while (i < publicaciones.size()) {
                if (publicaciones.get(i).getAnio() >= Integer.parseInt(anioMenor)) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if ((this.anioMayor != null) && (!this.anioMayor.equals(""))) {
            int i = 0;
            while (i < publicaciones.size()) {
                if (publicaciones.get(i).getAnio() <= Integer.parseInt(anioMayor)) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if ((this.pais != null) && (!this.pais.equals(""))) {
            int i = 0;
            while (i < publicaciones.size()) {
                if (publicaciones.get(i).getPais().equalsIgnoreCase(this.pais)) {
                    i++;
                } else {
                    publicaciones.remove(i);
                }
            }
        }

        if (this.textoBusqueda == null) {
            return publicaciones;
        }

        String[] palabras = this.palabras();

        for (CPublicacionBibliografica resultado : publicaciones) {
            if (palabras.length != 1) {
                for (String palabra : palabras) {

                    if ((resultado.getPalabrasClave().toUpperCase().contains(palabra)
                            || resultado.getPais().toUpperCase().contains(palabra)
                            || resultado.getPublicacionTipo().equalsIgnoreCase(palabra)
                            || Integer.toString(resultado.getAnio()).toUpperCase().contains(palabra)
                            || resultado.getTitulo().toUpperCase().contains(palabra))
                            && (!resultados.contains(resultado))) {
                        resultados.add(resultado);
                        break;
                    }

                    for (CuUsuarioPublicacion cuUsuarioPublicacion : resultado.getCuUsuarioPublicacionList()) {
                        if ((cuUsuarioPublicacion.getIdUsuarioTU().nombreCompleto().toUpperCase().contains(palabra))
                                && (!resultados.contains(resultado))) {
                            resultados.add(resultado);
                        }
                    }

                    for (CuGrupoPublicacion cuGrupoPublicacionList : resultado.getCuGrupoPublicacionList()) {
                        if ((cuGrupoPublicacionList.getIdGrupoGP().getNombre().toUpperCase().contains(palabra)
                                || cuGrupoPublicacionList.getIdGrupoGP().getIdGrupoPrograma().getNombre().toUpperCase().contains(palabra)
                                || cuGrupoPublicacionList.getIdGrupoGP().getIdGrupoPrograma().getCodFacultadP().getNombre().toUpperCase().contains(palabra))
                                && (!resultados.contains(resultado))) {
                            resultados.add(resultado);
                        }
                    }
                }
            } else {

                if (resultado.getPalabrasClave().toUpperCase().contains(textoBusqueda)
                        || resultado.getTitulo().toUpperCase().contains(textoBusqueda)
                        || resultado.getPais().toUpperCase().contains(textoBusqueda)
                        || resultado.getPublicacionTipo().equalsIgnoreCase(textoBusqueda)
                        || Integer.toString(resultado.getAnio()).toUpperCase().contains(textoBusqueda)) {
                    resultados.add(resultado);
                }

                for (CuUsuarioPublicacion cuUsuarioPublicacion : resultado.getCuUsuarioPublicacionList()) {
                    if ((cuUsuarioPublicacion.getIdUsuarioTU().nombreCompleto().toUpperCase().contains(textoBusqueda))
                            && (!resultados.contains(resultado))) {
                        resultados.add(resultado);
                    }
                }

                for (CuGrupoPublicacion cuGrupoPublicacionList : resultado.getCuGrupoPublicacionList()) {
                    if ((cuGrupoPublicacionList.getIdGrupoGP().getNombre().toUpperCase().contains(textoBusqueda)
                            || cuGrupoPublicacionList.getIdGrupoGP().getIdGrupoPrograma().getNombre().toUpperCase().contains(textoBusqueda)
                            || cuGrupoPublicacionList.getIdGrupoGP().getIdGrupoPrograma().getCodFacultadP().getNombre().toUpperCase().contains(textoBusqueda)) && (!resultados.contains(resultado))) {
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
        String direccion = realPath + "/resultadosBusquedaPublicacion.xhtml?";

        if ((this.textoBusqueda != null) && (!this.textoBusqueda.equals(""))) {
            direccion += "search=" + this.textoBusqueda;
        }
        if ((this.revista != null) && (!this.revista.equals(""))) {
            direccion += "&revista=" + this.revista;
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

        if ((this.anioMenor != null) && (!this.anioMenor.equals(""))) {
            direccion += "&anioMenor=" + this.anioMenor;
        }

        if ((this.anioMayor != null) && (!this.anioMayor.equals(""))) {
            direccion += "&anioMayor=" + this.anioMayor;
        }

        if ((this.pais != null) && (!this.pais.equals(""))) {
            direccion += "&pais=" + this.pais;
        }
        FacesContext.getCurrentInstance().getExternalContext().redirect(direccion);
    }

    public void cualquierMomento() throws IOException {
        this.anioMayor = null;
        this.anioMenor = null;

        busquedaAvanzada();
    }

    public List<CPublicacionBibliografica> getPublicaciones() {
        if (this.publicaciones == null) {
            this.publicaciones = resultadoPublicaciones();
        }
        if (!this.renderizarReporte()) {
            Collections.sort(publicaciones);
        }
        return publicaciones;
    }

    public void setPublicaciones(List<CPublicacionBibliografica> publicaciones) {
        this.publicaciones = publicaciones;
    }

    public String getAnioMenor() {
        return anioMenor;
    }

    public void setAnioMenor(String anioMenor) {
        this.anioMenor = anioMenor;
    }

    public String getAnioMayor() {
        return anioMayor;
    }

    public void setAnioMayor(String anioMayor) {
        this.anioMayor = anioMayor;
    }

    public String getRevista() {
        return revista;
    }

    public void setRevista(String revista) {
        this.revista = revista;
    }

}
