package com.mda.staffsystem.dto;

public class EmployeeApplicationDTO {

    private Long appId;

    // Section 1 - Personal
    private String fullName;
    private String dateOfBirth;
    private String gender;
    private String nationality;
    private String icNumber;

    // Section 2 - Contact
    private String email;
    private String phone;
    private String address;
    private String city;
    private String postcode;

    // Section 3 - Employment
    private String position;
    private Long deptId;
    private String deptName;
    private String joinDate;
    private Double salary;
    private String employmentType;

    // Section 4 - Education
    private String educationLevel;
    private String institution;
    private String skills;
    private int hasCertification;
    private int langEnglish;
    private int langMalay;
    private int langMandarin;

    // Section 5 - Summary
    private String remarks;
    private int status;
    private String createdAt;

    public Long getAppId() { return appId; }
    public void setAppId(Long appId) { this.appId = appId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getIcNumber() { return icNumber; }
    public void setIcNumber(String icNumber) { this.icNumber = icNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Long getDeptId() { return deptId; }
    public void setDeptId(Long deptId) { this.deptId = deptId; }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }

    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }

    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public int getHasCertification() { return hasCertification; }
    public void setHasCertification(int hasCertification) { this.hasCertification = hasCertification; }

    public int getLangEnglish() { return langEnglish; }
    public void setLangEnglish(int langEnglish) { this.langEnglish = langEnglish; }

    public int getLangMalay() { return langMalay; }
    public void setLangMalay(int langMalay) { this.langMalay = langMalay; }

    public int getLangMandarin() { return langMandarin; }
    public void setLangMandarin(int langMandarin) { this.langMandarin = langMandarin; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
