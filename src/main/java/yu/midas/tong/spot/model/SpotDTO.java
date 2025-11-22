package yu.midas.tong.spot.model;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

// 장소 목록 조회 시 사용
@Getter
@Setter
public class SpotDTO {

    private Long spotId; // 장소 아이디

    private String spotName; // 장소 이름

    private Double latitude; // 위도

    private Double longitude; // 경도

    private String address; // 상세 주소
}
