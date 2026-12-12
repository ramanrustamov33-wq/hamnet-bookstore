package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.models.Language;

import java.util.List;

public interface LanguageService {
    List<Language> getAllLanguages();
    Language getLanguageById(Long id);
    boolean createLanguage(String name);
    boolean updateLanguage(Long id, String name);
    void deleteLanguage(Long id);
}
