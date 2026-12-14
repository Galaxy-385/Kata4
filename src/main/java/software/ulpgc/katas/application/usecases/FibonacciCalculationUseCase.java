package software.ulpgc.katas.application.usecases;

import software.ulpgc.katas.application.UseCase;
import software.ulpgc.katas.application.domain.FibonacciSeries;
import software.ulpgc.katas.application.ports.SeriesSerializer;

public class FibonacciCalculationUseCase implements UseCase {
    private final SeriesSerializer serializer;

    public FibonacciCalculationUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public String execute(String value) {
        int n = Integer.parseInt(value);
        return serializer.serialize(FibonacciSeries.calculate(n));
    }
}