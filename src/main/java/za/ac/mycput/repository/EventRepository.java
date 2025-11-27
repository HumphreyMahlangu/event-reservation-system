package za.ac.mycput.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.mycput.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {


    
}
