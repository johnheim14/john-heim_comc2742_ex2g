package edu.southeastmn.jheim2742ex2g1;

import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;

import java.util.List;

import cz.msebera.android.httpclient.Header;

public class MainActivity extends AppCompatActivity {
    private List<SensorReading> sensorReadings;
    private RecyclerView recyclerView;
    private Context context;
    private AsyncHttpClient httpClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        this.context = this;
        loadSensorReadings();
    }

    private void loadSensorReadings() {
        String url = "https://mscs-property-monitor-b2h5f9arczegc9fj.westus3-01.azurewebsites.net"
                + "/propertymonitor/api/sensors/16/readings";
        this.httpClient = new AsyncHttpClient();
        this.httpClient.get(MainActivity.this, url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String json = new String(responseBody);
                sensorReadings = SensorReadingJSONParser.getSensorReadings(json);
                showSensorReadings();
            }

            // The test readings are displayed when the web server cannot be reached.
            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(MainActivity.this,
                        "Could not reach the server. Showing test readings.",
                        Toast.LENGTH_LONG).show();
                loadTestSensorReadings();
                showSensorReadings();
            }
        });
    }

    private void showSensorReadings() {
        SensorReadingAdapter adapter = new SensorReadingAdapter(
                MainActivity.this, R.layout.sensor_reading_recycler_item, sensorReadings);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(MainActivity.this);
        recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    // The first nine readings from readings.json.
    private void loadTestSensorReadings() {
        String json = "{\n" +
                "  \"readings\": [\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60161,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:01:43.54235\",\n" +
                "      \"value\": 29,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60162,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:03:04.7657807\",\n" +
                "      \"value\": 30,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60163,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:05:06.5187565\",\n" +
                "      \"value\": 31,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60164,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:05:47.3773175\",\n" +
                "      \"value\": 32,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60165,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:06:48.2299219\",\n" +
                "      \"value\": 33,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60166,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:07:28.8307888\",\n" +
                "      \"value\": 34,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60167,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:08:09.4228174\",\n" +
                "      \"value\": 32,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60168,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:08:29.7470375\",\n" +
                "      \"value\": 31,\n" +
                "      \"sensor\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"sensorReadingId\": 60169,\n" +
                "      \"sensorId\": 2,\n" +
                "      \"dateTime\": \"2018-11-26T10:08:50.0713275\",\n" +
                "      \"value\": 30,\n" +
                "      \"sensor\": null\n" +
                "    }]}";
        this.sensorReadings = SensorReadingJSONParser.getSensorReadings(json);
    }
}
