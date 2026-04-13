package com.example.agentieturism.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "packages")
public class TravelPackage {
    @Id
    private String id;
    private String destinatie;
    private String tara;
    private String hotelName;
    private double pret;
    private int locuriDisponibile;
}