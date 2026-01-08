package com.itbeast.service;

import com.itbeast.web.admin.model.dto.ProfileDTO;
import com.itbeast.web.admin.model.dto.PwdDTO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import org.springframework.web.multipart.MultipartFile;

public interface PersonalCenterService {
    ProfileVO getProfile();

    void updateProfile(ProfileDTO dto);

    String uploadAvatar(MultipartFile file);

    void updatePwd(PwdDTO dto);
}
