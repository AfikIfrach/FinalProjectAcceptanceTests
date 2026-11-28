public interface ProjectSystemBridge {
    String addProject(String projectName, String description, int estimatedHours,
                      String firstName, String lastName, String email, String phoneNumber,
                      String organization, boolean confirmed);

    RegistrationResult registerProject(String projectName, String[] studentIds, String mentorName,
                    boolean confirmed);

    void prepareRegistration(String projectName, boolean projectApproved,
                             String[] studentIds, boolean studentsAlreadyRegistered,
                             String mentorName, boolean mentorConsent,
                             int mentorProjectCount, int registeredStudentCount);
}
