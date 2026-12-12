package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.models.Comment;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;

import java.util.List;

public interface CommentService {
    void addComment(Long productId, String email, String commentText, int rating, String displayName);
    boolean deleteComment(Long commentId, String email);

}
