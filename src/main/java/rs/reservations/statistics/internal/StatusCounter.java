package rs.reservations.statistics.internal;

import jakarta.persistence.*;
import rs.reservations.reservation.ReservationStatus;

/** Jedan red tabele reservation_statistics: status i broj promena na taj status. */
@Entity
@Table(name = "reservation_statistics")
public class StatusCounter {

    @Id
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ReservationStatus status;

    @Column(nullable = false)
    private long total;

    protected StatusCounter() { }

    public StatusCounter(ReservationStatus status) {
        this.status = status;
        this.total = 0;
    }

    public void increment() {
        total++;
    }

    public ReservationStatus getStatus() { return status; }

    public long getTotal() { return total; }
}