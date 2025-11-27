package za.ac.mycput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.mycput.model.Reservation;

public interface ReservationRepository extends JpaRepository <Reservation, Long>{
    
}
