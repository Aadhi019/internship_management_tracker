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
            User studentUser = new User(null, "student", "student@123", "STUDENT");
            User mentorUser = new User(null, "mentor", "mentor@123", "MENTOR");

            userRepo.save(admin);
            userRepo.save(studentUser);
            userRepo.save(mentorUser);

            // Students
            Student s1 = new Student(null, "Bala", "bala@gmail.com", "Java");
            Student s2 = new Student(null, "Priya", "priya@gmail.com", "Python");
            studentRepo.save(s1);
            studentRepo.save(s2);

            // Mentors
            Mentor m1 = new Mentor(null, "Ravi", "ravi@company.com", "Backend");
            Mentor m2 = new Mentor(null, "Kavya", "kavya@company.com", "Frontend");
            mentorRepo.save(m1);
            mentorRepo.save(m2);

            // Internships
            Internship i1 = new Internship(null, "Web Development", "Build frontend apps", s1, m1);
            Internship i2 = new Internship(null, "Data Analysis", "Analyze datasets", s2, m2);
            internshipRepo.save(i1);
            internshipRepo.save(i2);

            System.out.println("✅ Sample data inserted successfully!");
        };
    }
}
