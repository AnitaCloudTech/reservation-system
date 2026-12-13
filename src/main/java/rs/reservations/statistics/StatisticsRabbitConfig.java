package rs.reservations.statistics;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import rs.reservations.reservation.ReservationStatusChangedEvent;

@Configuration
@Profile("rabbit")
public class StatisticsRabbitConfig {

    public static final String QUEUE = "statistics.reservation-events";

    @Bean
    public Queue statisticsQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }

    @Bean
    public TopicExchange statisticsSourceExchange() {
        return new TopicExchange(ReservationStatusChangedEvent.EXCHANGE, true, false);
    }

    @Bean
    public Binding statisticsBinding() {
        return BindingBuilder.bind(statisticsQueue())
                .to(statisticsSourceExchange())
                .with("reservation.status.#");
    }
}