package yu.midas.tong.spot;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import yu.midas.tong.spot.model.SpotDTO;
import yu.midas.tong.spot.service.SpotService;

import java.util.List;

@RestController
@RequestMapping("/api/spots")
@RequiredArgsConstructor
public class SpotController {

    private final SpotService spotService;

    // 모든 장소 목록 조회(지도에 띄우기)
    @GetMapping
    ResponseEntity<List<SpotDTO>> getAllSpots() {
        List<SpotDTO> spotDTOS = spotService.findAll();
        return ResponseEntity.ok(spotDTOS);
    }
}
