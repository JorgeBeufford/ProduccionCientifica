package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.controlador.informacion.util.JsfUtil;
import co.edu.unicartagena.directorio.modelo.logica.CGrupoDeInvestigacion;
import co.edu.unicartagena.directorio.modelo.logica.CSesion;
import co.edu.unicartagena.directorio.modelo.logica.CUsuario;
import co.edu.unicartagena.directorio.modelo.logica.CuUsuarioGi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.el.ELException;
import javax.faces.application.FacesMessage;
import org.primefaces.model.UploadedFile;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import org.apache.commons.codec.digest.DigestUtils;

/**
 *
 * @author JORGE HERNANDEZ
 */
@ManagedBean(name = "controladorFormularioRegistro")
@SessionScoped
public class ControladorFormularioRegistro extends ControladorInicial implements Serializable, IControladora {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacadeUsuario;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CSesionFacade ejbFacadeSesion;
    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CuUsuarioGiFacade ejbFacadeUsuarioGI;
    private CUsuario selected;
    private CSesion sesion;
    private List<CGrupoDeInvestigacion> gruposUsuario;
    private UploadedFile file;
    private String destino;
    private Date FechaNacimiento;

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public CUsuario getSelected() {
        return selected;
    }

    public void setSelected(CUsuario selected) {
        this.selected = selected;
    }

    public CSesion getSesion() {
        return sesion;
    }

    public void setSesion(CSesion sesion) {
        this.sesion = sesion;
    }

    public Date getFechaNacimiento() {
        return FechaNacimiento;
    }

    public void setFechaNacimiento(Date FechaNacimiento) {
        this.FechaNacimiento = FechaNacimiento;
    }

    public UploadedFile getFile() {
        return file;
    }

    public void setFile(UploadedFile file) {
        this.file = file;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public List<CGrupoDeInvestigacion> getGruposUsuario() {
        return gruposUsuario;
    }

    public void setGruposUsuario(List<CGrupoDeInvestigacion> gruposUsuario) {
        this.gruposUsuario = gruposUsuario;
    }

    public CUsuario prepareCreate() {
        selected = new CUsuario();
        initializeEmbeddableKey();
        return selected;
    }

    public void verificarRegistro() throws IOException {
        if (this.selected == null) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("registro.xhtml");
        }
    }

    public void crearRegistro() {
        FacesContext context = FacesContext.getCurrentInstance();
        this.sesion.setCodigo(this.selected.getCodigo());
        try {
            nuevoImagen();
            this.sesion.setUltimaSesion(new Date());
            this.sesion.setContrasenia(DigestUtils.md5Hex(this.sesion.getContrasenia()));
            this.sesion.setPrimeraSesion(true);
            this.selected.setAdministra(0);
            this.selected.setFechaNacimiento(DigestUtils.md5Hex(this.FechaNacimiento.toString()));
            this.selected.setCSesion(this.sesion);
            this.ejbFacadeUsuario.create(selected);
//            this.ejbFacadeSesion.create(sesion);
            for (CGrupoDeInvestigacion grupo : gruposUsuario) {
                this.ejbFacadeUsuarioGI.create(new CuUsuarioGi(ejbFacadeUsuarioGI.maximoValor() + 1, grupo, selected, "Integrante"));
            }
            ControladorInicial ci = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class);
            ci.setUsuario(selected);
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso", "Usuario registrado exitosamente");
            context.addMessage(null, facesMsg);
            context.getExternalContext().redirect("Investigador/inicio.xhtml");
        } catch (ELException | IOException e) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Aviso", "Error al realizar registro");
            context.addMessage(null, facesMsg);
        }
    }

    public void cancelarRegistro() throws IOException {
        this.selected = null;
        FacesContext.getCurrentInstance().getExternalContext().redirect("registro.xhtml");
    }

    public void nuevoImagen() {
        if (getFile().getFileName().isEmpty()) {
            this.selected.setFoto("/resources/images/perfil.jpg");
        } else {
            if (upload()) {
                this.selected.setFoto(SEPARADOR + getDestino());
                this.destino = "";
            }
        }
    }

    public boolean upload() {
        try {
            this.destino = URL + selected.getCodigo();
            File folder = new File(JsfUtil.getPath() + destino);

            if (!folder.exists()) {
                folder.mkdirs();
            }
            copyFile(getFile().getFileName(), getFile().getInputstream());
            return true;
        } catch (IOException ex) {
            return false;
        }
    }

    public void copyFile(String fileName, InputStream in) {
        try {
            this.destino += SEPARADOR + fileName;
            OutputStream out = new FileOutputStream(new File(JsfUtil.getPath() + destino));
            int read = 0;
            byte[] bytes = new byte[1024];
            while ((read = in.read(bytes)) != -1) {
                out.write(bytes, 0, read);
            }
            in.close();
            out.flush();
            out.close();
        } catch (IOException ex) {
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error al cargar foto");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }
    }
}
