package ayuntamiento.vehiculos.model;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class Vehicle {
    private long id;
    private String matricula;
    private String marca;
    private String modelo;
    private LocalDate itv;

    private static final String ITV_DATE_FORMAT = PropertiesUtil.getProperty("ITV_DATE_FORMAT");
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ITV_DATE_FORMAT);

    // Constructores
    public Vehicle() {}

    public Vehicle(String matricula, String marca, String modelo, String itvString) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.itv = parseITV(itvString);
    }

    // Getters y setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public LocalDate getItvDate() { return itv; }
    public void setItvDate(LocalDate itv) { this.itv = itv; }

    public String getItv() { return itv.format(formatter); }
    public void setItv(String itvString) { this.itv = parseITV(itvString); }

    private LocalDate parseITV(String itvString) {
        YearMonth ym = YearMonth.parse(itvString, formatter);
        return ym.atEndOfMonth(); 
    }
}


