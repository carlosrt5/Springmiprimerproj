/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tarea;

/**
 *
 * @author cr430
 */
public class java {
    id Integer;
descripcion String;
completada Boolean;

    public java(id Integer, descripcion String, completada Boolean) {
        this.Integer = Integer;
        this.String = String;
        this.Boolean = Boolean;
    }

    public void setInteger(id Integer) {
        this.Integer = Integer;
    }

    public void setString(descripcion String) {
        this.String = String;
    }

    public void setBoolean(completada Boolean) {
        this.Boolean = Boolean;
    }

    public id getInteger() {
        return Integer;
    }

    public descripcion getString() {
        return String;
    }

    public completada getBoolean() {
        return Boolean;
    }
}
