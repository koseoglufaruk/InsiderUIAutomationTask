package com.insider.annotations;

import com.insider.enums.AuthorType;
import com.insider.enums.CategoryType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface FrameworkAnnotation {

    // public String[] category();
    public CategoryType[] category();


    public AuthorType[] author();
}
