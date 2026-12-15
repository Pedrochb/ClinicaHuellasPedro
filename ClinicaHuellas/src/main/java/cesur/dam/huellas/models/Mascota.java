package cesur.dam.huellas.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Mascota {

    private final int id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String nombreDueno;
    private String telefonoDueno;
    private LocalDate ultimaVisita;
    private final List<Visita> visitas = new ArrayList<>();

    public Mascota(int id, String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public void addVisita(Visita visita) {
        visitas.add(visita);
        visitas.sort(Comparator.comparing(Visita::getFecha));
        ultimaVisita = visitas.get(visitas.size() - 1).getFecha();
    }

    public BigDecimal getTotalFacturado() {
        BigDecimal total = BigDecimal.ZERO;
        for (Visita visita : visitas) {
            total = total.add(visita.getImporte());
        }
        return total;
    }

    public String getCodigo() {
        return String.format("M-%03d", id);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getNombreDueno() { return nombreDueno; }
    public String getTelefonoDueno() { return telefonoDueno; }
    public LocalDate getUltimaVisita() { return ultimaVisita; }
    public List<Visita> getVisitas() { return visitas; }
}
