package com.itbeast.service;

import com.itbeast.web.admin.model.dto.AccountRegisterDTO;
import com.itbeast.web.admin.model.vo.LoginVO;

public interface RegisterService {
    LoginVO accountRegister(AccountRegisterDTO dto);
}
