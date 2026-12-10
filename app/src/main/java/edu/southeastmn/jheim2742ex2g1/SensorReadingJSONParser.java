package edu.southeastmn.jheim2742ex2g1;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class SensorReadingJSONParser {

    public static ArrayList<SensorReading> getSensorReadings(String json) {
        ArrayList<SensorReading> sensorReadings = new ArrayList<SensorReading>();
        try {
            JSONArray jsonReadings;
            if (json.trim().startsWith("[")) {
                jsonReadings = new JSONArray(json);
            }
            else {
                JSONObject obj = new JSONObject(json);
                jsonReadings = obj.getJSONArray("readings");
            }
            if (jsonReadings != null) {
                for (int i = 0; i < jsonReadings.length(); i++) {
                    try {
                        JSONObject jsonSensorReading = (JSONObject) jsonReadings.get(i);
                        SensorReading sensorReading = null;
                        int sensorReadingId;
                        LocalDateTime localDateTime;
                        if (jsonSensorReading.has("receivedAt")) {
                            sensorReadingId = jsonSensorReading.getInt("id");
                            String strDateTime = jsonSensorReading.getString("receivedAt");
                            localDateTime = OffsetDateTime.parse(strDateTime)
                                    .atZoneSameInstant(ZoneId.systemDefault())
                                    .toLocalDateTime();
                        }
                        else {
                            sensorReadingId = jsonSensorReading.getInt("sensorReadingId");
                            String strDateTime = jsonSensorReading.getString("dateTime");
                            localDateTime = LocalDateTime.parse(strDateTime);
                        }
                        int sensorId = jsonSensorReading.getInt("sensorId");
                        float value = (float) jsonSensorReading.getDouble("value");
                        sensorReading = new SensorReading(sensorReadingId, sensorId, localDateTime, value);
                        sensorReadings.add(sensorReading);
                    }
                    catch (JSONException e) {
                        System.out.println(e);
                    }
                    catch (DateTimeParseException e) {
                        System.out.println(e);
                    }
                    catch (Exception e) {
                        System.out.println(e);
                    }
                }
            }
        }
        catch (JSONException e) {
            System.out.println(e);
        }

        return sensorReadings;
    }
}
