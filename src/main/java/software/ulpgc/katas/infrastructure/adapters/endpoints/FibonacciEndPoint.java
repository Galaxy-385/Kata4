package software.ulpgc.katas.infrastructure.adapters.endpoints;

import io.javalin.http.Context;
import software.ulpgc.katas.application.UseCase;
import software.ulpgc.katas.infrastructure.adapters.EndPoint;

public class FibonacciEndPoint implements EndPoint {
    private static final int MAX_N = 92;

    private final UseCase useCase;
    private final Context context;

    public FibonacciEndPoint(UseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(UseCase useCase, Context context) {
        return new FibonacciEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        String value = context.queryParam("n");

        if (value == null || value.isBlank()) {
            context.status(400).result("Missing required parameter: n");
            return;
        }

        int n;

        try {
            n = Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            context.status(400).result("Parameter n must be an integer");
            return;
        }

        if (n < 0 || n > MAX_N) {
            context.status(400).result("Parameter n must be between 0 and 92");
            return;
        }

        context.contentType("application/json");
        context.status(200).result(useCase.execute(value));
    }
}