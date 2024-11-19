package flowtalk.example.FlowTalk.Controllers;
import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Exception.ApplicationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionController {

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ApiResponse<Object> generalExceptionHandler(Exception e){
        ApiResponse response = new ApiResponse(HttpStatus.INTERNAL_SERVER_ERROR);
        response.setMessage("INTERNAL_SERVER_ERROR");
        return response;
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(ApplicationException.class)
    public ApiResponse<Object> applicationExceptionHandler(ApplicationException e){
        ApiResponse response = new ApiResponse(HttpStatus.OK);
        response.setMessage(e.getMessage());
        return response;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> badRequestExceptionHandler(Exception e){
        ApiResponse response = new ApiResponse(HttpStatus.BAD_REQUEST);
        response.setMessage(e.getMessage());
        return response;
    }

}
