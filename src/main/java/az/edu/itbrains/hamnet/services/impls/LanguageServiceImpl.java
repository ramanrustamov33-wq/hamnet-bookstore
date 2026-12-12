package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.models.Language;
import az.edu.itbrains.hamnet.repositories.LanguageRepository;
import az.edu.itbrains.hamnet.services.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageServiceImpl implements LanguageService {
    private final LanguageRepository languageRepository;

    @Override
    public boolean createLanguage(String name) {

        try {
            Language language = new Language();
            language.setName(name);
            languageRepository.save(language);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean updateLanguage(Long id, String name) {
        try {
            Language language = languageRepository.findById(id).orElseThrow();
            language.setName(name);
            languageRepository.save(language);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void deleteLanguage(Long id) {
        languageRepository.deleteById(id);
    }

    @Override
    public Language getLanguageById(Long id) {
        return languageRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Language> getAllLanguages() {
        return languageRepository.findAll();
    }
}
