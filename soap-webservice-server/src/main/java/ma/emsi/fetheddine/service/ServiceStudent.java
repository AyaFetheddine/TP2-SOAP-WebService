package ma.emsi.fetheddine.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import ma.emsi.fetheddine.model.Student;
import ma.emsi.fetheddine.enums.Genre;

import java.util.List;

@WebService(serviceName = "serviceWeb")
public class ServiceStudent {

    @WebMethod(operationName = "listStudents")
    public List<Student> listEtudiants() {
        return List.of(
                new Student(1, "Fetheddine", "Aya", Genre.Femme),
                new Student(2, "Bennis", "Zakaria", Genre.Homme),
                new Student(3, "Lahlou", "Ibtissam", Genre.Femme)
        );
    }
}
