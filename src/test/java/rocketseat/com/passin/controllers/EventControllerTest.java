package rocketseat.com.passin.controllers;

.com.passin.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.net.URI;

import rocketseat.com.passin.dto.attendee.AttendeeIdDTO;
import rocketseat.com.passin.dto.attendee.AttendeeRequestDTO;
import rocketseat.com.passin.dto.attendee.AttendeesListResponseDTO;
import rocketseat.com.passin.dto.event.EventIdDTO;
import rocketseat.com.passin.dto.event.EventRequestDTO;
import rocketseat.com.passin.dto.event.EventResponseDTO;
import rocketseat.com.passin.services.AttendeeService;
import rocketseat.com.passin.services.EventService;

@ExtendWith(MockitoExtension.class)
public class EventControllerTest {

    @Mock
    private EventService eventService;

    @Mock
    private AttendeeService attendeeService;

    @InjectMocks
    private EventController eventController;

    @BeforeEach
    void setup() {
        when(eventService.getEventDetail(any())).thenReturn(new EventResponseDTO());
        when(eventService.createEvent(any())).thenReturn(new EventIdDTO());
        when(eventService.registerAttendeeOnEvent(any(), any())).thenReturn(new AttendeeIdDTO());
        when(attendeeService.getEventsAttendee(any())).thenReturn(new AttendeesListResponseDTO());
    }

    @Test
    void testGetEvent() {
        String eventId = "123";
        ResponseEntity<EventResponseDTO> response = eventController.getEvent(eventId);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(new EventResponseDTO(), response.getBody());
    }

    @Test
    void testGetEventNotFound() {
        when(eventService.getEventDetail(any())).thenReturn(null);
        String eventId = "123";
        assertThrows(NullPointerException.class, () -> eventController.getEvent(eventId));
    }

    @Test
    void testCreateEvent() {
        EventRequestDTO body = new EventRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("http://localhost");
        ResponseEntity<EventIdDTO> response = eventController.createEvent(body, uriComponentsBuilder);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(new EventIdDTO(), response.getBody());
    }

    @Test
    void testCreateEventNullBody() {
        EventRequestDTO body = null;
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("http://localhost");
        assertThrows(NullPointerException.class, () -> eventController.createEvent(body, uriComponentsBuilder));
    }

    @Test
    void testRegisterParticipant() {
        String eventId = "123";
        AttendeeRequestDTO body = new AttendeeRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("http://localhost");
        ResponseEntity<AttendeeIdDTO> response = eventController.registerParticipant(eventId, body, uriComponentsBuilder);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(new AttendeeIdDTO(), response.getBody());
    }

    @Test
    void testRegisterParticipantNotFound() {
        when(eventService.registerAttendeeOnEvent(any(), any())).thenReturn(null);
        String eventId = "123";
        AttendeeRequestDTO body = new AttendeeRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("http://localhost");
        assertThrows(NullPointerException.class, () -> eventController.registerParticipant(eventId, body, uriComponentsBuilder));
    }

    @Test
    void testGetEventAttendees() {
        String id = "123";
        ResponseEntity<AttendeesListResponseDTO> response = eventController.getEventAttendees(id);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(new AttendeesListResponseDTO(), response.getBody());
    }

    @Test
    void testGetEventAttendeesNotFound() {
        when(attendeeService.getEventsAttendee(any())).thenReturn(null);
        String id = "123";
        assertThrows(NullPointerException.class, () -> eventController.getEventAttendees(id));
    }
}