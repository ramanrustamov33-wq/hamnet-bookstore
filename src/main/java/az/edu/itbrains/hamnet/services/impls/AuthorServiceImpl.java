package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.author.AuthorCreateDto;
import az.edu.itbrains.hamnet.dtos.author.AuthorDto;
import az.edu.itbrains.hamnet.dtos.author.AuthorUpdateDto;
import az.edu.itbrains.hamnet.helpers.SeoHelper;
import az.edu.itbrains.hamnet.models.Author;
import az.edu.itbrains.hamnet.repositories.AuthorRepository;
import az.edu.itbrains.hamnet.services.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;

    @Override
    public Map<Character, List<Author>> getGroupedAuthors() {
        return authorRepository.findAllByOrderByAuthorNameAsc().stream()
                .filter(a -> a.getAuthorName() != null && !a.getAuthorName().isEmpty())
                .collect(Collectors.groupingBy(
                        a -> a.getAuthorName().toUpperCase().charAt(0),
                        TreeMap::new,
                        Collectors.toList()
                ));
    }

    @Override
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Müəllif tapılmadı: id=" + id));
    }

    @Override
    public List<AuthorDto> getAllAuthorsForDropdown() {
        return authorRepository.findAllByOrderByAuthorNameAsc().stream()
                .map(a -> new AuthorDto(a.getId(), a.getAuthorName()))
                .toList();
    }

    @Override
    public List<Author> getAllAuthorsForDashboard() {
        return authorRepository.findAllByOrderByAuthorNameAsc();
    }

    @Override
    public boolean createAuthor(AuthorCreateDto authorCreate) {
        try {
            Author author = new Author();
            author.setAuthorName(authorCreate.getAuthorName());
            author.setBiography(authorCreate.getBiography());
            author.setImageUrl(authorCreate.getImageUrl());
            author.setSlug(SeoHelper.createSeoUrl(authorCreate.getAuthorName()));
            authorRepository.save(author);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean updateAuthor(Long id, AuthorUpdateDto authorUpdate) {
        try {
            Author author = authorRepository.findById(id).orElseThrow();
            author.setAuthorName(authorUpdate.getAuthorName());
            author.setBiography(authorUpdate.getBiography());
            author.setImageUrl(authorUpdate.getImageUrl());
            author.setSlug(SeoHelper.createSeoUrl(authorUpdate.getAuthorName()));
            authorRepository.save(author);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteAuthor(Long id) {
        Author author = authorRepository.findById(id).orElseThrow();

        if (author.getProducts() != null && !author.getProducts().isEmpty()) {
            return false;
        }

        authorRepository.deleteById(id);
        return true;
    }
}
