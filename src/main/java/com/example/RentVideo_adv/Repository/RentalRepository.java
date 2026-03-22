package com.example.RentVideo_adv.Repository;
package com.example.RentVideo_adv.Entities.*;

import java.util.Optional;

import com.example.RentVideo_adv.Entities.Rental;
import com.example.RentVideo_adv.Entities.User;
import com.example.RentVideo_adv.Entities.Video;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    long countByUserAndReturnedAtIsNull(User user);

    Optional<Rental> findByUserAndVideoAndReturnedAtIsNull(User user, Video video);
}
