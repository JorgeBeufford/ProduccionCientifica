/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CEventoCientifico;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuEcEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuEcGi;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioEc;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraEventoCientifico")
@SessionScoped
public class CControladoraEventoCientifico extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CEventoCientificoFacade ejbFacadeEC;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuEcEspecialidadFacade ejbFacadeEventoEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuEcGiFacade ejbFacadeGrupoEvento;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioEcFacade ejbFacadeUsuarioEvento;

    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CuUsuarioEc> eventosCientificos = null;
    private CuUsuarioEc selected;
    private CEventoCientifico eventoCientifico;
    private List<CUsuario> coautores;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.eventoCientifico = new CEventoCientifico();
        this.coautores = new ArrayList<>();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
    }

    public CuUsuarioEc getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioEc selected) {
        this.selected = selected;
    }

    public List<CuUsuarioEc> getEventosCientificos() {
        if (eventosCientificos == null) {
            eventosCientificos = ejbFacadeUsuarioEvento.eventosUsuario(this.usuario.getCodigo());
        }
        return eventosCientificos;
    }

    public void setEventosCientificos(List<CuUsuarioEc> eventosCientificos) {
        this.eventosCientificos = eventosCientificos;
    }

    public CEventoCientifico getEventoCientifico() {
        return eventoCientifico;
    }

    public void setEventoCientifico(CEventoCientifico eventoCientifico) {
        this.eventoCientifico = eventoCientifico;
    }

    public void crear() throws ELException {
        int idTutoria;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        eventoCientifico.setFacultad(insertarFacultad(grupos));

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }
//
//        if (this.coautoresExternos != null) {
//            Coautores += this.coautoresExternos;
//        }
        eventoCientifico.setCoautores(Coautores);

        this.ejbFacadeEC.create(new CEventoCientifico(idTutoria = ejbFacadeEC.maximoValor() + 1, eventoCientifico));
        this.eventoCientifico.setIdEC(idTutoria);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioEvento.create(new CuUsuarioEc(ejbFacadeUsuarioEvento.maximoValor() + 1, coautore, eventoCientifico));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadeEventoEspecialidad.create(new CuEcEspecialidad(ejbFacadeEventoEspecialidad.maximoValor() + 1, eventoCientifico, especiales));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoEvento.create(new CuEcGi(ejbFacadeGrupoEvento.maximoValor() + 1, grupo, eventoCientifico));
        }

        this.eventoCientifico = new CEventoCientifico();
        this.eventosCientificos = null;
        this.especialidades = new ArrayList<>();
        this.coautores = new ArrayList<>();
        this.grupos = new ArrayList<>();

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento científico registrado", "Evento científico registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() throws ELException {
        this.ejbFacadeEC.edit(this.selected.getIdEventoEC());
        this.eventosCientificos = null;
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento cientifico actualizado", "Evento cientifico actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() throws ELException {
        try {
            this.ejbFacadeUsuarioEvento.remove(this.selected);

            CEventoCientifico producto = this.ejbFacadeEC.find(this.selected.getIdEventoEC().getIdEC());

            List<CuUsuarioEc> usuarioEventos = this.ejbFacadeUsuarioEvento.usuariosEvento(producto.getIdEC());
            if (!usuarioEventos.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioEventos.size(); i++) {
                    NuevosCoautores += usuarioEventos.get(i).getIdUsuarioUEC().getNombreCitaciones();
                    if (i != usuarioEventos.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadeEC.edit(producto);
            } else {

                for (CuEcEspecialidad cuEventoEspecialidadList : this.ejbFacadeEventoEspecialidad.especialidadesEvento(producto.getIdEC())) {
                    this.ejbFacadeEventoEspecialidad.remove(cuEventoEspecialidadList);
                }

                for (CuEcGi cuGrupoEventoList : this.ejbFacadeGrupoEvento.gruposEvento(producto.getIdEC())) {
                    this.ejbFacadeGrupoEvento.remove(cuGrupoEventoList);
                }
                this.ejbFacadeEC.remove(producto);
            }
            this.eventosCientificos = null;
            this.selected = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Evento científico eliminado", "Evento científico eliminado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar evento científico", "No es posible eliminar evento científico");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }

    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
    }

}
