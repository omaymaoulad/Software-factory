package edu.campus.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.Role;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedData {

    @Bean
    CommandLineRunner seedRoomsAndUsers(RoomRepository roomRepository, UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User("Alice", Role.STUDENT));
                userRepository.save(new User("Bob", Role.STUDENT));
                userRepository.save(new User("Carol", Role.STAFF));
                userRepository.save(new User("Dave", Role.STAFF));
            }
            if (roomRepository.count() == 0) {
                roomRepository.save(new Room("Hall A", 30, false));
                roomRepository.save(new Room("Hall B", 20, false));
                roomRepository.save(new Room("Lab 1", 16, true));
                roomRepository.save(new Room("Lecture Hall C", 120, false));
                roomRepository.save(new Room("Lecture Hall D", 200, false));
                roomRepository.save(new Room("Seminar Room 1", 24, false));
                roomRepository.save(new Room("Seminar Room 2", 24, false));
                roomRepository.save(new Room("Seminar Room 3", 18, false));
                roomRepository.save(new Room("Study Room 1", 8, false));
                roomRepository.save(new Room("Study Room 2", 8, false));
                roomRepository.save(new Room("Computer Lab 2", 32, false));
                roomRepository.save(new Room("Project Room 1", 12, false));
                roomRepository.save(new Room("Project Room 2", 12, false));
                roomRepository.save(new Room("Conference Room", 40, false));
                roomRepository.save(new Room("Server Room", 10, true));
                roomRepository.save(new Room("Research Lab", 14, true));
                roomRepository.save(new Room("Maker Space", 20, true));
                roomRepository.save(new Room("Recording Studio", 8, true));
                roomRepository.save(new Room("Faculty Meeting Room", 15, true));
                roomRepository.save(new Room("Exam Room", 50, true));
            }
        };
    }
}
