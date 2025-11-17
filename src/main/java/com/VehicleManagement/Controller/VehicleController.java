package com.VehicleManagement.Controller;





import com.VehicleManagement.Entity.Vehicle;
import com.VehicleManagement.Enum.SubscriptionType;
import com.VehicleManagement.Repository.VehicleRepository;
import com.VehicleManagement.Services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private VehicleRepository vehicleRepository;

    // ✅ Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAll();
    }

    // ✅ Create a new vehicle
    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.save(vehicle);
    }

    // ✅ Delete a vehicle by ID
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleService.delete(id);
    }

    // ✅ Get vehicles belonging to premium dealers
    @GetMapping("/premium-dealers")
    public List<Vehicle> getVehiclesByPremiumDealers() {
        return vehicleRepository.findByDealer_SubscriptionType(SubscriptionType.PREMIUM);
    }
}
