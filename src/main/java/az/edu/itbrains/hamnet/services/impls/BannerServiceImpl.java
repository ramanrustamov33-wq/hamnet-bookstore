package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.models.About;
import az.edu.itbrains.hamnet.models.Banner;
import az.edu.itbrains.hamnet.repositories.BannerRepository;
import az.edu.itbrains.hamnet.services.BannerService;
import az.edu.itbrains.hamnet.services.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerServiceImpl implements BannerService {
    private final BannerRepository bannerRepository;

    @Override
    public List<Banner> getBannerDashboard() { return bannerRepository.findAll(); }

    @Override
    public List<Banner> getAllBanners() {
        return bannerRepository.findAll();
    }

    @Override
    public void createBanner(Banner banner) { bannerRepository.save(banner); }

    @Override
    public Banner getBannerById(Long id) {
        return bannerRepository.findById(id).orElseThrow();
    }

    @Override
    public void updateBanner(Long id, Banner bannerUpdate) {
        Banner banner = bannerRepository.findById(id).orElseThrow();
        banner.setRedirectUrl(bannerUpdate.getRedirectUrl());
        banner.setAltText(bannerUpdate.getAltText());
        banner.setImgUrl(bannerUpdate.getImgUrl());
        bannerRepository.save(banner);
    }

    @Override
    public void deleteBanner(Long id) {
        bannerRepository.deleteById(id);
    }

}
