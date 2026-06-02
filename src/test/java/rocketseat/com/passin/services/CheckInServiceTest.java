package rocketseat.com.passin.services;

.com.passin.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import lombok.extern.slf4j.Slf4j;

import rocketseat.com.passin.domain.attendee.Attendee;
import rocketseat.com.passin.domain.checkin.CheckIn;
import rocketseat.com.passin.domain.checkin.exceptions.CheckInAlreadyExistsException;
import rocketseat.com.passin.repositories.CheckinRepository;

@ExtendWith(MockitoExtension.class)
@Slf4j
public class CheckInServiceTest {

    @Mock
    private CheckinRepository checkinRepository;

    @InjectMocks
    private CheckInService checkInService;

    @BeforeEach
    void setup() {
        when(checkinRepository.findByAttendeeId(any())).thenReturn(Optional.empty());
    }

    @Test
    void shouldRegisterCheckIn() {
        // Given
        Attendee attendee = new Attendee();
        attendee.setId("attendee-id");

        // When
        checkInService.registerCheckIn(attendee);

        // Then
        verifyCheckInWasRegistered(attendee);
    }

    @Test
    void shouldThrowExceptionWhenAttendeeAlreadyCheckedIn() {
        // Given
        Attendee attendee = new Attendee();
        attendee.setId("attendee-id");
        when(checkinRepository.findByAttendeeId(any())).thenReturn(Optional.of(new CheckIn()));

        // When
        // Then
        assertThatThrownBy(() -> checkInService.registerCheckIn(attendee)).isInstanceOf(CheckInAlreadyExistsException.class);
    }

    @Test
    void shouldThrowExceptionWhenAttendeeIsNull() {
        // Given
        Attendee attendee = null;

        // When
        // Then
        assertThatThrownBy(() -> checkInService.registerCheckIn(attendee)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldRegisterCheckInWithCurrentDate() {
        // Given
        Attendee attendee = new Attendee();
        attendee.setId("attendee-id");

        // When
        checkInService.registerCheckIn(attendee);

        // Then
        CheckIn checkIn = checkinRepository.findByAttendeeId(attendee.getId()).orElseThrow();
        assertThat(checkIn.getCreatedAt()).isNotNull();
        assertThat(checkIn.getCreatedAt()).isBeforeOrEqualTo(LocalDateTime.now());
    }

    private void verifyCheckInWasRegistered(Attendee attendee) {
        CheckIn checkIn = checkinRepository.findByAttendeeId(attendee.getId()).orElseThrow();
        assertThat(checkIn.getAttendee()).isEqualTo(attendee);
    }
}