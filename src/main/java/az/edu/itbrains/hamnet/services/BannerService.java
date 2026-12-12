package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.models.About;
import az.edu.itbrains.hamnet.models.Banner;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


public interface BannerService {
    List<Banner> getAllBanners();
    List<Banner> getBannerDashboard();
    void createBanner(Banner banner);
    Banner getBannerById(Long id);
    void updateBanner(Long id, Banner banner);
    void deleteBanner(Long id);
}
