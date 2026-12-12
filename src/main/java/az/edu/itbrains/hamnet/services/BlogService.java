package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.models.About;
import az.edu.itbrains.hamnet.models.Banner;
import az.edu.itbrains.hamnet.models.Blog;

import java.util.List;

public interface BlogService {
    List<Blog> getAllBlogs();
    List<Blog> getBlogDashboard();

    void createBlog(Blog blog);
    Blog getBlogById(Long id);
    Blog getBlogBySlug(String slug);
    void updateBlog(Long id, Blog blog);
    void deleteBlog(Long id);;
}
