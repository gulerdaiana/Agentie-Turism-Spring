package com.example.agentieturism.service;

import com.example.agentieturism.dto.TravelPackageDTO;
import com.example.agentieturism.mapper.TravelMapper;
import com.example.agentieturism.model.TravelPackage;
import com.example.agentieturism.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TravelService {

    @Autowired
    private PackageRepository repo;

    @Autowired
    private TravelMapper mapper;

    public List<TravelPackageDTO> getAll() {
        return repo.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public TravelPackageDTO add(TravelPackageDTO dto) {

        if (dto.getPret() < 0) throw new IllegalArgumentException("Pretul nu poate fi negativ");

        TravelPackage entity = mapper.toEntity(dto);
        TravelPackage saved = repo.save(entity);
        return mapper.toDTO(saved);
    }

    public List<TravelPackageDTO> search(String d) {
        return repo.findByDestinatie(d).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }


    public synchronized String book(String id) {
        String threadName = Thread.currentThread().getName();
        System.out.println(">>> [START] Tranzactie pornita de thread-ul: " + threadName);

        try {
            Thread.sleep(3000);

            TravelPackage p = repo.findById(id).orElseThrow(() -> new RuntimeException("Pachet negasit"));

            if (p.getLocuriDisponibile() > 0) {
                p.setLocuriDisponibile(p.getLocuriDisponibile() - 1);
                repo.save(p);
                System.out.println("<<< [SUCCESS] Thread-ul " + threadName + " a finalizat rezervarea.");
                return "Rezervare confirmata de thread-ul " + threadName;
            } else {
                System.out.println("!!! [FAIL] Thread-ul " + threadName + " a gasit 0 locuri.");
                return "Nu mai sunt locuri disponibile!";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Eroare la procesarea thread-ului!";
        }
    }


    public TravelPackageDTO updatePrice(String id, double pretNou) {
        TravelPackage p = repo.findById(id).orElseThrow(() -> new RuntimeException("Pachetul nu exista"));
        if (pretNou < 0) throw new IllegalArgumentException("Pretul nu poate fi negativ!");
        p.setPret(pretNou);
        return mapper.toDTO(repo.save(p));
    }

    public void delete(String id) {
        repo.deleteById(id);
    }

    public long countAll() {
        return repo.count();
    }

    public TravelPackageDTO getDetails(String id) {
        return repo.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }
}