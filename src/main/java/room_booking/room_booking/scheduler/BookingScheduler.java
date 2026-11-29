package room_booking.room_booking.scheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import room_booking.room_booking.entity.State;
import room_booking.room_booking.repository.BookingRepository;
import room_booking.room_booking.repository.IdempotencyKeyRepository;
import java.time.LocalDateTime;

@Component
public class BookingScheduler {

    private static final Logger log = LoggerFactory.getLogger(BookingScheduler.class);

    private final BookingRepository bookingRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public BookingScheduler(BookingRepository bookingRepository, IdempotencyKeyRepository idempotencyKeyRepository) {
        this.bookingRepository = bookingRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }

    @Scheduled(cron = "0 */5 * * * *")
    @Transactional
    public void finishPastBookings() {
        int finished = bookingRepository.finishPastBookings(State.OPENED, State.FINISHED, LocalDateTime.now());
        if (finished > 0) {
            log.info("Finished {} past bookings", finished);
        }
    }

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void deleteOldIdempotencyKeys() {
        int deleted = idempotencyKeyRepository.deleteOlderThan(LocalDateTime.now().minusDays(1));
        if (deleted > 0) {
            log.info("Deleted {} old idempotency keys", deleted);
        }
    }
}
