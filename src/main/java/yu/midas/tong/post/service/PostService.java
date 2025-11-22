package yu.midas.tong.post.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import yu.midas.tong.comment.Comment;
import yu.midas.tong.comment.CommentRepository;
import yu.midas.tong.comment.CommentService;
import yu.midas.tong.common.exception.BusinessException;
import yu.midas.tong.common.exception.ErrorCode;
import yu.midas.tong.post.model.*;
import yu.midas.tong.post.repository.PostRepository;
import yu.midas.tong.spot.model.Spot;
import yu.midas.tong.spot.service.SpotService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final SpotService spotService;
    private final CommentRepository commentRepository;

//    // 장소 아이디로 글 목록 조회
//    public List<PostDTO> findPostsBySpotId(Long spotId) {
//        List<Post> posts = postRepository.findPostsBySpotId(spotId);
//        List<PostDTO> postDTOs = new ArrayList<>();
//        for (Post post : posts) {
//            PostDTO postDTO = new PostDTO(post);
//            postDTOs.add(postDTO);
//        }
//
//        return postDTOs;
//    }

    // 장소 아이디로 글 목록 조회(페이징)
    @Transactional(readOnly = true)
    public Page<PostDTO> getPosts(Long spotId, Pageable pageable) {

        // 1. DB에서 페이징된 Entity 목록 가져오기
        Page<Post> posts = postRepository.findPostsBySpotId(spotId, pageable);

        // 2. Entity -> DTO 변환
        // (Page도 map 함수를 지원. Stream이랑 같음)
        return posts.map(PostDTO::new);
    }

    // 글 객체 조회
    public Post findById(Long postId){

        return postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
    }

    // 글 저장
    @Transactional
    public PostDTO savePost(PostReqDTO request) {

        Spot foundSpot = spotService.findById(request.getSpotId());

        Post post = Post.create(
                foundSpot,
                request.getContent(),
                request.getPassword(),
                request.getType()
                );

        Post savedPost = postRepository.save(post);

        return new PostDTO(savedPost);
    }

    // 글 비밀번호 확인(api 연결)
    public void checkPassword(Long postId, PwdReqDTO request) {

        // 글 찾기
        Post findPost = findById(postId);

        // 비밀번호 맞는지 확인
        checkPostPassword(findPost, request.getPassword());
    }

    // 글 비밀번호 확인(내부 함수)
    public void checkPostPassword(Post post, String password) {

        if(!post.getPassword().equals(password)) {
            throw new BusinessException(ErrorCode.INVALID_PASSWORD);
        }
    }

    // 글 삭제
    @Transactional
    public void deletePost(Long postId, PwdReqDTO request) {

        checkPassword(postId, request); // 글 비밀번호 확인
        postRepository.deleteById(postId); // 글 삭제
    }

    // 글 내용 수정
    @Transactional
    public PostDTO updatePost(Long postId, @Valid UpdatePostReqDTO request) {

        Post findPost = findById(postId); // 글 찾기

        // 비밀번호 맞는지 확인
        checkPostPassword(findPost, request.getPassword());

        findPost.setContent(request.getContent()); // 글 수정(더티체킹)

        return new PostDTO(findPost);
    }

    // 글 상세 조회 with 답글 목록
    public PostWithCommentsDTO getPostDetail(Long postId) {

        // 글 찾기
        Post post = findById(postId);

        // 답글 목록 찾기
        List<Comment> comments = commentRepository.findCommentsByPostId(postId);

        return new PostWithCommentsDTO(post, comments);
    }
}
