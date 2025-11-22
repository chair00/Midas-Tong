package yu.midas.tong.post.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import yu.midas.tong.common.model.BaseEntity;
import yu.midas.tong.spot.model.Spot;


@Getter
@Entity
@Table(name = "post")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Post extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "spot_id", nullable = false)
    private Spot spot;

    @Lob
    @Column(name = "content", nullable = false)
    private String content;

    @Column(name = "password", nullable = false, length = 4)
    private String password;

    @ColumnDefault("'GUESTBOOK'")
    @Enumerated(EnumType.STRING)
    @Column(name = "post_type", nullable = false, length = 50)
    private PostType type;

    @Builder
    private Post(Spot spot, String content, String password, PostType type) {
        this.spot = spot;
        this.content = content;
        this.password = password;
        this.type = type;
    }

    public static Post create(Spot spot, String content, String password, PostType type) {
        return Post.builder()
                .spot(spot)
                .content(content)
                .password(password)
                .type(type)
                .build();
    }

    public void setContent(String content){
        this.content = content;
    }

}