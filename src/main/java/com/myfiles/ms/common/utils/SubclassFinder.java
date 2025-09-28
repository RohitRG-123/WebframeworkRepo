package com.myfiles.ms.common.utils;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;
import org.springframework.beans.factory.config.BeanDefinition;

public class SubclassFinder {

    /**
     * Finds all subtypes of a given class within a specific package.
     *
     * @param clazz the superclass or interface
     * @param packageName the base package to scan
     * @return list of classes that are subtypes of clazz
     */
    public static List<Class<?>> findAllSubtypes(Class<?> clazz, String packageName) {
        ClassPathScanningCandidateComponentProvider provider = 
                new ClassPathScanningCandidateComponentProvider(false);
        provider.addIncludeFilter(new AssignableTypeFilter(clazz));

        return provider.findCandidateComponents(packageName)
                .stream()
                .map(BeanDefinition::getBeanClassName)
                .map(SubclassFinder::forName)
                .collect(Collectors.toList());
    }

    /**
     * Helper method to load a class by name, sneaky throws if not found.
     *
     * @param className the fully qualified class name
     * @return the Class object
     */
    private static Class<?> forName(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Class not found: " + className, e);
        }
    }
}