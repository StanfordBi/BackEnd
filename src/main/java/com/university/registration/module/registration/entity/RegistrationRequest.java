import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name = "registration_requests")
@Data
public class RegistrationRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "student_id")
    private Student student;

    private String semester;

    @Enumerated(EnumType.STRING)
    private RequestType type; // NEW_REGISTRATION, WITHDRAWAL, IMPROVEMENT [cite: 1, 9]

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private String reason;

    @OneToMany(mappedBy = "registrationRequest", cascade = CascadeType.ALL)
    private List<RequestedCourse> requestedCourses;
}