package model;

import java.sql.Date;

public class Prestamo {
    private Integer id;
    private String libroIsbn;
    private Integer socioId;
    private Date fechaPrestamo;
    private Date fechaDevolucionPrevista;
    private Date fechaDevolucionReal;
    private String estado;

    public Prestamo(Integer id, String libroIsbn, Integer socioId, Date fechaPrestamo, Date fechaDevolucionPrevista, Date fechaDevolucionReal, String estado) {
        this.id = id; 
        this.libroIsbn = libroIsbn; 
        this.socioId = socioId; 
        this.fechaPrestamo = fechaPrestamo; 
        this.fechaDevolucionPrevista = fechaDevolucionPrevista; 
        this.fechaDevolucionReal = fechaDevolucionReal; 
        this.estado = estado;
    }

    public Prestamo(String libroIsbn, Integer socioId, Date fechaPrestamo, Date fechaDevolucionPrevista) {
        this(null, libroIsbn, socioId, fechaPrestamo, fechaDevolucionPrevista, null, "PRESTADO");
    }

    public Integer getId() { 
        return id; 
    }

    public String getLibroIsbn() { 
        return libroIsbn; 
    }

    public Integer getSocioId() { 
        return socioId; 
    }
    
    public Date getFechaPrestamo() { 
        return fechaPrestamo; 
    }

    public Date getFechaDevolucionPrevista() { 
        return fechaDevolucionPrevista; 
    }

    public Date getFechaDevolucionReal() { 
        return fechaDevolucionReal; 
    }

    public String getEstado() { 
        return estado; 
    }

    public void setFechaDevolucionReal(Date d) { 
        this.fechaDevolucionReal = d; 
    }

    public void setEstado(String estado) { 
        this.estado = estado; 
    }
}
