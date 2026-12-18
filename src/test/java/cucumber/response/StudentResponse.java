package cucumber.response;

import java.util.List;

public class StudentResponse {
    private String id;
    private String address;
    private String admissionDate;
    private String age;
    private String city;
    private String country;
    private List<String> courses;
    private String description;
    private String email;
    private String firstName;

    private String lastName;
    private String mobile;
    private String programme;

    // Default Constructor

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }



    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
    }

    // toString() Method
    @Override
    public String toString() {
        return "Student [address=" + address
                + ", admissionDate=" + admissionDate
                + ", age=" + age
                + ", city=" + city
                + ", country=" + country
                + ", courses=" + courses
                + ", description=" + description
                + ", email=" + email
                + ", firstName=" + firstName

                + ", lastName=" + lastName
                + ", mobile=" + mobile
                + ", programme=" + programme
                + "]";
    }


}
