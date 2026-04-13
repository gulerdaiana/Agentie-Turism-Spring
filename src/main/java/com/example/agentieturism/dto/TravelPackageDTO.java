package com.example.agentieturism.dto;


import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Data
public class TravelPackageDTO {
    private String id;

    @NotBlank(message = "Destinația este obligatorie")
    private String destinatie;

    @NotBlank(message = "Țara este obligatorie")
    private String tara;

    private String hotelName;

    @Min(value = 0, message = "Prețul nu poate fi negativ")
    private double pret;

    @Min(value = 1, message = "Trebuie să fie cel puțin un loc disponibil")
    private int locuriDisponibile;
}
