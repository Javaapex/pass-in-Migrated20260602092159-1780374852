package rocketseat.com.passin.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;
import rocketseat.com.passin.dto.attendee.AttendeeBadgeResponseDTO;
import rocketseat.com.passin.services.AttendeeService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AttendeeControllerTest {

    @Mock
    private AttendeeService attendeeService;

    @InjectMocks
    private AttendeeController attendeeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAttendeeBadge_ShouldReturnValidResponse_WhenAttendeeExists() {
        String attendeeId = "123";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();
        AttendeeBadgeResponseDTO expectedResponse = new AttendeeBadgeResponseDTO("John Doe", "Event Name", "123");

        when(attendeeService.getAttendeeBadge(attendeeId, uriComponentsBuilder)).thenReturn(expectedResponse);

        ResponseEntity<AttendeeBadgeResponseDTO> response = attendeeController.getAttendeeBadge(attendeeId, uriComponentsBuilder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedResponse, response.getBody());
        verify(attendeeService).getAttendeeBadge(attendeeId, uriComponentsBuilder);
    }

    @Test
    void getAttendeeBadge_ShouldReturnCorrectBadgeData_WhenAttendeeExists() {
        String attendeeId = "456";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();
        AttendeeBadgeResponseDTO expectedResponse = new AttendeeBadgeResponseDTO("Jane Smith", "Tech Conference", "456");

        when(attendeeService.getAttendeeBadge(attendeeId, uriComponentsBuilder)).thenReturn(expectedResponse);

        ResponseEntity<AttendeeBadgeResponseDTO> response = attendeeController.getAttendeeBadge(attendeeId, uriComponentsBuilder);

        assertEquals("Jane Smith", response.getBody().getName());
        assertEquals("Tech Conference", response.getBody().getEventTitle());
        assertEquals("456", response.getBody().getAttendeeId());
    }

    @Test
    void getAttendeeBadge_ShouldHandleNullResponseGracefully() {
        String attendeeId = "789";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();

        when(attendeeService.getAttendeeBadge(attendeeId, uriComponentsBuilder)).thenReturn(null);

        ResponseEntity<AttendeeBadgeResponseDTO> response = attendeeController.getAttendeeBadge(attendeeId, uriComponentsBuilder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNull(response.getBody());
    }

    @Test
    void registerCheckIn_ShouldReturnCreatedStatus_WhenAttendeeExists() {
        String attendeeId = "123";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();

        ResponseEntity response = attendeeController.registerCheckIn(attendeeId, uriComponentsBuilder);

        assertEquals(201, response.getStatusCodeValue());
        verify(attendeeService).checkInAttendee(attendeeId);
    }

    @Test
    void registerCheckIn_ShouldBuildCorrectUri_WhenAttendeeExists() {
        String attendeeId = "456";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();

        ResponseEntity response = attendeeController.registerCheckIn(attendeeId, uriComponentsBuilder);

        assertTrue(response.getHeaders().getLocation().toString().contains(attendeeId));
        verify(attendeeService).checkInAttendee(attendeeId);
    }

    @Test
    void registerCheckIn_ShouldCallServiceMethod_WhenAttendeeExists() {
        String attendeeId = "789";
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.newInstance();

        attendeeController.registerCheckIn(attendeeId, uriComponentsBuilder);

        verify(attendeeService).checkInAttendee(attendeeId);
    }
}