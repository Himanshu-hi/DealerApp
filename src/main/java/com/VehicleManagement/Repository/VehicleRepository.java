package com.VehicleManagement.Repository;

import com.VehicleManagement.Entity.Vehicle;
import com.VehicleManagement.Enum.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
     List<Vehicle> findByDealer_SubscriptionType(SubscriptionType subscriptionType);
}