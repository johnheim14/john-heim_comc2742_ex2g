package edu.southeastmn.jheim2742ex2g1;

import java.util.ArrayList;
import java.util.Objects;

public class Sensor {
    private int sensorId;
    private int roomId;
    private int sensorTypeId;
    private String description;
//    private Room room;
//    private SensorType sensorType;
    private ArrayList<SensorReading> sensorReadings;

    public Sensor(int sensorId, int roomId, int sensorTypeId, String description) {
        this.sensorId = sensorId;
        this.roomId = roomId;
        this.sensorTypeId = sensorTypeId;
        this.description = description;
    }

    public int getSensorId() {
        return sensorId;
    }

    public void setSensorId(int sensorId) {
        this.sensorId = sensorId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public int getSensorTypeId() {
        return sensorTypeId;
    }

    public void setSensorTypeId(int sensorTypeId) {
        this.sensorTypeId = sensorTypeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sensor)) return false;
        Sensor sensor = (Sensor) o;
        return sensorId == sensor.sensorId &&
                roomId == sensor.roomId &&
                sensorTypeId == sensor.sensorTypeId &&
                Objects.equals(description, sensor.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sensorId, roomId, sensorTypeId, description);
    }

    @Override
    public String toString() {
        return Integer.toString(sensorId) +
                ", roomId=" + roomId +
                ", sensorTypeId=" + sensorTypeId +
                ", " + description;
    }

    public ArrayList<SensorReading> getSensorReadings() {
        return sensorReadings;
    }

    public void setSensorReadings(ArrayList<SensorReading> sensorReadings) {
        this.sensorReadings = sensorReadings;
    }

    public SensorReading getSensorReading(int index) {
        return this.sensorReadings.get(index);
    }
    public int findMinReadingIndex() {
        return this.findMinReadingIndex(0, this.sensorReadings.size() - 1);
    }

    public int findMinReadingIndex(int startIndex, int endIndex) {
        this.checkIndexes(startIndex, endIndex);
        int minIndex = startIndex;
        SensorReading rMin = this.sensorReadings.get(startIndex);

        for (int i = startIndex + 1; i <= endIndex; i++) {
            if (this.sensorReadings.get(i).getValue() < rMin.getValue()) {
                rMin = this.sensorReadings.get(i);
                minIndex = i;
            }
        }
        return minIndex;
    }

    public int findMaxReadingIndex() {
        return this.findMaxReadingIndex(0, this.sensorReadings.size() - 1);
    }

    public int findMaxReadingIndex(int startIndex, int endIndex) {
        this.checkIndexes(startIndex, endIndex);
        int maxIndex = startIndex;
        SensorReading rMax = this.sensorReadings.get(startIndex);

        for (int i = startIndex + 1; i <= endIndex; i++) {
            if (this.sensorReadings.get(i).getValue() > rMax.getValue()) {
                rMax = this.sensorReadings.get(i);
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private void checkIndexes(int startIndex, int endIndex) {
        int lastIndex = this.sensorReadings.size() - 1;
        if (startIndex < 0 || endIndex > lastIndex || startIndex >= endIndex) {
            throw new IndexOutOfBoundsException("Index out of bounds: 0 - " + lastIndex);
        }
    }

    public int findNextCycleMaxIndex(int startIndex) {
        SensorReading rMax = this.sensorReadings.get(startIndex);
        int i = startIndex + 1;

        for ( ; i < this.sensorReadings.size(); i++) {
            if (rMax.getValue() < this.sensorReadings.get(i).getValue())
                rMax = this.sensorReadings.get(i);
            else
                break;
        }
        return i - 1;
    }

    public int findNextCycleMinIndex(int startIndex) {
        SensorReading rMin = this.sensorReadings.get(startIndex);
        int i = startIndex + 1;

        for ( ; i < this.sensorReadings.size(); i++) {
            if (rMin.getValue() > this.sensorReadings.get(i).getValue())
                rMin = this.sensorReadings.get(i);
            else
                break;
        }
        return i - 1;
    }
}
