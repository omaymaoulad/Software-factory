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
            }
            if (roomRepository.count() == 0) {
                roomRepository.save(new Room("Hall A", 30, false));
                roomRepository.save(new Room("Hall B", 20, false));
                roomRepository.save(new Room("Lab 1", 16, true));
            }
        };
    }
}
