package rs.reservations.statistics;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import rs.reservations.reservation.ReservationStatus;
import rs.reservations.reservation.ReservationStatusChangedEvent;
import rs.reservations.statistics.internal.StatusCounter;
import rs.reservations.statistics.internal.StatusCounterRepository;

import java.util.EnumMap;
import java.util.Map;

/** Brojači promena po statusu – čuvaju se u tabeli reservation_statistics (preživljavaju restart). */
@Component
public class ReservationStatistics {

    private final StatusCounterRepository repository;

    public ReservationStatistics(StatusCounterRepository repository) {
        this.repository = repository;
    }

    /** Nova transakcija: poziva se posle commit-a rezervacije (AFTER_COMMIT) ili iz RabbitMQ listenera. */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(ReservationStatusChangedEvent event) {
        StatusCounter counter = repository.findById(event.newStatus())
                .orElseGet(() -> new StatusCounter(event.newStatus()));
        counter.increment();
        repository.save(counter);
    }

    @Transactional(readOnly = true)
    public Map<ReservationStatus, Long> snapshot() {
        Map<ReservationStatus, Long> result = new EnumMap<>(ReservationStatus.class);
        repository.findAll().forEach(c -> result.put(c.getStatus(), c.getTotal()));
        return result;
    }
}