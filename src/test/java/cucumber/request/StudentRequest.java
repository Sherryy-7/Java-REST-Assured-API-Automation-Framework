package cucumber.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter @Setter
public class StudentRequest {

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
