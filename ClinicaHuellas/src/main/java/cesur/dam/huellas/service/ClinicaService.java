package cesur.dam.huellas.service;

import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ClinicaService {

    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteIdMascota = 1;
    private int siguienteIdVisita = 1;

    public ClinicaService() {
        cargarDatosDeEjemplo();
    }

    private void cargarDatosDeEjemplo() {
        Mascota toby = crearMascota("Toby", "Perro", LocalDate.of(2019, 3, 10), "Carlos Ruiz", "611223344");
        Mascota luna = crearMascota("Luna", "Gato", LocalDate.of(2020, 7, 21), "María García", "622334455");
        Mascota kiko = crearMascota("Kiko", "Ave", LocalDate.of(2022, 1, 5), "Juan Pérez", "633445566");
        Mascota coco = crearMascota("Coco", "Perro", LocalDate.of(2018, 11, 30), "Ana Martínez", "644556677");
        Mascota nieve = crearMascota("Nieve", "Conejo", LocalDate.of(2023, 4, 2), "Laura Gómez", "655667788");
        Mascota mia = crearMascota("Mia", "Gato", LocalDate.of(2021, 9, 14), "Pedro Sánchez", "666778899");
        Mascota rocky = crearMascota("Rocky", "Perro", LocalDate.of(2021, 4, 12), "Carlos Gómez", "612345678");

        registrarVisita(toby, LocalDate.of(2025, 2, 11), "Vacunación anual", new BigDecimal("45.00"));
        registrarVisita(toby, LocalDate.of(2025, 9, 3), "Revisión rutinaria", new BigDecimal("30.00"));
        registrarVisita(toby, LocalDate.of(2026, 5, 20), "Desparasitación", new BigDecimal("25.00"));

        registrarVisita(luna, LocalDate.of(2025, 3, 8), "Vacunación", new BigDecimal("40.00"));
        registrarVisita(luna, LocalDate.of(2025, 10, 17), "Revisión rutinaria", new BigDecimal("30.00"));
        registrarVisita(luna, LocalDate.of(2026, 6, 2), "Limpieza dental", new BigDecimal("20.00"));

        registrarVisita(kiko, LocalDate.of(2025, 6, 12), "Revisión de plumaje", new BigDecimal("15.00"));
        registrarVisita(kiko, LocalDate.of(2026, 1, 25), "Corte de uñas", new BigDecimal("10.00"));

        registrarVisita(coco, LocalDate.of(2025, 4, 9), "Revisión rutinaria", new BigDecimal("12.00"));
        registrarVisita(coco, LocalDate.of(2026, 3, 14), "Corte de uñas", new BigDecimal("8.00"));

        registrarVisita(nieve, LocalDate.of(2025, 8, 19), "Revisión", new BigDecimal("8.00"));
        registrarVisita(nieve, LocalDate.of(2026, 2, 6), "Vacunación", new BigDecimal("7.00"));

        registrarVisita(mia, LocalDate.of(2025, 5, 30), "Revisión rutinaria", new BigDecimal("10.00"));
        registrarVisita(mia, LocalDate.of(2026, 4, 22), "Corte de uñas", new BigDecimal("5.00"));

        registrarVisita(rocky, LocalDate.of(2025, 5, 12), "Vacunación anual", new BigDecimal("45.00"));
        registrarVisita(rocky, LocalDate.of(2025, 9, 4), "Revisión rutinaria", new BigDecimal("30.00"));
        registrarVisita(rocky, LocalDate.of(2026, 1, 15), "Otitis - Tratamiento", new BigDecimal("50.00"));
        registrarVisita(rocky, LocalDate.of(2026, 11, 15), "Cirugía menor (quiste)", new BigDecimal("60.00"));
    }

    public ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public Mascota crearMascota(String nombre, String especie, LocalDate fechaNacimiento,
                                String nombreDueno, String telefonoDueno) {
        Mascota mascota = new Mascota(siguienteIdMascota++, nombre.trim(), normalizar(especie),
                fechaNacimiento, nombreDueno.trim(), telefonoDueno.trim());
        mascotas.add(mascota);
        return mascota;
    }

    public void eliminarMascota(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public Visita registrarVisita(Mascota mascota, LocalDate fecha, String motivo, BigDecimal importe) {
        Visita visita = new Visita(siguienteIdVisita++, fecha, motivo.trim(), importe, mascota);
        mascota.addVisita(visita);
        return visita;
    }

    public List<Mascota> buscar(String texto, String especie) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        List<Mascota> resultado = new ArrayList<>();
        for (Mascota mascota : mascotas) {
            boolean coincideNombre = mascota.getNombre().toLowerCase().contains(filtro);
            boolean coincideEspecie = especie == null || especie.equals("Todos")
                    || mascota.getEspecie().equalsIgnoreCase(especie);
            if (coincideNombre && coincideEspecie) {
                resultado.add(mascota);
            }
        }
        return resultado;
    }

    public List<String> especies() {
        List<String> especies = new ArrayList<>(contarPorEspecie().keySet());
        return especies;
    }

    public Map<String, Integer> contarPorEspecie() {
        Map<String, Integer> conteo = new TreeMap<>();
        for (Mascota mascota : mascotas) {
            conteo.merge(mascota.getEspecie(), 1, Integer::sum);
        }
        return conteo;
    }

    public int totalVisitas() {
        int total = 0;
        for (Mascota mascota : mascotas) {
            total += mascota.getVisitas().size();
        }
        return total;
    }

    public BigDecimal totalFacturado() {
        BigDecimal total = BigDecimal.ZERO;
        for (Mascota mascota : mascotas) {
            total = total.add(mascota.getTotalFacturado());
        }
        return total;
    }

    private String normalizar(String especie) {
        String limpia = especie.trim();
        return limpia.substring(0, 1).toUpperCase() + limpia.substring(1).toLowerCase();
    }
}
