package com.VehicleManagement.Services;


import com.VehicleManagement.Entity.Dealer;
import com.VehicleManagement.Repository.DealerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DealerService {
    private final DealerRepository dealerRepository;

    public DealerService(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    public List<Dealer> getAll() { return dealerRepository.findAll(); }

    public Dealer getById(Long id) { return dealerRepository.findById(id).orElseThrow(); }

    public Dealer save(Dealer dealer) { return dealerRepository.save(dealer); }

    public void delete(Long id) { dealerRepository.deleteById(id); }
}

