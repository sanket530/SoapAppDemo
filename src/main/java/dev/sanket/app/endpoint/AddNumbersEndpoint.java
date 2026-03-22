package dev.sanket.app.endpoint;

import dev.sanket.app.gen.AddNumbersRequest;
import dev.sanket.app.gen.AddNumbersResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class AddNumbersEndpoint {
    private static final String NAMESPACE_URI = "http://www.app.sanket.dev/gen";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addNumbersRequest")
    @ResponsePayload
    public AddNumbersResponse addNumbers(@RequestPayload AddNumbersRequest request) {
        int result = request.getNumbers()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
        AddNumbersResponse response = new AddNumbersResponse();
        response.setResult(result);
        return response;
    }

}
