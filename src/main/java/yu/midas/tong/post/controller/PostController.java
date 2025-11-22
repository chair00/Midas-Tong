package yu.midas.tong.post.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yu.midas.tong.post.model.*;
import yu.midas.tong.post.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

//    // 글 목록 조회
//    // 필수 조건 : 장소
//    // 선택 조건 : 키워드, 정렬 기준
//    @GetMapping
//    ResponseEntity<List<PostDTO>> getAllPosts(
//            @RequestParam(name = "spotId", required = true) Long spotId) {
//        List<PostDTO> posts = postService.findPostsBySpotId(spotId);
//
//        return ResponseEntity.ok(posts);
//    }

    // 페이징 적용한 글 목록 조회
    @GetMapping
    public Page<PostDTO> getPosts(
            @RequestParam(name = "spotId", required = true) Long spotId,
            // @PageableDefault 설정
            // page: 페이지 번호 (0부터 시작)
            // size: 한 페이지에 보여줄 개수
            // sort: 정렬 기준 (created_at 내림차순 = 최신순)
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return postService.getPosts(spotId, pageable);
    }

    // 글 작성
    @PostMapping()
    ResponseEntity<PostDTO> savePost(@Valid @RequestBody PostReqDTO postReqDTO) {

        PostDTO savedPost = postService.savePost(postReqDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPost);
    }

    // 비밀번호 확인(글 수정용)
    @PostMapping("/{postId}/check-password")
    ResponseEntity<Void> checkPassword(@PathVariable Long postId,
                                         @Valid @RequestBody PwdReqDTO pwdReqDTO

    ) {

        postService.checkPassword(postId, pwdReqDTO);
        return ResponseEntity.ok().build();
    }

    // 글 삭제
    @DeleteMapping("/{postId}")
    ResponseEntity<Void> deletePost(@PathVariable Long postId,
                                    @Valid @RequestBody PwdReqDTO pwdReqDTO) {

        postService.deletePost(postId, pwdReqDTO);
        return ResponseEntity.noContent().build();
    }

    // 글 수정
    @PatchMapping("/{postId}")
    ResponseEntity<PostDTO> updatePost(@PathVariable Long postId,
                                    @Valid @RequestBody UpdatePostReqDTO updatePostReqDTO) {

        PostDTO updatedPost = postService.updatePost(postId, updatePostReqDTO);
        return ResponseEntity.ok(updatedPost);
    }

    // 글 상세 조회(질문인 경우 한정 - 답글과 함께 조회됨)
    @GetMapping("/{postId}")
    ResponseEntity<PostWithCommentsDTO> getPost(@PathVariable Long postId) {

        PostWithCommentsDTO found = postService.getPostDetail(postId);
        return ResponseEntity.ok(found);
    }
}
