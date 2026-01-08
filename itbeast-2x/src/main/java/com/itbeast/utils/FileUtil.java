package com.itbeast.utils;

import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/1/18
 */
@Slf4j
public class FileUtil {
    /**
     * @description 创建文件夹
     * @author 李欣锐
     * @date 2023/6/5 20:19
     */
    public static void createFilePath(Path path) {
        if (!Files.isWritable(path)) {
            try {
                Files.createDirectories(path);
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new BizException(ResponseCode.OPERATION_FILE_ERROR);
            }
        }
    }




}
