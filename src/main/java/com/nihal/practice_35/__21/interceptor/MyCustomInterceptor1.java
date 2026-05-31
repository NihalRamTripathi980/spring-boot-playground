package com.nihal.practice_35.__21.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@Aspect
public class MyCustomInterceptor1 implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("inside the pre handle Method: MyCustomInterceptor1 ");
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        System.out.println("inside post handle method: MyCustomInterceptor1");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        System.out.println("inside after completion method: MyCustomInterceptor1");
    }

    // Moved to aspect directory
   /* @Around("@annotation(com.nihal.practice_35.__21.annotation.MyCustomAnnotation)")
    public void invoke(ProceedingJoinPoint joinPoint) throws  Throwable {
        System.out.println("do something before actual method");
        Method method = ((MethodSignature)joinPoint.getSignature()).getMethod();
        if(method.isAnnotationPresent(MyCustomAnnotation.class)){
            MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
            System.out.println("name from annotation: "+annotation.name());
        }

        joinPoint.proceed();
        System.out.println("do something after actual method");

    }*/
}
