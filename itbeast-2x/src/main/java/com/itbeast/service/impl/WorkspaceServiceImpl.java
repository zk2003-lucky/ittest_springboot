package com.itbeast.service.impl;


import com.itbeast.service.WorkspaceService;
import com.itbeast.web.admin.model.vo.BizDataVO;
import org.springframework.stereotype.Service;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/21
 */
@Service
public class WorkspaceServiceImpl implements WorkspaceService {

    @Override
    public BizDataVO getBizData() {
        //        result.setOrderCount(insuranceOrderDao.selectCount(new LambdaQueryWrapper<InsuranceOrder>().select(InsuranceOrder::getId).eq(InsuranceOrder::getIsDeleted, DeletedEnum.NO.getValue())));
//        result.setExpressCount(expressDao.selectCount(new LambdaQueryWrapper<Express>().select(Express::getId).eq(Express::getIsDeleted,DeletedEnum.NO.getValue())));
//        result.setInsuranceCount(insuranceDao.selectCount(new LambdaQueryWrapper<Insurance>().select(Insurance::getId).eq(Insurance::getIsDeleted,DeletedEnum.NO.getValue())));
        return new BizDataVO();
    }


}
