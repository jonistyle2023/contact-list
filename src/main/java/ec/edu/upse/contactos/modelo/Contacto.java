/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.upse.contactos.modelo;

import java.util.ArrayList;

/**
 *
 * @author Jaime
 */
public class Contacto {
    private String cedula;
    private String nombres;
    private String direccion;
    //lista de telefonos
    private ArrayList<Telefono> telefonos=new ArrayList<Telefono>();

    public Contacto() {
    }

    public Contacto(String cedula, String nombres, String direccion) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.direccion = direccion;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Telefono> getTelefonos() {
        return telefonos;
    }

    public void addTelefono(Telefono objtelefono) {
        this.telefonos.add(objtelefono);
    }


    public void addTelefonos(Telefono objTelefono) {
        this.telefonos.add(objTelefono);
    }

    @Override
    public String toString() {
        return this.nombres != null ? this.nombres : "";
    }
}
