package yu.midas.tong.comment;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // 댓글 달기
    @PostMapping
    public ResponseEntity<CommentDTO> saveComment(@Valid @RequestBody CommentReqDTO commentReqDTO) {

        CommentDTO savedComment = commentService.saveComment(commentReqDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedComment);
    }
}
