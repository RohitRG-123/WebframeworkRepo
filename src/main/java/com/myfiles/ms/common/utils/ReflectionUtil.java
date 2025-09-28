package com.myfiles.ms.common.utils;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class ReflectionUtil {

    /**
     * Gets the class name of a given property of a class.
     *
     * @param className fully qualified class name
     * @param property the name of the property (field)
     * @return the class name of the property type
     * @throws ClassNotFoundException if the class is not found
     */
    public static String getAttributeClassName(String className, String property) throws ClassNotFoundException {
        Class<?> clazz = Class.forName(className);
        Field[] fields = clazz.getDeclaredFields(); 

        for (Field field : fields) {
            if (field.getName().equals(property)) {
                Type genericType = field.getGenericType();

                if (genericType instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) genericType;
                    Type actualType = parameterizedType.getActualTypeArguments()[0];
                    return actualType.getTypeName();
                } else {
                    return field.getType().getTypeName();
                }
            }
        }

        return null; // Property not found
    }
}
