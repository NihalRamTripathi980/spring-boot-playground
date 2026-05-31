package com.nihal.practice_35.__21.config;

import com.nihal.practice_35.__21.filter.MyFilter1;
import com.nihal.practice_35.__21.filter.MyFilter2;
import com.nihal.practice_35.__21.interceptor.MyCustomInterceptor1;
import com.nihal.practice_35.__21.interceptor.MyCustomInterceptor2;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.sql.DataSource;
import java.lang.reflect.Method;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class AppConfig implements AsyncConfigurer , WebMvcConfigurer {


    @Autowired
    MyCustomInterceptor1 myCustomInterceptor;

    @Autowired
    MyCustomInterceptor2 myCustomInterceptor2;


    @Bean
    public FilterRegistrationBean<MyFilter1> myFirstFilter(){
        FilterRegistrationBean<MyFilter1> filter1FilterRegistrationBean= new FilterRegistrationBean<>();
        filter1FilterRegistrationBean.setFilter(new MyFilter1());
        filter1FilterRegistrationBean.addUrlPatterns("/*");
        filter1FilterRegistrationBean.setOrder(1);
        return filter1FilterRegistrationBean;
    }


    @Bean
    public FilterRegistrationBean<MyFilter2> mySecondFilter(){
        FilterRegistrationBean<MyFilter2> filter1FilterRegistrationBean= new FilterRegistrationBean<>();
        filter1FilterRegistrationBean.setFilter(new MyFilter2());
        filter1FilterRegistrationBean.addUrlPatterns("/*");
        filter1FilterRegistrationBean.setOrder(2);
        return filter1FilterRegistrationBean;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(myCustomInterceptor)
                .addPathPatterns("/api/*")
                .excludePathPatterns("/api/updateUser","api/deleteUser");

        registry.addInterceptor(myCustomInterceptor2)
                .addPathPatterns("/api/*")
                .excludePathPatterns("/api/updateUser");
    }

   /* @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource){
        return new JdbcTemplate(dataSource);
    }*/

    @Autowired
    private AsyncUncaughtExceptionHandler asyncUncaughtExceptionHandler;

    @Override public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler(){
        return this.asyncUncaughtExceptionHandler;
    }

    private ThreadPoolExecutor threadPoolExecutor;

    @Override
    public Executor getAsyncExecutor() {
        if (threadPoolExecutor == null) {
            int minPoolSize = 2;
            int maxPoolSize = 4;
            int queueSize = 3;
            threadPoolExecutor = new ThreadPoolExecutor(minPoolSize, maxPoolSize, 1, TimeUnit.HOURS, new ArrayBlockingQueue<>(queueSize), new CustomThreadFactory());
        }
        return threadPoolExecutor;
    }

    // Way 1

   /* @Bean(name = "myThreadPoolExecutor")
    public Executor taskPoolExecutor(){
        int minPoolSize =2;
        int maxPoolSize =4;
        int queueSize =3;

        ThreadPoolTaskExecutor poolTaskExecutor = new ThreadPoolTaskExecutor();
        poolTaskExecutor.setCorePoolSize(minPoolSize);
        poolTaskExecutor.setMaxPoolSize(maxPoolSize);
        poolTaskExecutor.setQueueCapacity(queueSize);
        poolTaskExecutor.setThreadNamePrefix("MyThread-");
        poolTaskExecutor.initialize();
        return  poolTaskExecutor;
    }*/

    // Way 2 Using Java ThreadPoolExecutor and not recommended

  /*  @Bean(name = "myThreadPoolExecutor")
    public Executor taskPoolExecutor(){
        int minPoolSize =2;
        int maxPoolSize =4;
        int queueSize =3;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(minPoolSize,maxPoolSize,1,TimeUnit.HOURS,new ArrayBlockingQueue<>(queueSize),new CustomThreadFactory());
        return  threadPoolExecutor;
    }*/


    class CustomThreadFactory implements ThreadFactory {

        private final AtomicInteger threadNo = new AtomicInteger(1);

        @Override
        public Thread newThread(Runnable r) {
            Thread thread = new Thread(r);
            thread.setName("MyThread - " + threadNo.getAndIncrement());
            return thread;
        }
    }


}

@Component
class DefaultAsyncUncaughtExceptionHandler implements AsyncUncaughtExceptionHandler{

    @Override
    public void handleUncaughtException(Throwable ex, Method method, Object... params) {
        System.out.println("in default Uncaught exception method");
    }
}