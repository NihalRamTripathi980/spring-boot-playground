package com.nihal.practice_35.__21.filter;


import jakarta.servlet.*;

import java.io.IOException;

public class MyFilter1 implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("Inside the MyFilter 1");
        chain.doFilter(request,response);
        System.out.println("Completed the MyFilter 1");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
