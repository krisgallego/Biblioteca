package model;

public class Libro {
    private String isbn;
    private String titulo;
    private Integer autorId;
    private Integer anoPublicacion;
    private Integer cantidadTotal;
    private Integer cantidadDisponible;

    public Libro(String isbn, String titulo, Integer autorId, Integer anoPublicacion, int cantidadTotal, int cantidadDisponible) {
        this.isbn = isbn; 
        this.titulo = titulo; 
        this.autorId = autorId; 
        this.anoPublicacion = anoPublicacion;
        this.cantidadTotal = cantidadTotal; 
        this.cantidadDisponible = cantidadDisponible;
    } 

    public String getIsbn() { 
        return isbn; 
    }

    public String getTitulo() { 
        return titulo; 
    }

    public Integer getAutorId() { 
        return autorId; 
    }

    public Integer getAñoPublicacion() { 
        return anoPublicacion; 
    }

    public Integer getCantidadTotal() { 
        return cantidadTotal; 
    }
    
    public Integer getCantidadDisponible() { 
        return cantidadDisponible; 
    }

    public void setTitulo(String titulo) { 
        this.titulo = titulo; 
    }

    public void setAutorId(Integer autorId) { 
        this.autorId = autorId; 
    }

    public void setAñoPublicacion(Integer año) { 
        this.anoPublicacion = año; 
    }

    public void setCantidadTotal(Integer total) { 
        this.cantidadTotal = total; 
    }

    public void setCantidadDisponible(Integer disponible) { 
        this.cantidadDisponible = disponible; 
    }
}