package ra.edu.mapper;

import ra.edu.dto.response.BannerResponse;
import ra.edu.entity.Banner;

public class BannerMapper {
    public static BannerResponse toResponse(Banner banner) {
        if (banner == null) return null;

        return new BannerResponse(
                 banner.getId(),
                banner.getTitle(),
                banner.getDescription(),
                banner.getImageUrl()
        );
    }
}
