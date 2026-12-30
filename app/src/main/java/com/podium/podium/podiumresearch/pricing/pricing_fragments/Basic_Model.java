package com.podium.podium.podiumresearch.pricing.pricing_fragments;

public class Basic_Model {

    String subcategory,details,P_Monthly,P_Quaterly,P_HalfYearly,P_Yearly,Medium,Sample,Features;

    public Basic_Model(String subcategory, String details, String p_Monthly, String p_Quaterly, String p_HalfYearly, String p_Yearly, String medium, String sample, String features) {
        this.subcategory = subcategory;
        this.details = details;
        P_Monthly = p_Monthly;
        P_Quaterly = p_Quaterly;
        P_HalfYearly = p_HalfYearly;
        P_Yearly = p_Yearly;
        Medium = medium;
        Sample = sample;
        Features = features;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getP_Monthly() {
        return P_Monthly;
    }

    public void setP_Monthly(String p_Monthly) {
        P_Monthly = p_Monthly;
    }

    public String getP_Quaterly() {
        return P_Quaterly;
    }

    public void setP_Quaterly(String p_Quaterly) {
        P_Quaterly = p_Quaterly;
    }

    public String getP_HalfYearly() {
        return P_HalfYearly;
    }

    public void setP_HalfYearly(String p_HalfYearly) {
        P_HalfYearly = p_HalfYearly;
    }

    public String getP_Yearly() {
        return P_Yearly;
    }

    public void setP_Yearly(String p_Yearly) {
        P_Yearly = p_Yearly;
    }

    public String getMedium() {
        return Medium;
    }

    public void setMedium(String medium) {
        Medium = medium;
    }

    public String getSample() {
        return Sample;
    }

    public void setSample(String sample) {
        Sample = sample;
    }

    public String getFeatures() {
        return Features;
    }

    public void setFeatures(String features) {
        Features = features;
    }
}
