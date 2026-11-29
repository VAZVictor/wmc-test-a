package at.htl.lostfound.boundary;

import at.htl.lostfound.service.AlreadyClaimedException;
import at.htl.lostfound.service.ItemNotFoundException;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

// TODO (Aufgabe 4): zwei Methoden mit @ServerExceptionMapper:
//   ItemNotFoundException    -> RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(e.getMessage()))
//   AlreadyClaimedException  -> RestResponse.status(Response.Status.CONFLICT,  new ErrorDto(e.getMessage()))
// Gleichwertig: ExceptionMapper<T> mit @Provider; Response statt RestResponse.
public class ErrorHandlers {

    @ServerExceptionMapper
    RestResponse<ErrorDto> mapItemNotFound(ItemNotFoundException exception) {
        return RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(exception.getMessage()));
    }

    @ServerExceptionMapper
    RestResponse<ErrorDto> mapAlreadyClaimed(AlreadyClaimedException exception) {
        return RestResponse.status(Response.Status.CONFLICT, new ErrorDto(exception.getMessage()));
    }
}