package main.EmpleadosBL;


public class EmpleadosBL {
    // Atributos de empleado - DJDLA
    int ID;
    String Nombre, Correo;
    
    // Get y Set - DJDLA
    // Obtenemos el ID del empleado - DJDLA
    public int getID() {
        return ID;
    }

    // Asignamos un ID al empleado - DJDLA
    public void setID(int ID) {
        this.ID = ID;
    }

    // Obtenemos el nombre del empleado - DJDLA
    public String getNombre() {
        return Nombre;
    }

    // Asignamos un nombre al empleado - DJDLA
    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    // Obtenemos el correo del empleado - DJDLA
    public String getCorreo() {
        return Correo;
    }

    // Asignamos un cooreo al empleado - DJDLA
    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }  
}
