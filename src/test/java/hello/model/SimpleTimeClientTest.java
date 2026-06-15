package hello.model;

.model;

import hello.declaration.TimeClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SimpleTimeClientTest {

    @Mock
    private TimeClient timeClient;

    @InjectMocks
    private SimpleTimeClient simpleTimeClient;

    @BeforeEach
    void setup() {
        simpleTimeClient = new SimpleTimeClient();
    }

    @Test
    void testSetTime() {
        // Test with valid hour, minute, second
        simpleTimeClient.setTime(12, 30, 0);
        assertEquals(LocalDateTime.of(LocalDate.now(), LocalTime.of(12, 30, 0)), simpleTimeClient.getLocalDateTime());

        // Test with invalid hour (out of range)
        assertThrows(IllegalArgumentException.class, () -> simpleTimeClient.setTime(25, 30, 0));

        // Test with null input
        assertThrows(NullPointerException.class, () -> simpleTimeClient.setTime(null, 30, 0));
    }

    @Test
    void testSetDate() {
        // Test with valid day, month, year
        simpleTimeClient.setDate(15, 6, 2024);
        assertEquals(LocalDateTime.of(LocalDate.of(15, 6, 2024), LocalTime.from(simpleTimeClient.getLocalDateTime())), simpleTimeClient.getLocalDateTime());

        // Test with invalid day (out of range)
        assertThrows(IllegalArgumentException.class, () -> simpleTimeClient.setDate(32, 6, 2024));

        // Test with null input
        assertThrows(NullPointerException.class, () -> simpleTimeClient.setDate(null, 6, 2024));
    }

    @Test
    void testSetDateAndTime() {
        // Test with valid day, month, year, hour, minute, second
        simpleTimeClient.setDateAndTime(15, 6, 2024, 12, 30, 0);
        assertEquals(LocalDateTime.of(LocalDate.of(15, 6, 2024), LocalTime.of(12, 30, 0)), simpleTimeClient.getLocalDateTime());

        // Test with invalid day (out of range)
        assertThrows(IllegalArgumentException.class, () -> simpleTimeClient.setDateAndTime(32, 6, 2024, 12, 30, 0));

        // Test with null input
        assertThrows(NullPointerException.class, () -> simpleTimeClient.setDateAndTime(null, 6, 2024, 12, 30, 0));
    }

    @Test
    void testGetLocalDateTime() {
        // Test with valid date and time
        assertEquals(LocalDateTime.now(), simpleTimeClient.getLocalDateTime());

        // Test with null input
        assertThrows(NullPointerException.class, () -> simpleTimeClient.getLocalDateTime());
    }

    @Test
    void testToString() {
        // Test with valid date and time
        assertEquals(simpleTimeClient.getLocalDateTime().toString(), simpleTimeClient.toString());

        // Test with null input
        assertThrows(NullPointerException.class, () -> simpleTimeClient.toString());
    }
}