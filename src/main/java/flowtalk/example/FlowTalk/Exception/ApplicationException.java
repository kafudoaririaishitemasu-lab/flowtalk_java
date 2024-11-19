package flowtalk.example.FlowTalk.Exception;

import org.springframework.context.ApplicationContextException;

public class ApplicationException extends ApplicationContextException {
    public ApplicationException(String message) {
        super(message);
    }
}
