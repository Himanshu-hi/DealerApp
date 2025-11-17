package com.VehicleManagement.Services;

import com.VehicleManagement.Entity.Vehicle;
import com.VehicleManagement.Enum.SubscriptionType;
import com.VehicleManagement.Repository.VehicleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAll() { return vehicleRepository.findAll(); }

    public Vehicle save(Vehicle vehicle) { return vehicleRepository.save(vehicle); }

    public void delete(Long id) { vehicleRepository.deleteById(id); }

    public List<Vehicle> getVehiclesByPremiumDealers() {
        return vehicleRepository.findByDealer_SubscriptionType(SubscriptionType.PREMIUM);
    }
}
