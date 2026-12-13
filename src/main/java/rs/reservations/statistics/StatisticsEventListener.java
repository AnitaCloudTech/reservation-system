package rs.reservations.statistics;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import rs.reservations.reservation.ReservationStatusChangedEvent;

/** Sluša lokalni Spring događaj, tek posle uspešnog commit-a. */
@Component
public class StatisticsEventListener {

    private final ReservationStatistics statistics;

    public StatisticsEventListener(ReservationStatistics statistics) {
        this.statistics = statistics;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void on(ReservationStatusChangedEvent event) {
        statistics.record(event);
    }
}