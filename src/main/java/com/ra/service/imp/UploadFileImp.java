package com.ra.service.imp;

import com.cloudinary.utils.ObjectUtils;
import com.ra.config.CloudinaryConfig;
import com.ra.service.UploadFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class UploadFileImp implements UploadFile {
    @Autowired
    private CloudinaryConfig cloudinaryConfig;


    @Override
    public String uploadFile(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename != null && !originalFilename.isEmpty() && file.getOriginalFilename().contains(".")) {
            originalFilename = originalFilename.substring(0,originalFilename.lastIndexOf("."));
        }

        Map cloudinaryParams = ObjectUtils.asMap("public_id",originalFilename);
        Map cloudinaryResult = null;
        try{
            cloudinaryResult = cloudinaryConfig.cloudinary().uploader().upload(file.getBytes(),cloudinaryParams);
        }catch(Exception ex){
           ex.printStackTrace();
        }

        return cloudinaryResult.get("url").toString();
    }
}
