
package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import software.ulpgc.katas.infrastructure.adapters.JsonSeriesSerializer;
import software.ulpgc.katas.infrastructure.adapters.endpoints.FibonacciEndPoint;
import software.ulpgc.katas.infrastructure.adapters.endpoints.HolaEndPoint;
import software.ulpgc.katas.application.usecases.FibonacciCalculationUseCase;

public class Main {

    public static void main(String[] args) {
        Javalin.create(Main::configure).start(8081);
    }

    private static void configure(JavalinConfig config) {
        config.routes.get("/hola/{name}", context ->
                HolaEndPoint.use(context).execute());

        config.routes.get("/fibonacci", context ->
                FibonacciEndPoint.use(
                        new FibonacciCalculationUseCase(new JsonSeriesSerializer()),
                        context
                ).execute());
    }
}
