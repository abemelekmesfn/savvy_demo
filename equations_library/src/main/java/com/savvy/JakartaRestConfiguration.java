package com.savvy;

import com.savvy.api.UserResource;
import com.savvy.filters.CORSFilter;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("api")
public class JakartaRestConfiguration extends Application {
     @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(UserResource.class);
        resources.add(CORSFilter.class);
        return resources;
    }
}
