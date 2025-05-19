package ayuntamiento.vehiculos.model;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class Vehicle {

    private long id;
    private String nameplate;
    private String brand;
    private String model;
    private VehicleStatus type;
    private LocalDate itv;
    private LocalDate insurance;
    
    public enum VehicleStatus {
        Propio,
        Alquilado,
        Prestado
    }

    private static final String ITV_DATE_FORMAT = PropertiesUtil.getProperty("ITV_DATE_FORMAT");
    private static final DateTimeFormatter formatter_ITV = DateTimeFormatter.ofPattern(ITV_DATE_FORMAT);
    private static final String INSURANCE_DATE_FORMAT = PropertiesUtil.getProperty("INSURANCE_DATE_FORMAT");
    private static final DateTimeFormatter formatter_INSURANCE = DateTimeFormatter.ofPattern(INSURANCE_DATE_FORMAT);

    // Constructores
    public Vehicle() {
    }

    public Vehicle(String nameplate, String brand, String model, int type, String itvString, String insuranceString) {
        this.nameplate = nameplate;
        this.brand = brand;
        this.model = model;
        this.type = VehicleStatus.values()[type];
        this.itv = parseITV(itvString);
        this.insurance = parseInsurance(insuranceString);
    }

    public VehicleStatus getType() { return type; }
    public void setType(int type) { this.type = VehicleStatus.values()[type]; }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNameplate() { return nameplate; }
    public void setNameplate(String nameplate) { this.nameplate = nameplate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public LocalDate getItvDate() { return itv; }
    public void setItvDate(LocalDate itv) { this.itv = itv; }

    public String getItv() { return itv.format(formatter_ITV); }
    public void setItv(String itvString) { this.itv = parseITV(itvString); }
    
    public LocalDate getInsuranceDate() { return this.insurance; }
    public void setInsuranceDate(LocalDate insurance) { this.insurance = insurance; }
    
    public String getInsurance() { return insurance.format(formatter_INSURANCE); }
    public void setInsurance(String dateString) { this.insurance = parseInsurance(dateString); }

    
    private LocalDate parseITV(String itvString) {
        YearMonth ym = YearMonth.parse(itvString, formatter_ITV);
        return ym.atEndOfMonth();
    }

    private LocalDate parseInsurance(String dateString) {
        if (dateString == null || dateString.isBlank()) {
            return null;
        }
        return LocalDate.parse(dateString, formatter_INSURANCE);
    }
}
