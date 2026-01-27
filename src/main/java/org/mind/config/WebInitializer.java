package org.mind.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

// this is the application start point means - here tomcat start zala ka spring container 
// load kar t 
public class WebInitializer implements WebApplicationInitializer{

	@Override
    public void onStartup(ServletContext servletContext) throws ServletException {

//		create a spring container 
        AnnotationConfigWebApplicationContext context =
                new AnnotationConfigWebApplicationContext();
// this tells to spring webConfig and DbConfi eith aahe 
        context.register(WebConfig.class, DbConfig.class);
//        this is the frontcontroller means all request ya chya kad yetat 
        DispatcherServlet dispatcherServlet =
                new DispatcherServlet(context);

        ServletRegistration.Dynamic registration =
                servletContext.addServlet("dispatcher", dispatcherServlet);

        registration.setLoadOnStartup(1);
//        sagle URL Dispature servlet handle kar to e.g. /reg ,/save etc 
        registration.addMapping("/");
	}
}