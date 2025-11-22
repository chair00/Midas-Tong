package yu.midas.tong.spot.service;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import yu.midas.tong.spot.model.Spot;
import yu.midas.tong.spot.model.SpotDTO;
import yu.midas.tong.spot.repository.SpotRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SpotService {

    private final SpotRepository spotRepository;

    public List<SpotDTO> findAll() {
        List<Spot> spots = spotRepository.findAll();
        List<SpotDTO> spotDTOS = new ArrayList<>();

        for (Spot spot : spots) {
            SpotDTO spotDTO = new SpotDTO();
            spotDTO.setSpotId(spot.getId());
            spotDTO.setSpotName(spot.getSpotName());
            spotDTO.setLatitude(spot.getLatitude());
            spotDTO.setLongitude(spot.getLongitude());
            spotDTO.setAddress(spot.getAddress());

            spotDTOS.add(spotDTO);
        }

        return spotDTOS;
    }

    public Spot findById(Long spotId) {
        return spotRepository.findById(spotId)
                .orElseThrow(() -> new IllegalArgumentException("spotId에 해당하는 장소가 없습니다."));
    }
}
