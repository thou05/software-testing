package org.thou.bookstore.config;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
//ws: web services
//rs: restful

@ApplicationPath("/api")
public class BookApplication extends ResourceConfig {
    public BookApplication() {
        packages("org.thou.bookstore.resource");
    }
}
