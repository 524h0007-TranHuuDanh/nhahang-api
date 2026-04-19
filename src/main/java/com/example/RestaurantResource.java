package com.example;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/restaurants")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RestaurantResource {

    @GET
    @Path("/{restaurantId}/menu")
    public List<MenuItem> getMenu(@PathParam("restaurantId") String restaurantId) {
        return MenuItem.list("restaurantId", restaurantId);
    }

    @POST
    @Path("/{restaurantId}/menu")
    @Transactional
    public Response addMenuItem(@PathParam("restaurantId") String restaurantId, MenuItem item) {
        item.restaurantId = restaurantId;
        item.persist();
        return Response.status(Response.Status.CREATED).entity(item).build();
    }
}