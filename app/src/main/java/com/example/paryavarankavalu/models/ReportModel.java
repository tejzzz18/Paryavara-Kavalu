package com.example.paryavarankavalu.models;

public class ReportModel {


    private String reportId;
    private String userName;
    private String wasteType;
    private String location;
    private String description;
    private String status;
    private long timestamp;
    private int ecoPoints;

    public ReportModel() {
    }

    public ReportModel(String reportId, String userName, String wasteType,
                       String location, String description,
                       String status, long timestamp, int ecoPoints) {

        this.reportId = reportId;
        this.userName = userName;
        this.wasteType = wasteType;
        this.location = location;
        this.description = description;
        this.status = status;
        this.timestamp = timestamp;
        this.ecoPoints = ecoPoints;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getWasteType() {
        return wasteType;
    }

    public void setWasteType(String wasteType) {
        this.wasteType = wasteType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getEcoPoints() {
        return ecoPoints;
    }

    public void setEcoPoints(int ecoPoints) {
        this.ecoPoints = ecoPoints;
    }


}
