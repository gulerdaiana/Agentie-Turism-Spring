package com.example.agentieturism.repository;

import com.example.agentieturism.model.TravelPackage;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PackageRepository extends MongoRepository<TravelPackage, String> {
    List<TravelPackage> findByDestinatie(String destinatie);
}