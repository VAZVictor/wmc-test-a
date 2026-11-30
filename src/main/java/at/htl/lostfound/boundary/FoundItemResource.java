package at.htl.lostfound.boundary;

import at.htl.lostfound.model.ClaimRequest;
import at.htl.lostfound.model.FoundItem;
import at.htl.lostfound.service.FoundItemService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

// TODO (Aufgabe 4): @Path("/items"), @Produces + @Consumes(MediaType.APPLICATION_JSON),
// privates Feld FoundItemService + Konstruktor-Injection
@Path("/items")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class FoundItemResource {


    private final FoundItemService service;

    @Inject
    public FoundItemResource(FoundItemService service) {
        this.service = service;
    }

    // TODO: @GET, Parameter mit @QueryParam("category")
    @GET
    public List<FoundItem> list(@QueryParam("category") String category) {
        return service.list(category);
    }

    // TODO: @GET @Path("/{id}"), Parameter mit @PathParam("id")
    @GET
    @Path("/{id}")
    public FoundItem get(@PathParam("id") long id) {
        return service.get(id);
    }

    // TODO: @POST, @Valid am Body!
    // Antwort: 201 + Location-Header "/items/{id}" + gespeichertes Item als Body
    // -> Response.created(URI.create(...)).entity(...).build()
    @POST
    public Response create(@Valid FoundItem item) {
        FoundItem created = service.create(item);

        return Response.created(URI.create(String.format("/items/%s", created.id())))
                .entity(created)
                .build();
    }

    // TODO: @POST @Path("/{id}/claim"), @PathParam("id"), @Valid am Body!
    @POST
    @Path("/{id}/claim")
    public FoundItem claim(@PathParam("id") long id, @Valid ClaimRequest request) {
        return service.claim(id, request.owner());
    }
}