/**
 * @Author: Anirban3030 anirbanmondal3030@gmail.com
 * @Date: 2026-03-26 11:00:18
 * @LastEditors: Anirban3030 anirbanmondal3030@gmail.com
 * @LastEditTime: 2026-03-26 11:01:01
 * @FilePath: backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/exception/PetFoodNotFoundException.java
 * @Description: 这是默认设置, 可以在设置》工具》File Description中进行配置
 */
package com.capgemini_sprint_petshop_group11.backend.exception;

public class PetFoodNotFoundException extends RuntimeException {

    public  PetFoodNotFoundException(String message) {
        super(message);
    }
    
}