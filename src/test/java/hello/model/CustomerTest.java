package hello.model;

.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomerTest {

    @Mock
    private Customer customer;

    @BeforeEach
    void setup() {
        customer = new Customer(1, "John", "Doe");
    }

    @Test
    void testConstructor() {
        Customer actual = new Customer(1, "John", "Doe");
        assertThat(actual.getId()).isEqualTo(1);
        assertThat(actual.getFirstName()).isEqualTo("John");
        assertThat(actual.getLastName()).isEqualTo("Doe");
    }

    @Test
    void testGetId() {
        long actual = customer.getId();
        assertThat(actual).isEqualTo(1);
    }

    @Test
    void testSetId() {
        customer.setId(2);
        long actual = customer.getId();
        assertThat(actual).isEqualTo(2);
    }

    @Test
    void testGetFirstName() {
        String actual = customer.getFirstName();
        assertThat(actual).isEqualTo("John");
    }

    @Test
    void testSetFirstName() {
        customer.setFirstName("Jane");
        String actual = customer.getFirstName();
        assertThat(actual).isEqualTo("Jane");
    }

    @Test
    void testGetLastName() {
        String actual = customer.getLastName();
        assertThat(actual).isEqualTo("Doe");
    }

    @Test
    void testSetLastName() {
        customer.setLastName("Smith");
        String actual = customer.getLastName();
        assertThat(actual).isEqualTo("Smith");
    }

    @Test
    void testToString() {
        String actual = customer.toString();
        assertThat(actual).isEqualTo("Customer{id=1, firstName='John', lastName='Doe'}");
    }

    @Test
    void testNullConstructor() {
        assertThrows(NullPointerException.class, () -> new Customer(null, "John", "Doe"));
    }

    @Test
    void testEmptyConstructor() {
        assertThrows(NullPointerException.class, () -> new Customer(1, "", "Doe"));
    }

    @Test
    void testEmptyConstructor2() {
        assertThrows(NullPointerException.class, () -> new Customer(1, "John", ""));
    }
}