package rs.reservations.statistics;

import org.springframework.stereotype.Component;
import rs.reservations.reservation.ReservationStatus;
import rs.reservations.reservation.ReservationStatusChangedEvent;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Broj promena po statusu, čuva se samo u memoriji. */
@Component
public class ReservationStatistics {

    private final Map<ReservationStatus, AtomicLong> counts = new ConcurrentHashMap<>();

    public void record(ReservationStatusChangedEvent event) {
        counts.computeIfAbsent(event.newStatus(), s -> new AtomicLong()).incrementAndGet();
    }

    public Map<ReservationStatus, Long> snapshot() {
        Map<ReservationStatus, Long> result = new EnumMap<>(ReservationStatus.class);
        counts.forEach((status, count) -> result.put(status, count.get()));
        return result;
    }
}