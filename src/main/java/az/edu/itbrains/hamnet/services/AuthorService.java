package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.author.AuthorCreateDto;
import az.edu.itbrains.hamnet.dtos.author.AuthorDto;
import az.edu.itbrains.hamnet.dtos.author.AuthorUpdateDto;
import az.edu.itbrains.hamnet.models.Author;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface AuthorService {

    Map<Character, List<Author>> getGroupedAuthors();
    Author getAuthorById(Long id);
    List<AuthorDto> getAllAuthorsForDropdown();
    List<Author> getAllAuthorsForDashboard();

    boolean createAuthor(AuthorCreateDto authorCreate);
    boolean updateAuthor(Long id, AuthorUpdateDto authorUpdate);
    boolean deleteAuthor(Long id);
}
