package at.htl.lostfound.boundary;

// TODO (Aufgabe 4): zwei Methoden mit @ServerExceptionMapper:
//   ItemNotFoundException    -> RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(e.getMessage()))
//   AlreadyClaimedException  -> RestResponse.status(Response.Status.CONFLICT,  new ErrorDto(e.getMessage()))
// Gleichwertig: ExceptionMapper<T> mit @Provider; Response statt RestResponse.
public class ErrorHandlers {
}