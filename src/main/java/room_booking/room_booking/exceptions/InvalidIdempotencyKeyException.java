package room_booking.room_booking.exceptions;

public class InvalidIdempotencyKeyException extends RuntimeException{

    public InvalidIdempotencyKeyException(String message){
        super(message);
    }
}
