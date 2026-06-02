package rocketseat.com.passin.config;

.com.passin.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import rocketseat.com.passin.domain.attendee.exceptions.AttendeeAlreadyExistException;
import rocketseat.com.passin.domain.attendee.exceptions.AttendeeNotFoundException;
import rocketseat.com.passin.domain.checkin.exceptions.CheckInAlreadyExistsException;
import rocketseat.com.passin.domain.event.exceptions.EventFullException;
import rocketseat.com.passin.domain.event.exceptions.EventNotFoundException;
import rocketseat.com.passin.dto.general.ErrorResponseDTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExceptionEntityHandlerTest {

    @Mock
    private EventNotFoundException eventNotFoundException;

    @Mock
    private EventFullException eventFullException;

    @Mock
    private AttendeeNotFoundException attendeeNotFoundException;

    @Mock
    private AttendeeAlreadyExistException attendeeAlreadyExistException;

    @Mock
    private CheckInAlreadyExistsException checkInAlreadyExistsException;

    @InjectMocks
    private ExceptionEntityHandler exceptionEntityHandler;

    @BeforeEach
    void setup() {
        exceptionEntityHandler = new ExceptionEntityHandler();
    }

    @Test
    void handleEventNotFound_ReturnsNotFoundResponse() {
        when(eventNotFoundException.getMessage()).thenReturn("Event not found");
        ResponseEntity response = exceptionEntityHandler.handleEventNotFound(eventNotFoundException);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void handleEventNotFound_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> exceptionEntityHandler.handleEventNotFound(null));
    }

    @Test
    void handleEventFull_ReturnsBadRequestResponse() {
        when(eventFullException.getMessage()).thenReturn("Event is full");
        ResponseEntity<ErrorResponseDTO> response = exceptionEntityHandler.handleEventFull(eventFullException);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Event is full", response.getBody().getMessage());
    }

    @Test
    void handleEventFull_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> exceptionEntityHandler.handleEventFull(null));
    }

    @Test
    void handleAttendeeNotFound_ReturnsNotFoundResponse() {
        when(attendeeNotFoundException.getMessage()).thenReturn("Attendee not found");
        ResponseEntity response = exceptionEntityHandler.handleAttendeeNotFound(attendeeNotFoundException);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void handleAttendeeNotFound_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> exceptionEntityHandler.handleAttendeeNotFound(null));
    }

    @Test
    void handleAttendeeAlreadyExists_ReturnsConflictResponse() {
        when(attendeeAlreadyExistException.getMessage()).thenReturn("Attendee already exists");
        ResponseEntity response = exceptionEntityHandler.handleAttendeeAlreadyExists(attendeeAlreadyExistException);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    void handleAttendeeAlreadyExists_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> exceptionEntityHandler.handleAttendeeAlreadyExists(null));
    }

    @Test
    void handleCheckInAlreadyExists_ReturnsConflictResponse() {
        when(checkInAlreadyExistsException.getMessage()).thenReturn("Check-in already exists");
        ResponseEntity response = exceptionEntityHandler.handleCheckInAlreadyExists(checkInAlreadyExistsException);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    void handleCheckInAlreadyExists_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> exceptionEntityHandler.handleCheckInAlreadyExists(null));
    }
}