package cesur.dam.huellas.models;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Visita {

    private final int id;
    private final LocalDate fecha;
    private final String motivo;
    private final BigDecimal importe;
    private final Mascota mascota;

    public Visita(int id, LocalDate fecha, String motivo, BigDecimal importe, Mascota mascota) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
        this.mascota = mascota;
    }

    public int getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public BigDecimal getImporte() { return importe; }
    public Mascota getMascota() { return mascota; }
}
