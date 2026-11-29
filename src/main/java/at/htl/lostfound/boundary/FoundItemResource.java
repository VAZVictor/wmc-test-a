package at.htl.lostfound.boundary;

import at.htl.lostfound.model.ClaimRequest;
import at.htl.lostfound.model.FoundItem;
import at.htl.lostfound.service.FoundItemService;
import jakarta.ws.rs.core.Response;

import java.util.List;

// TODO (Aufgabe 4): @Path("/items"), @Produces + @Consumes(MediaType.APPLICATION_JSON),
// privates Feld FoundItemService + Konstruktor-Injection
public class FoundItemResource {

    // TODO: @GET, Parameter mit @QueryParam("category")
    public List<FoundItem> list(String category) {
        throw new UnsupportedOperationException("TODO: service.list(...)");
    }

    // TODO: @GET @Path("/{id}"), Parameter mit @PathParam("id")
    public FoundItem get(long id) {
        throw new UnsupportedOperationException("TODO: service.get(...)");
    }

    // TODO: @POST, @Valid am Body!
    // Antwort: 201 + Location-Header "/items/{id}" + gespeichertes Item als Body
    // -> Response.created(URI.create(...)).entity(...).build()
    public Response create(FoundItem item) {
        throw new UnsupportedOperationException("TODO: service.create(...)");
    }

    // TODO: @POST @Path("/{id}/claim"), @PathParam("id"), @Valid am Body!
    public FoundItem claim(long id, ClaimRequest request) {
        throw new UnsupportedOperationException("TODO: service.claim(...)");
    }
}