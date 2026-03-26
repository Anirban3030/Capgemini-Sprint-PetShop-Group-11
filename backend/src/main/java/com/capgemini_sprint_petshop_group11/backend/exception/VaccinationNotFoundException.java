/**
 * @Author: Anirban3030 anirbanmondal3030@gmail.com
 * @Date: 2026-03-26 11:07:51
 * @LastEditors: Anirban3030 anirbanmondal3030@gmail.com
 * @LastEditTime: 2026-03-26 11:08:25
 * @FilePath: backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/exception/VaccinationNotFoundException.java
 * @Description: 这是默认设置, 可以在设置》工具》File Description中进行配置
 */
package com.capgemini_sprint_petshop_group11.backend.exception;

public class VaccinationNotFoundException extends RuntimeException {
    public VaccinationNotFoundException(String message) {
        super(message);
    }
}