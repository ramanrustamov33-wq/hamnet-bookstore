package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.models.About;
import az.edu.itbrains.hamnet.repositories.AboutRepository;
import az.edu.itbrains.hamnet.services.AboutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AboutServiceImpl implements AboutService {
    private final AboutRepository aboutRepository;

    @Override
    public List<About> getAboutDashboard() { return aboutRepository.findAll(); }

    @Override
    public void createAbout(About about) { aboutRepository.save(about); }

    @Override
    public About getAboutById(Long id) { return aboutRepository.findById(id).orElseThrow(); }

    @Override
    public void updateAbout(Long id, About aboutUpdate) {
        About about = aboutRepository.findById(id).orElseThrow();
        about.setTitle(aboutUpdate.getTitle());
        about.setDescription(aboutUpdate.getDescription());
        about.setShortDescription(aboutUpdate.getShortDescription());
        about.setPhotoUrl(aboutUpdate.getPhotoUrl());
        aboutRepository.save(about);
    }

    @Override
    public void deleteAbout(Long id) { aboutRepository.deleteById(id); }
}
