package com.app.utils;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

public class CloudinaryConfiguration {
	public static Cloudinary getCloudinaryInstance() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dpmnk2rvg",
                "api_key", "284984219951392",
                "api_secret", "04C-B02lJby3RvUzkdvi-5xdq1s"));
    }
}