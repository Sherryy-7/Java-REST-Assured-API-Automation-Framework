import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import java.util.Arrays;
import java.util.Locale;

public class DataGeneration {
    public DataGeneration() throws JsonProcessingException {
    }

    public static StudentRequest main() {
        Faker faker = new Faker(new Locale("en"));
        StudentRequest student = new StudentRequest();
        student.setFirstName(faker.name().firstName());
        student.setLastName(faker.name().lastName());
        student.setCountry(faker.address().country());
        student.setCourses(Arrays.asList(
                faker.educator().course(),
                faker.educator().course(),
                faker.educator().course()
        ));
        student.setAdmissionDate(faker.date().birthday().toString());
        student.setAddress(faker.address().fullAddress());
        student.setCity(faker.address().city());
        student.setMobile(faker.phoneNumber().phoneNumber());
        student.setDescription(faker.lorem().paragraph());
        student.setProgramme(faker.educator().course());
        student.setAge(String.valueOf(faker.number().numberBetween(18, 60)));
        student.setEmail(faker.internet().emailAddress());
        return  student;
    }
    ObjectMapper objectMapper = new ObjectMapper();
    private Object StudentRequest;
    String jsonString = objectMapper.writeValueAsString(StudentRequest);
    public String getJsonString() {
        return jsonString;
    }
}

