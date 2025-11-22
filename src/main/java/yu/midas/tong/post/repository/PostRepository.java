package yu.midas.tong.post.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import yu.midas.tong.post.model.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    //List<Post> findPostsBySpotId(Long spotId);

    // 페이징 적용
    Page<Post> findPostsBySpotId(Long spotId, Pageable pageable);
}
