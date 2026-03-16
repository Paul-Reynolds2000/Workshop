package se.lexicon.workshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.workshop.entities.UserProfile;


import java.util.List;
import java.util.Optional;








public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByNicknameIgnoreCase(String nickname);

    List<UserProfile> findByPhoneNumber(String phoneNumber);


}
