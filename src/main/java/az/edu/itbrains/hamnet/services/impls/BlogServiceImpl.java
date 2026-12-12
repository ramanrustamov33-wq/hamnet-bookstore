package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.helpers.SeoHelper;
import az.edu.itbrains.hamnet.models.Blog; // Yalnız Blog import edilməlidir
import az.edu.itbrains.hamnet.repositories.AuthorRepository;
import az.edu.itbrains.hamnet.repositories.BlogRepository;
import az.edu.itbrains.hamnet.services.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogServiceImpl implements BlogService {
    private final BlogRepository blogRepository;

    @Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    @Override
    public List<Blog> getBlogDashboard() {
        return blogRepository.findAll();
    }

    @Override
    public void createBlog(Blog blog) {
        blog.setSlug(generateUniqueSlug(blog.getTitle(), null));
        blogRepository.save(blog);
    }

    @Override
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id).orElseThrow();
    }

    @Override
    public Blog getBlogBySlug(String slug) {
        return blogRepository.findBySlug(slug);
    }

    @Override
    public void updateBlog(Long id, Blog blogUpdate) {
        Blog blog = blogRepository.findById(id).orElseThrow();
        blog.setTitle(blogUpdate.getTitle());
        blog.setContent(blogUpdate.getContent());
        blog.setImageUrl(blogUpdate.getImageUrl());
        blog.setCategory(blogUpdate.getCategory());
        blog.setPostDate(blogUpdate.getPostDate());
        blog.setSlug(generateUniqueSlug(blogUpdate.getTitle(), id));
        blogRepository.save(blog);
    }

    @Override
    public void deleteBlog(Long id) {
        blogRepository.deleteById(id);
    }


    private String generateUniqueSlug(String title, Long excludeId) {
        String baseSlug = SeoHelper.createSeoUrl(title);
        String slug = baseSlug;
        int counter = 1;

        while (true) {
            Blog existing = blogRepository.findBySlug(slug);
            if (existing == null || existing.getId().equals(excludeId)) {
                break;
            }
            slug = baseSlug + "-" + counter;
            counter++;
        }

        return slug;
    }
}