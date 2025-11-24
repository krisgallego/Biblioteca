package model;

public class Autor {
    private Integer id;
    private String nombre;
    private String nacionalidad;

    public Autor(Integer id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public Autor(String nombre, String nacionalidad) { 
        this(null, nombre, nacionalidad);
    }
    
    public Integer getId() { 
        return id; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public String getNacionalidad() { 
        return nacionalidad; 
    }

    public void setId(Integer id) { 
        this.id = id; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public void setNacionalidad(String nacionalidad) { 
        this.nacionalidad = nacionalidad; 
    }
}
