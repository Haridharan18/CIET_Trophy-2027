
package com.ciet.ciet_trophy;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.AssertTrue;

@Entity
@Table(name = "registrations")
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String teamName;

    @NotBlank
    private String captainName;

    @NotBlank
    private String contactNumber;

    @NotBlank
    private String collegeInstitution;

    @NotBlank
    private String district;

    @AssertTrue
    private boolean informationConfirmed;

    public Registration() {
    }

    public Long getId() {
        return id;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCaptainName() {
        return captainName;
    }

    public void setCaptainName(String captainName) {
        this.captainName = captainName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getCollegeInstitution() {
        return collegeInstitution;
    }

    public void setCollegeInstitution(String collegeInstitution) {
        this.collegeInstitution = collegeInstitution;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public boolean isInformationConfirmed() {
        return informationConfirmed;
    }

    public void setInformationConfirmed(boolean informationConfirmed) {
        this.informationConfirmed = informationConfirmed;
    }
}
