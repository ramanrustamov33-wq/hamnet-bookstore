package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.models.About;

import java.util.List;

public interface AboutService {
    List<About> getAboutDashboard();
    void createAbout(About about);
    About getAboutById(Long id);
    void updateAbout(Long id, About about);
    void deleteAbout(Long id);
}
