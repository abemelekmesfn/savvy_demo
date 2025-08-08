package com.savvy.api;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */


import com.savvy.entities.Users;
import com.savvy.services.UserService;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class UserResource {
    @EJB
    private UserService userService;

    @POST
    @Path("/register")
    public Response register(Users user) {
        Users existing = userService.findByEmail(user.getEmail());
        if (existing != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("{\"error\": \"User already exists\"}").build();
        }

        userService.save(user);
        return Response.status(Response.Status.CREATED)
                .entity("{\"message\": \"User registered successfully\"}").build();
    }

    @POST
    @Path("/login")
    public Response login(Users user) {
        Users existing = userService.findByEmail(user.getEmail());
        if (existing != null && existing.getPassword().equals(user.getPassword())) {
            return Response.ok("{\"message\": \"Login successful\"}").build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\": \"Invalid credentials\"}").build();
        }
    }
//    @OPTIONS
//    @Path("{path : .*}")
//    public Response handlePreflight() {
//        return Response.ok().build();
//    }
}