package com.internship.system.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.internship.system.entity.Internship;
import com.internship.system.entity.Mentor;
import com.internship.system.entity.Student;
import com.internship.system.entity.User;
import com.internship.system.repository.InternshipRepository;
import com.internship.system.repository.MentorRepository;
import com.internship.system.repository.StudentRepository;
import com.internship.system.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(
            StudentRepository studentRepo,
            MentorRepository mentorRepo,
            InternshipRepository internshipRepo,
            UserRepository userRepo) {

        return args -> {
            // Users
            User admin = new User(null, "admin", "admin@2024", "ADMIN");
            User newAdmin = new User(null, "superadmin", "admin123", "ADMIN");
            userRepo.save(admin);
            userRepo.save(newAdmin);
            
            // Student users
            userRepo.save(new User(null, "alice.cooper", "student123", "STUDENT"));
            userRepo.save(new User(null, "tom.anderson", "student123", "STUDENT"));
            userRepo.save(new User(null, "sophie.miller", "student123", "STUDENT"));
            userRepo.save(new User(null, "james.wilson", "student123", "STUDENT"));
            userRepo.save(new User(null, "rachel.green", "student123", "STUDENT"));
            userRepo.save(new User(null, "kevin.park", "student123", "STUDENT"));
            userRepo.save(new User(null, "olivia.martinez", "student123", "STUDENT"));
            userRepo.save(new User(null, "daniel.kim", "student123", "STUDENT"));
            userRepo.save(new User(null, "grace.thompson", "student123", "STUDENT"));
            
            // Mentor users
            userRepo.save(new User(null, "john.smith", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "sarah.johnson", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "mike.chen", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "lisa.brown", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "david.wilson", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "emma.davis", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "alex.rodriguez", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "jennifer.lee", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "robert.taylor", "mentor123", "MENTOR"));
            userRepo.save(new User(null, "maria.garcia", "mentor123", "MENTOR"));

            // Students
            Student s1 = new Student(null, "Alice Cooper", "alice.cooper@student.com", "Java, Spring Boot, MySQL");
            Student s2 = new Student(null, "Tom Anderson", "tom.anderson@student.com", "Python, Django, PostgreSQL");
            Student s3 = new Student(null, "Sophie Miller", "sophie.miller@student.com", "JavaScript, React, Node.js");
            Student s4 = new Student(null, "James Wilson", "james.wilson@student.com", "C#, .NET, SQL Server");
            Student s5 = new Student(null, "Rachel Green", "rachel.green@student.com", "HTML, CSS, JavaScript, Vue.js");
            Student s6 = new Student(null, "Kevin Park", "kevin.park@student.com", "Java, Android, Kotlin");
            Student s7 = new Student(null, "Olivia Martinez", "olivia.martinez@student.com", "Python, Machine Learning, TensorFlow");
            Student s8 = new Student(null, "Daniel Kim", "daniel.kim@student.com", "React Native, Flutter, Mobile UI");
            Student s9 = new Student(null, "Grace Thompson", "grace.thompson@student.com", "PHP, Laravel, WordPress");
            studentRepo.save(s1); studentRepo.save(s2); studentRepo.save(s3); studentRepo.save(s4); studentRepo.save(s5);
            studentRepo.save(s6); studentRepo.save(s7); studentRepo.save(s8); studentRepo.save(s9);

            // Mentors
            Mentor m1 = new Mentor(null, "John Smith", "john.smith@company.com", "Java Development");
            Mentor m2 = new Mentor(null, "Sarah Johnson", "sarah.johnson@company.com", "Python & Data Science");
            Mentor m3 = new Mentor(null, "Mike Chen", "mike.chen@company.com", "React & Frontend");
            Mentor m4 = new Mentor(null, "Lisa Brown", "lisa.brown@company.com", "DevOps & Cloud");
            Mentor m5 = new Mentor(null, "David Wilson", "david.wilson@company.com", "Mobile Development");
            Mentor m6 = new Mentor(null, "Emma Davis", "emma.davis@company.com", "Machine Learning");
            Mentor m7 = new Mentor(null, "Alex Rodriguez", "alex.rodriguez@company.com", "Backend Architecture");
            Mentor m8 = new Mentor(null, "Jennifer Lee", "jennifer.lee@company.com", "UI/UX Design");
            Mentor m9 = new Mentor(null, "Robert Taylor", "robert.taylor@company.com", "Database Management");
            Mentor m10 = new Mentor(null, "Maria Garcia", "maria.garcia@company.com", "Cybersecurity");
            mentorRepo.save(m1); mentorRepo.save(m2); mentorRepo.save(m3); mentorRepo.save(m4); mentorRepo.save(m5);
            mentorRepo.save(m6); mentorRepo.save(m7); mentorRepo.save(m8); mentorRepo.save(m9); mentorRepo.save(m10);

            // Internships
            Internship i1 = new Internship(null, "Full Stack Web Development", "Build complete web applications using Java Spring Boot", s1, m1);
            Internship i2 = new Internship(null, "Data Science Project", "Machine learning and data analysis with Python", s2, m2);
            Internship i3 = new Internship(null, "React Frontend Development", "Create modern responsive web interfaces", s3, m3);
            Internship i4 = new Internship(null, "Cloud DevOps Implementation", "Deploy and manage applications on AWS", s4, m4);
            Internship i5 = new Internship(null, "Mobile App Development", "Build cross-platform mobile applications", s5, m5);
            Internship i6 = new Internship(null, "AI/ML Research Project", "Deep learning and neural network implementation", s6, m6);
            Internship i7 = new Internship(null, "Backend API Development", "Design and build RESTful APIs and microservices", s7, m7);
            Internship i8 = new Internship(null, "UI/UX Design Project", "Create user-centered design solutions", s8, m8);
            Internship i9 = new Internship(null, "Database Optimization", "Performance tuning and database design", s9, m9);
            internshipRepo.save(i1); internshipRepo.save(i2); internshipRepo.save(i3);
            internshipRepo.save(i4); internshipRepo.save(i5); internshipRepo.save(i6);
            internshipRepo.save(i7); internshipRepo.save(i8); internshipRepo.save(i9);

            System.out.println("✅ Sample data inserted successfully!");
        };
    }
}
