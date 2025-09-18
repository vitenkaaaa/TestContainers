package ru.netology;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import ru.netology.Config.AppConfig;

import java.io.File;

@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) throws LifecycleException {
		SpringApplication.run(SpringBootDemoApplication.class, args);
	org.apache.catalina.startup.Tomcat tomcat = new org.apache.catalina.startup.Tomcat();
        tomcat.setPort(9999);

	org.apache.catalina.Context ctx = tomcat.addWebapp("", new File("src/main/webapp").getAbsolutePath());

	AnnotationConfigWebApplicationContext appContext = new AnnotationConfigWebApplicationContext();
        appContext.register(AppConfig .class);
        appContext.refresh();

	DispatcherServlet dispatcherServlet = new DispatcherServlet(appContext);

        Tomcat.addServlet(ctx, "dispatcher", dispatcherServlet);
        ctx.addServletMappingDecoded("/*", "dispatcher");

        tomcat.start();
        tomcat.getServer().await();
}
}
