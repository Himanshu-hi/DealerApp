package com.VehicleManagement.Controller;




import com.VehicleManagement.Entity.Dealer;
import com.VehicleManagement.Repository.DealerRepository;
import com.VehicleManagement.Services.DealerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dealers")
public class DealerController {

    @Autowired
    private DealerService dealerService;

    @Autowired
    private DealerRepository dealerRepository;


    @GetMapping("/{Allid}")
    public List<Dealer> getAllDealers() {
        return dealerService.getAll();
    }


    @GetMapping("/{id}")
    public Dealer getDealer(@PathVariable Long id) {
        return dealerService.getById(id);
    }

    //  Create new dealer
    @PostMapping
    public Dealer createDealer(@RequestBody Dealer dealer) {
        return dealerRepository.save(dealer);
    }


//    @PutMapping("/{id}")
//    public Dealer updateDealer(@PathVariable Long id, @RequestBody Dealer dealer) {
//        dealer.setId(id);
//        return dealerService.save(dealer);
//    }


    @DeleteMapping("/{id}")
    public void deleteDealer(@PathVariable Long id) {
        dealerService.delete(id);
    }
}
