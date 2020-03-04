package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.modelo.logica.CArea;
import co.edu.unicartagena.directorio.modelo.logica.CEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CGranArea;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CTutoria;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuTutoriaEspecialidad;
import co.edu.unicartagena.directorio.modelo.logica.CuTutoriaGrupo;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioTutoria;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraDirigidos")
@SessionScoped
public class CControladoraDirigidos extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CTutoriaFacade ejbFacadeTutorias;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioTutoriaFacade ejbFacadeUsuarioTutoria;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuTutoriaEspecialidadFacade ejbFacadeTutoriaEspecialidad;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuTutoriaGrupoFacade ejbFacadeGrupoTutoria;

    private FacesContext context = FacesContext.getCurrentInstance();
    private List<CuUsuarioTutoria> items = null;
    private List<CTutoria> tutorias = null;
    private CTutoria tutoria;
    private CuUsuarioTutoria selected;
    private List<CUsuario> coautores;
    private boolean renderCreate = true;
    private boolean renderEdit = false;
    private String coautoresExternos;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
        this.tutoria = new CTutoria();
        this.granArea = new CGranArea();
        this.area = new CArea();
        this.especilidad = new CEspecialidad();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.coautores = new ArrayList<>();
    }

    public List<CuUsuarioTutoria> getItems() {
        if (items == null) {
            items = ejbFacadeUsuarioTutoria.tutoriasUsuario(this.usuario.getCodigo());
        }
        return items;
    }

    public void setItems(List<CuUsuarioTutoria> items) {
        this.items = items;
    }

    public CTutoria getTutoria() {
        return tutoria;
    }

    public void setTutoria(CTutoria tutoria) {
        this.tutoria = tutoria;
    }

    public CuUsuarioTutoria getSelected() {
        return selected;
    }

    public void setSelected(CuUsuarioTutoria selected) {
        this.selected = selected;
    }

    public List<CTutoria> getTutorias() {
        this.tutorias = new ArrayList<>();
        for (CuUsuarioTutoria item : getItems()) {
            this.tutorias.add(item.getIdTutoriaUT());
        }
        return tutorias;
    }

    public void setTutorias(List<CTutoria> tutorias) {
        this.tutorias = tutorias;
    }

    public List<CUsuario> getCoautores() {
        return coautores;
    }

    public void setCoautores(List<CUsuario> coautores) {
        this.coautores = coautores;
    }

    public String getCoautoresExternos() {
        return coautoresExternos;
    }

    public void setCoautoresExternos(String coautoresExternos) {
        this.coautoresExternos = coautoresExternos;
    }

    @Override
    public boolean isRenderCreate() {
        return renderCreate;
    }

    @Override
    public void setRenderCreate(boolean renderCreate) {
        this.renderCreate = renderCreate;
    }

    @Override
    public boolean isRenderEdit() {
        return renderEdit;
    }

    @Override
    public void setRenderEdit(boolean renderEdit) {
        this.renderEdit = renderEdit;
        if (this.renderEdit) {
            setRenderCreate(false);
        } else {
            setRenderCreate(true);
        }
    }

    public void crear() {
        int idTutoria;

        if (coautores == null) {
            coautores = new ArrayList<>();
        }
        coautores.add(this.usuario);

        String Coautores = "";
        for (int i = 0; i < coautores.size(); i++) {
            Coautores = Coautores.concat(coautores.get(i).getNombreCitaciones());
            if (i != coautores.size() - 1) {
                Coautores = Coautores.concat(", ");
            }
        }

        if ((this.tutoria.getCoautoresExt() != null) && (!this.tutoria.getCoautoresExt().equals(""))) {
            Coautores += ", " + tutoria.getCoautoresExt();
        }

        tutoria.setCoautores(Coautores);

        this.ejbFacadeTutorias.create(new CTutoria(idTutoria = ejbFacadeTutorias.maximoValor() + 1, tutoria));
        this.tutoria.setIdTutoria(idTutoria);

        for (CUsuario coautore : coautores) {
            this.ejbFacadeUsuarioTutoria.create(new CuUsuarioTutoria(ejbFacadeUsuarioTutoria.maximoValor() + 1, true, tutoria, coautore));
        }

        for (CEspecialidad especiales : especialidades) {
            this.ejbFacadeTutoriaEspecialidad.create(new CuTutoriaEspecialidad(ejbFacadeTutoriaEspecialidad.maximoValor() + 1, especiales, tutoria));
        }

        for (CGrupoDeInvestigacion grupo : grupos) {
            this.ejbFacadeGrupoTutoria.create(new CuTutoriaGrupo(this.ejbFacadeGrupoTutoria.maximoValor() + 1, grupo, tutoria));
        }

        this.tutoria = new CTutoria();
        this.especialidades = new ArrayList<>();
        this.grupos = new ArrayList<>();
        this.items = null;
        this.coautores = new ArrayList<>();
        this.coautoresExternos = null;

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido registrado", "Trabajo dirigido Registrado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void editar() {
        this.ejbFacadeTutorias.edit(this.selected.getIdTutoriaUT());
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido actualizado", "Trabajo dirigido actualizado");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void eliminar() {
        try {
            this.ejbFacadeUsuarioTutoria.remove(selected);

            CTutoria producto = this.ejbFacadeTutorias.find(this.selected.getIdTutoriaUT().getIdTutoria());

            List<CuUsuarioTutoria> usuarioTutorias = this.ejbFacadeUsuarioTutoria.usuariosTutoria(producto.getIdTutoria());
            if (!usuarioTutorias.isEmpty()) {
                String NuevosCoautores = "";
                for (int i = 0; i < usuarioTutorias.size(); i++) {
                    NuevosCoautores += usuarioTutorias.get(i).getIdUsuarioUT().getNombreCitaciones();
                    if (i != usuarioTutorias.size() - 1) {
                        NuevosCoautores += ", ";
                    }
                }
                producto.setCoautores(NuevosCoautores);
                this.ejbFacadeTutorias.edit(producto);
            } else {
                for (CuTutoriaEspecialidad cuTutoriaEspecialidadList : this.ejbFacadeTutoriaEspecialidad.especialidadesTutoria(producto.getIdTutoria())) {
                    this.ejbFacadeTutoriaEspecialidad.remove(cuTutoriaEspecialidadList);
                }
                for (CuTutoriaGrupo cuGrupoTutoriaList : this.ejbFacadeGrupoTutoria.gruposTutoria(producto.getIdTutoria())) {
                    this.ejbFacadeGrupoTutoria.remove(cuGrupoTutoriaList);
                }

                this.ejbFacadeTutorias.remove(producto);
            }
            this.selected = null;
            items = null;
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Trabajo dirigido/tutoría eliminado", "Trabajo dirigido/tutoría eliminado");
            FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);

        } catch (Exception e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No es posible eliminar trabajo dirigido/tutoría", "No es posible eliminar trabajo dirigido/tutoría");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
