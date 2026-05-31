package com.nihal.practice_35.__21.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MyCustomAnnotation {

    String name() default "";

    /*int intKey() default 0;

    String key() default  "defaultKeyName";

    Class<?> classTypeKey() default String.class;

    MyCustomEnum enumKey() default  MyCustomEnum.ENUM_VAL1;

    String[] stringArrayKey() default {"default1","Default2"};

    int[] intArrayKey() default {1,2,3};*/
}
