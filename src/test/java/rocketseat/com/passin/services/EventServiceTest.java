package rocketseat.com.passin.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import rocketseat.com.passin.domain.attendee.Attendee;
import rocketseat.com.passin.domain.event.Event;
import rocketseat.com.passin.domain.event.exceptions.EventFullException;
import rocketseat.com.passin.domain.event.exceptions.EventNotFoundException;
import rocketseat.com.passin.dto.attendee.AttendeeIdDTO;
import rocketseat.com.passin.dto.attendee.AttendeeRequestDTO;
import rocketseat.com.passin.dto.event.EventIdDTO;
import rocketseat.com.passin.dto.event.EventRequestDTO;
import rocketseat.com.passin.dto.event.EventResponseDTO;
import rocketseat.com.passin.repositories.EventRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private AttendeeService attendeeService;

    @InjectMocks
    private EventService eventService;

    private Event testEvent;
    private Attendee testAttendee;

    @BeforeEach
    void setUp() {
        testEvent = new Event();
        testEvent.setId("event123");
        testEvent.setTitle("Test Event");
        testEvent.setDetails("Test Details");
        testEvent.setMaximumAttendees(10);
        testEvent.setSlug("test-event");

        testAttendee = new Attendee();
        testAttendee.setId("attendee123");
        testAttendee.setName("John Doe");
        testAttendee.setEmail("john@example.com");
        testAttendee.setEvent(testEvent);
        testAttendee.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void getEventDetail_ShouldReturnEventResponseDTO_WhenEventExists() {
        when(eventRepository.findById("event123")).thenReturn(Optional.of(testEvent));
        when(attendeeService.getAllAttendeesFromEvent("event123")).thenReturn(List.of(testAttendee));

        EventResponseDTO result = eventService.getEventDetail("event123");

        assertNotNull(result);
        assertEquals(testEvent.getTitle(), result.event().getTitle());
        assertEquals(1, result.attendeesCount());
    }

    @Test
    void getEventDetail_ShouldThrowEventNotFoundException_WhenEventDoesNotExist() {
        when(eventRepository.findById("event123")).thenReturn(Optional.empty());

        assertThrows(EventNotFoundException.class, () -> eventService.getEventDetail("event123"));
    }

    @Test
    void createEvent_ShouldReturnEventIdDTO_WhenValidEventRequestDTOIsProvided() {
        EventRequestDTO eventRequestDTO = new EventRequestDTO("Conference", "Tech Conference", 50);

        when(eventRepository.save(any(Event.class))).thenAnswer(invocation -> invocation.getArgument(0));

        EventIdDTO result = eventService.createEvent(eventRequestDTO);

        assertNotNull(result);
        assertNotNull(result.eventId());
        verify(eventRepository).save(any(Event.class));
    }

    @Test
    void createEvent_ShouldSetCorrectValues_WhenCreatingEvent() {
        EventRequestDTO eventRequestDTO = new EventRequestDTO("Webinar", "Online Webinar", 30);

        when(eventRepository.save(any(Event.class))).thenAnswer(invocation -> invocation.getArgument(0));

        eventService.createEvent(eventRequestDTO);

        verify(eventRepository).save(argThat(event -> 
            event.getTitle().equals("Webinar") &&
            event.getDetails().equals("Online Webinar") &&
            event.getMaximumAttendees() == 30 &&
            event.getSlug().equals("webinar")
        ));
    }

    @Test
    void registerAttendeeOnEvent_ShouldReturnAttendeeIdDTO_WhenRegistrationIsSuccessful() {
        AttendeeRequestDTO attendeeRequestDTO = new AttendeeRequestDTO("Jane Smith", "jane@example.com");

        when(eventRepository.findById("event123")).thenReturn(Optional.of(testEvent));
        when(attendeeService.getAllAttendeesFromEvent("event123")).thenReturn(List.of());
        when(attendeeService.registerAttendee(any(Attendee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AttendeeIdDTO result = eventService.registerAttendeeOnEvent("event123", attendeeRequestDTO);

        assertNotNull(result);
        assertNotNull(result.attendeeId());
        verify(attendeeService).registerAttendee(any(Attendee.class));
    }

    @Test
    void registerAttendeeOnEvent_ShouldThrowEventFullException_WhenEventIsFull() {
        AttendeeRequestDTO attendeeRequestDTO = new AttendeeRequestDTO("Jane Smith", "jane@example.com");

        when(eventRepository.findById("event123")).thenReturn(Optional.of(testEvent));
        when(attendeeService.getAllAttendeesFromEvent("event123")).thenReturn(List.of(testAttendee, testAttendee));

        assertThrows(EventFullException.class, () -> eventService.registerAttendeeOnEvent("event123", attendeeRequestDTO));
    }

    @Test
    void registerAttendeeOnEvent_ShouldThrowEventNotFoundException_WhenEventDoesNotExist() {
        AttendeeRequestDTO attendeeRequestDTO = new AttendeeRequestDTO("Jane Smith", "jane@example.com");

        when(eventRepository.findById("event123")).thenReturn(Optional.empty());

        assertThrows(EventNotFoundException.class, () -> eventService.registerAttendeeOnEvent("event123", attendeeRequestDTO));
    }

    @Test
    void createSlug_ShouldNormalizeAndFormatText_WhenInputContainsSpecialCharacters() {
        String input = "Hello World! How are you?";
        String expected = "hello-world-how-are-you";

        String result = eventService.createSlug(input);

        assertEquals(expected, result);
    }

    @Test
    void createSlug_ShouldConvertToLowerCase_WhenInputHasUppercaseLetters() {
        String input = "TEST EVENT";
        String expected = "test-event";

        String result = eventService.createSlug(input);

        assertEquals(expected, result);
    }

    @Test
    void createSlug_ShouldReplaceSpacesWithHyphens_WhenInputHasMultipleSpaces() {
        String input = "Event   With   Spaces";
        String expected = "event-with-spaces";

        String result = eventService.createSlug(input);

        assertEquals(expected, result);
    }
}