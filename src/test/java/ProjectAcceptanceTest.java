import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class ProjectAcceptanceTest {

    private ProjectSystemBridge bridge = new ProjectSystemStub();
    @Test
    public void  testAddProjectSuccessfully(){
        //Arrange
        String projectName = "מערכת לניהול תורים";
        String description = "מערכת להזמנת תורים במרפאות";
        int estimatedHours = 200;
        String firstName = "דני";
        String lastName = "דניאל";
        String email = "DaniDaniel@sapir.com";
        String phoneNumber = "050-000-0000";
        String organization = "מכללת ספיר";
        boolean confirmed = true;

        //Act
        String projectCode = bridge.addProject(projectName, description, estimatedHours, firstName,
                lastName, email, phoneNumber, organization, confirmed);

        //Assert
        assertNotNull(projectCode);
        assertFalse(projectCode.isEmpty());
    }

    @Test
    public void  testAddProjectWithMissingDetails(){
        //Arrange
        String projectName = "מערכת לניהול תורים";
        String description = "מערכת להזמנת תורים במרפאות";
        int estimatedHours = 0;
        String firstName = "דני";
        String lastName = "דניאל";
        String email = "DaniDaniel@sapir.com";
        String phoneNumber = "050-000-0000";
        String organization = null;
        boolean confirmed = true;

        //Act
        String projectCode = bridge.addProject(projectName, description, estimatedHours, firstName,
                lastName, email, phoneNumber, organization, confirmed);

        //Assert
        assertNull(projectCode);
    }

    @Test
    public void testRegisterProjectSuccessfully() {
        //Arrange
        String selectedProject = "מערכת לניהול תורים";
        String[] studentIds = {"111111111", "222222222"};
        String mentorName = "מני מנחם";
        boolean confirmed = true;

        bridge.prepareRegistration(selectedProject, true, studentIds,
                false, mentorName, true, 2, 0);

        //Act
        RegistrationResult result = bridge.registerProject(selectedProject, studentIds,
                mentorName, confirmed);

        //Assert
        assertTrue(result.success());
        assertNotNull(result.message());
        assertFalse(result.message().isEmpty());
    }

    @Test
    public void testRegisterProjectWithoutMentorConsent() {
        //Arrange
        String selectedProject = "מערכת לניהול תורים";
        String[] studentIds = {"111111111", "222222222"};
        String mentorName = "מני מנחם";
        boolean confirmed = true;

        bridge.prepareRegistration(selectedProject, true, studentIds,
                false, mentorName, false, 2, 0);

        //Act
        RegistrationResult result = bridge.registerProject(selectedProject, studentIds,
                mentorName, confirmed);

        //Assert
        assertFalse(result.success());
        assertNotNull(result.message());
        assertFalse(result.message().isBlank());
        assertEquals("MENTOR_NOT_APPROVED", result.failureReason());
    }

}
