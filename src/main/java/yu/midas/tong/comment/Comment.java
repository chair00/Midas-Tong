package yu.midas.tong.comment;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import yu.midas.tong.common.model.BaseEntity;
import yu.midas.tong.post.model.Post;
import yu.midas.tong.post.model.PostType;
import yu.midas.tong.spot.model.Spot;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "comment")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "comment_id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @NotNull
    @Lob
    @Column(name = "content", nullable = false)
    private String content;

    @Builder
    private Comment(Post post, String content) {
        this.post = post;
        this.content = content;
    }

    public static Comment create(Post post, String content) {
        return Comment.builder()
                .post(post)
                .content(content)
                .build();
    }

}