package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.request.BannerRequest;
import ra.edu.dto.response.BannerResponse;
import ra.edu.entity.Banner;
import ra.edu.exception.ConflictException;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.BannerMapper;
import ra.edu.repository.BannerRepository;
import ra.edu.service.BannerService;

@Service
public class BannerServiceImp implements BannerService {
    @Autowired
    BannerRepository bannerRepository;

    @Override
    public Page<BannerResponse> getBanners(Pageable pageable) {
        Page<Banner> banners = bannerRepository.findByIsDeletedFalse(pageable);

        return banners.map(BannerMapper::toResponse);
    }

    @Override
    public BannerResponse create(BannerRequest request) {
        if (bannerRepository.existsByTitleIgnoreCaseAndIsDeletedFalse(request.getTitle())) {
            throw new ConflictException("Tiêu đề đã tồn tại");
        }

        Banner banner = Banner.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .isDeleted(false)
                .build();
        bannerRepository.save(banner);

        return BannerMapper.toResponse(banner);
    }

    @Override
    public BannerResponse delete(Integer id) {
        Banner banner = bannerRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại banner"));
        banner.setDeleted(true);
        bannerRepository.save(banner);
        return BannerMapper.toResponse(banner);
    }
}
