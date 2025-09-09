package com.ra.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    private static final String cloud_name = "dwys0ymjm";
    private static final String api_key = "988485521367254";
    private static final String api_secret = "CFHcQydHQsoAz-o2gPJNXnHqpRY";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name",cloud_name
                ,"api_key",api_key,"api_secret",api_secret));
    }
}
