package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.properties.ItBeastProperties;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.converter.UserConverter;
import com.itbeast.entity.User;
import com.itbeast.service.CommonService;
import com.itbeast.service.PersonalCenterService;
import com.itbeast.service.UserService;
import com.itbeast.utils.EncryptUtil;
import com.itbeast.utils.RSAUtils;
import com.itbeast.web.admin.model.dto.ProfileDTO;
import com.itbeast.web.admin.model.dto.PwdDTO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/2/4
 */
@Service
@Slf4j
public class PersonalCenterServiceImpl implements PersonalCenterService {
    @Resource
    private UserService userService;
    @Resource
    private CurrentAdminUser currentAdminUser;
    @Resource
    private CommonService commonService;
    @Resource
    private ItBeastProperties itBeastProperties;
    @Override
    public ProfileVO getProfile() {
        return userService.getProfile(currentAdminUser.getUserId());
    }

    @Override
    public void updateProfile(ProfileDTO dto) {
        //检查用户名是否重复
        if(userService.getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(User::getId,currentAdminUser.getUserId()).eq(User::getUsername,dto.getUsername()).eq(User::getIsDeleted, DeletedEnum.NO.getValue()))!=null){
            throw new BizException(ResponseCode.USER_NAME_EXIST);
        }
        //校验邮箱是否绑定了其他用户
        if(StringUtils.hasLength(dto.getEmail())&&userService.getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(User::getId,currentAdminUser.getUserId()).eq(User::getEmail,dto.getEmail()).eq(User::getIsDeleted,DeletedEnum.NO.getValue()))!=null){
            throw new BizException(ResponseCode.USER_EMAIL_EXIST);
        }
        //校验手机号是否绑定了其他用户
        if(StringUtils.hasLength(dto.getPhone())&&userService.getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(User::getId,currentAdminUser.getUserId()).eq(User::getPhone,dto.getPhone()).eq(User::getIsDeleted,DeletedEnum.NO.getValue()))!=null){
            throw new BizException(ResponseCode.USER_PHONE_EXIST);
        }

        User user= UserConverter.instance.profileDtoToUser(dto);
        user.setId(currentAdminUser.getUserId());
        if(!userService.updateById(user)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public String uploadAvatar(MultipartFile file) {
        String avatarOssPath=commonService.uploadImage(file);
        User user=new User();
        user.setId(currentAdminUser.getUserId());
        user.setAvatar(avatarOssPath);
        if(!userService.updateById(user)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        return avatarOssPath;
    }

    @Override
    public void updatePwd(PwdDTO dto) {
        User user=userService.getById(currentAdminUser.getUserId());

        try {
            if(!EncryptUtil.matches(user.getPassword() , RSAUtils.decrypt(itBeastProperties.getPrivateKey(),dto.getOldPwd()),user.getSalt())){
                throw new BizException(ResponseCode.OLD_PASSWORD_ERROR);
            }
            user.setSalt(EncryptUtil.getSalt());
            user.setPassword(EncryptUtil.encode( RSAUtils.decrypt(itBeastProperties.getPrivateKey(),dto.getNewPwd()),user.getSalt()));
            if(!userService.updateById(user)){
                throw new BizException(ResponseCode.OPERATION_ERROR);
            }
        } catch (Exception e) {
            log.error("updatePwd error:{0}",e);
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }
}
