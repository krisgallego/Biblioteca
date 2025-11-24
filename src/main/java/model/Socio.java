package model;

public class Socio {
    private Integer id;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;

    public Socio(Integer id, String nombre, String apellido, String dni, String telefono) {
        this.id = id; 
        this.nombre = nombre; 
        this.apellido = apellido; 
        this.dni = dni; 
        this.telefono = telefono;
    }
    public Socio(String nombre, String apellido, String dni, String telefono) {
        this(null, nombre, apellido, dni, telefono);
    }
    public Integer getId() { 
        return id; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public String getApellido() { 
        return apellido; 
    }

    public String getDni() { 
        return dni; 
    }

    public String getTelefono() { 
        return telefono; 
    }

    public void setId(Integer id) { 
        this.id = id; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public void setApellido(String apellido) { 
        this.apellido = apellido; 
    }

    public void setDni(String dni) { 
        this.dni = dni; 
    }

    public void setTelefono(String telefono) { 
        this.telefono = telefono; 
    }
}
