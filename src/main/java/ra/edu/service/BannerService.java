package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.request.BannerRequest;
import ra.edu.dto.response.BannerResponse;

public interface BannerService {
    Page<BannerResponse> getBanners(Pageable pageable);
    BannerResponse create(BannerRequest request);
    BannerResponse delete(Integer id);
}
