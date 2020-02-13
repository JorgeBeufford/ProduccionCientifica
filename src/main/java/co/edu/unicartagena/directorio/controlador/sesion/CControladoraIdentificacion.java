package co.edu.unicartagena.directorio.controlador.sesion;

import co.edu.unicartagena.directorio.controlador.informacion.util.JsfUtil;
import static co.edu.unicartagena.directorio.controlador.sesion.IControladora.SEPARADOR;
import static co.edu.unicartagena.directorio.controlador.sesion.IControladora.URL;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author JORGE HERNANDEZ
 */
@Named(value = "cControladoraIdentificacion")
@SessionScoped
public class CControladoraIdentificacion extends ControladorInicial implements Serializable {

    @EJB
    private co.edu.unicartagena.directorio.modelo.persistencia.CUsuarioFacade ejbFacade;

    private UploadedFile file;
    private String destino;
    private FacesContext context = FacesContext.getCurrentInstance();
    private boolean renderCreate = true;
    private boolean renderEdit = false;

    @PostConstruct
    @Override
    public void init() {
        this.usuario = context.getApplication().evaluateExpressionGet(context, "#{controladorInicial}", ControladorInicial.class).getUsuario();
    }

    public void editarUsuario() {
        nuevoImagen();
        this.ejbFacade.edit(this.usuario);
        this.setRenderEdit(false);
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Cuenta actualizada", "Cuenta actualizada");
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
    }

    public void nuevoImagen() {
        try {
            if (getFile().getFileName().isEmpty()) {
                this.usuario.setFoto("/resources/images/perfil.jpg");
            } else {
                if (upload()) {
                    this.usuario.setFoto(SEPARADOR + getDestino());
                    this.destino = "";
                }
            }
        } catch (NullPointerException e) {
        }
    }

    public boolean upload() {
        try {
            this.destino = URL + this.usuario.getCodigo() + SEPARADOR + "2";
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

    public String foto() {
        if (this.usuario.getFoto().equals("/resources/images/perfil.jpg")) {
            return "../.." + this.usuario.getFoto();
        }
        return this.usuario.getFoto();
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

}
