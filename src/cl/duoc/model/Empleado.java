/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cl.duoc.model;

/**
 *
 * @author PV-Alumno
 */
public abstract class Empleado {
    private String idEmpleado;
    private String nombre;
    private Double sueldoBase;
    
    public Double calcularSalario() {
        return 1.0;
    }
}
