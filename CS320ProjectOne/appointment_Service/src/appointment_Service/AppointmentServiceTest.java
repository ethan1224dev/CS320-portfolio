package appointment_Service;

import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentServiceTest {

    @Test
    void addAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 100000);

        Appointment appt = new Appointment("1", futureDate, "Test");
        service.addAppointment(appt);

        assertNotNull(service.getAppointment("1"));
    }

    @Test
    void duplicateAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 100000);

        Appointment appt1 = new Appointment("1", futureDate, "Test");
        Appointment appt2 = new Appointment("1", futureDate, "Test2");

        service.addAppointment(appt1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(appt2);
        });
    }

    @Test
    void deleteAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 100000);

        Appointment appt = new Appointment("1", futureDate, "Test");
        service.addAppointment(appt);

        service.deleteAppointment("1");

        assertNull(service.getAppointment("1"));
    }
}