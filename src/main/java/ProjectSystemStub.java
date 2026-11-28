public class ProjectSystemStub implements ProjectSystemBridge {
    @Override
    public String addProject(String projectName, String description, int estimatedHours,
                      String firstName, String lastName, String email, String phoneNumber,
                                      String organization, boolean confirmed){
        return null;
    }

    @Override
    public RegistrationResult registerProject(String projectName, String[] studentIds, String mentorName,
                                              boolean confirmed){

        return new RegistrationResult(false, null, null);
    }

    @Override
    public void prepareRegistration(String projectName, boolean projectApproved,
                                    String[] studentIds, boolean studentsAlreadyRegistered,
                                    String mentorName, boolean mentorConsent,
                                    int mentorProjectCount, int registeredStudentCount) {
    }
}
