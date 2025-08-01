package com.fdmgroup.SpringBootBankApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeocoderResponse {

    @JsonProperty("standard")
    private Standard standard;

    public Standard getStandard() {
        return standard;
    }

    public void setStandard(Standard standard) {
        this.standard = standard;
    }

    public static class Standard {
        private String city;
        private String prov;

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getProv() {
            return prov;
        }

        public void setProv(String prov) {
            this.prov = prov;
        }
    }
}
