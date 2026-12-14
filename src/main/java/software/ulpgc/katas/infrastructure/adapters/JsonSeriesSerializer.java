package software.ulpgc.katas.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.katas.application.ports.SeriesSerializer;

public class JsonSeriesSerializer implements SeriesSerializer {
    private final Gson gson = new Gson();

    @Override
    public String serialize(long[] series) {
        return gson.toJson(series);
    }
}