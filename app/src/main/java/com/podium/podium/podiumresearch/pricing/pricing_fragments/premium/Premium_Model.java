package com.podium.podium.podiumresearch.pricing.pricing_fragments.premium;

public class Premium_Model {

    String premium_subcategory,premium_details,premium_P_Monthly,premium_P_Quaterly,premium_P_HalfYearly,
            premium_P_Yearly,premium_Medium,premium_Sample,premium_Features;

    public Premium_Model(String premium_subcategory, String premium_details, String premium_P_Monthly, String premium_P_Quaterly, String premium_P_HalfYearly, String premium_P_Yearly, String premium_Medium, String premium_Sample, String premium_Features) {
        this.premium_subcategory = premium_subcategory;
        this.premium_details = premium_details;
        this.premium_P_Monthly = premium_P_Monthly;
        this.premium_P_Quaterly = premium_P_Quaterly;
        this.premium_P_HalfYearly = premium_P_HalfYearly;
        this.premium_P_Yearly = premium_P_Yearly;
        this.premium_Medium = premium_Medium;
        this.premium_Sample = premium_Sample;
        this.premium_Features = premium_Features;
    }

    public String getPremium_subcategory() {
        return premium_subcategory;
    }

    public void setPremium_subcategory(String premium_subcategory) {
        this.premium_subcategory = premium_subcategory;
    }

    public String getPremium_details() {
        return premium_details;
    }

    public void setPremium_details(String premium_details) {
        this.premium_details = premium_details;
    }

    public String getPremium_P_Monthly() {
        return premium_P_Monthly;
    }

    public void setPremium_P_Monthly(String premium_P_Monthly) {
        this.premium_P_Monthly = premium_P_Monthly;
    }

    public String getPremium_P_Quaterly() {
        return premium_P_Quaterly;
    }

    public void setPremium_P_Quaterly(String premium_P_Quaterly) {
        this.premium_P_Quaterly = premium_P_Quaterly;
    }

    public String getPremium_P_HalfYearly() {
        return premium_P_HalfYearly;
    }

    public void setPremium_P_HalfYearly(String premium_P_HalfYearly) {
        this.premium_P_HalfYearly = premium_P_HalfYearly;
    }

    public String getPremium_P_Yearly() {
        return premium_P_Yearly;
    }

    public void setPremium_P_Yearly(String premium_P_Yearly) {
        this.premium_P_Yearly = premium_P_Yearly;
    }

    public String getPremium_Medium() {
        return premium_Medium;
    }

    public void setPremium_Medium(String premium_Medium) {
        this.premium_Medium = premium_Medium;
    }

    public String getPremium_Sample() {
        return premium_Sample;
    }

    public void setPremium_Sample(String premium_Sample) {
        this.premium_Sample = premium_Sample;
    }

    public String getPremium_Features() {
        return premium_Features;
    }

    public void setPremium_Features(String premium_Features) {
        this.premium_Features = premium_Features;
    }
}
