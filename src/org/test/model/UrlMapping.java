package org.test.model;

import java.util.Date;

public class UrlMapping {

    private int mappingId;
    private String urlCode;
    private String longUrl;
    private Date createdDate;
    private int userId;

    public UrlMapping( String urlCode, String longUrl, Date createdDate, int userId) {
        this.urlCode = urlCode;
        this.longUrl = longUrl;
        this.createdDate = createdDate;
        this.userId = userId;
    }

    public int getMappingId() {
        return mappingId;
    }

    public void setMappingId(int mappingId) {
        this.mappingId = mappingId;
    }

    public String getUrlCode() {
        return urlCode;
    }

    public void setUrlCode(String urlCode) {
        this.urlCode = urlCode;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
