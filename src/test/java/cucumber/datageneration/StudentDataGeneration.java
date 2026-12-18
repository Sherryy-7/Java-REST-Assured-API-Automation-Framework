package cucumber.datageneration;

import com.github.javafaker.Faker;
import cucumber.request.StudentRequest;

import java.util.Arrays;

public class StudentDataGeneration {
    public static StudentRequest getStudentRequest() {
        Faker faker = new Faker();
        StudentRequest studentRequest = new StudentRequest();
        studentRequest.setFirstName(faker.name().firstName());
        studentRequest.setLastName(faker.name().lastName());
        studentRequest.setCountry(faker.address().country());
        studentRequest.setCourses(Arrays.asList(
                faker.educator().course(),
                faker.educator().course(),
                faker.educator().course()
        ));
        studentRequest.setAdmissionDate(faker.date().birthday().toString());
        studentRequest.setAddress(faker.address().fullAddress());
        studentRequest.setCity(faker.address().city());
        studentRequest.setMobile(faker.phoneNumber().phoneNumber());
        studentRequest.setDescription(faker.lorem().paragraph());
        studentRequest.setProgramme(faker.educator().course());
        studentRequest.setAge(String.valueOf(faker.number().numberBetween(18, 60)));
        studentRequest.setEmail(faker.internet().emailAddress());
   return studentRequest;
    }

}
