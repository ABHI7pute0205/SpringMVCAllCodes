package org.mind.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

//he class spring configuration aahe 
@Configuration 

/*
Spring MVC features enable:
@Controller
@RequestMapping
ViewResolver
*/
@EnableWebMvc

//org.mind package madhle Controller, Service, Repo शोध
@ComponentScan(basePackages = "org.mind")
public class WebConfig {

	@Bean
	public InternalResourceViewResolver viewResolver()
	{
		InternalResourceViewResolver vr=new InternalResourceViewResolver();
/*
➡️ return "register"
➡️ actual file =
/WEB-INF/views/register.jsp
*/
		vr.setPrefix("/WEB-INF/views/");
		vr.setSuffix(".jsp");  
		return vr;
	}
}