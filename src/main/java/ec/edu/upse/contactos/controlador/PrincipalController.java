/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.upse.contactos.controlador;

import static ec.edu.upse.contactos.general.Mod_general.DIRVISTAS;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/**
 * FXML Controller class
 *
 * @author Jonat
 */
public class PrincipalController implements Initializable {

    @FXML
    private Button btn_contactos;
    @FXML
    private Button btn_telefono;
    @FXML
    private Button btn_listacontactos;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    private void acc_irContactos(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS+"contactos");
    }

    @FXML
    private void acc_irTelefono(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS+"telefonos");
    }

    @FXML
    private void acc_irListaContactos(ActionEvent event) throws IOException {
        App.setRoot(DIRVISTAS+"listacontactos");
    }

}
