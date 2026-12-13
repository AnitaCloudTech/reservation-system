package rs.reservations.statistics.internal;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.reservations.reservation.ReservationStatus;

public interface StatusCounterRepository extends JpaRepository<StatusCounter, ReservationStatus> {
}