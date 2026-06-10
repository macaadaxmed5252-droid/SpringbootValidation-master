package validationDemo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import javax.print.attribute.standard.DateTimeAtCreation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Student createStudent(StudentRequest request) {
        Date now = new Date();

        Student newStudent = new Student();
        newStudent.setId(idGenerator.incrementAndGet());
        newStudent.setName(request.getName());
        newStudent.setEmail(request.getEmail());
        newStudent.setAddress(toAddress(request.getAddress()));
        newStudent.setCourses(new ArrayList<>(request.getCourses()));
        newStudent.setStatus("Active");
        newStudent.setCreatedAt(now);
        newStudent.setUpdatedAt(now);

        students.put(newStudent.getId(), newStudent);

        return newStudent;
    }

    public Student getStudent(Long id) {
        return students.get(id);
    }

    public Student updateStudent(StudentRequest request) {
        Student student = students.get(request.getId());

        if (student == null) {
            return null;
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAddress(toAddress(request.getAddress()));
        student.setAddress(toAddress(request.getAddress()));
        student.setCourses(new ArrayList<>(request.getCourses()));
        student.setUpdatedAt(new Date());

        students.put(student.getId(), student);

        return student;
    }

    public Collection<Student> getAllStudents() {
        return students.values();
    }
    private Address toAddress(AddressREquest request) {
        Address address = new Address();
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        return address;
    }

}
