package yu.midas.tong.spot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yu.midas.tong.spot.model.Spot;

public interface SpotRepository extends JpaRepository<Spot,Long> {

}
