package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.models.Comment;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.CommentRepository;
import az.edu.itbrains.hamnet.repositories.ProductRepository;
import az.edu.itbrains.hamnet.repositories.UserRepository;
import az.edu.itbrains.hamnet.services.CommentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void addComment(Long productId, String email, String commentText, int rating, String displayName) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Məhsul tapılmadı"));

        Comment comment = new Comment();
        comment.setProduct(product);
        comment.setComment(commentText);
        comment.setRating(rating);
        comment.setUsername(displayName);

        if (email != null) {
            User user = userRepository.findByEmail(email);
            if (user != null) comment.setUser(user);
        }

        commentRepository.save(comment);
    }

    @Override
    @Transactional
    public boolean deleteComment(Long commentId, String email) {
        if (email == null) {
            return false;
        }

        Comment comment = commentRepository.findById(commentId).orElse(null);
        if (comment == null) {
            return false;
        }

        if (comment.getUser() == null || !comment.getUser().getEmail().equals(email)) {
            return false;
        }

        commentRepository.delete(comment);
        return true;
    }
}
