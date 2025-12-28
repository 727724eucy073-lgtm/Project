@Test
@Order(72)
public void Day12_testAddInterviewFeedback() throws Exception {
    // Create department first
    String deptBody = "{ " +
        "\"departmentName\": \"Engineering\", " +
        "\"contactEmail\": \"engineering@example.com\", " +
        "\"contactPhone\": \"9876543210\" " +
    "}";
    
    mockMvc.perform(MockMvcRequestBuilders.post("/api/departments")
            .contentType(MediaType.APPLICATION_JSON)
            .content(deptBody))
            .andExpect(MockMvcResultMatchers.status().isCreated())
            .andReturn();
    
    // Create job position
    String positionBody = "{ " +
        "\"positionTitle\": \"Java Developer\", " +
        "\"description\": \"Java development role\", " +
        "\"location\": \"Bangalore\", " +
        "\"experienceRequired\": \"2-3 years\", " +
        "\"openings\": 1, " +
        "\"department\": { \"departmentId\": 1 } " +
    "}";
    
    mockMvc.perform(MockMvcRequestBuilders.post("/api/job-positions")
            .contentType(MediaType.APPLICATION_JSON)
            .content(positionBody))
            .andExpect(MockMvcResultMatchers.status().isCreated())
            .andReturn();
    
    // Create a user (candidate)
    String userBody = "{ " +
        "\"username\": \"john_candidate\", " +
        "\"email\": \"john@example.com\", " +
        "\"password\": \"password123\", " +
        "\"role\": \"CANDIDATE\", " +
        "\"phoneNumber\": \"9876543210\" " +
    "}";
    
    mockMvc.perform(MockMvcRequestBuilders.post("/api/users")
            .contentType(MediaType.APPLICATION_JSON)
            .content(userBody))
            .andExpected(MockMvcResultMatchers.status().isCreated())
            .andReturn();
    
    // Create a job application
    String applicationBody = "{ " +
        "\"coverLetter\": \"I am interested in this position\", " +
        "\"resumeUrl\": \"/resumes/john_resume.pdf\", " +
        "\"status\": \"INTERVIEW\", " +
        "\"priority\": \"HIGH\", " +
        "\"candidate\": { \"userId\": 1 }, " +
        "\"jobPosition\": { \"positionId\": 1 } " +
    "}";
    
    mockMvc.perform(MockMvcRequestBuilders.post("/api/job-applications")
            .contentType(MediaType.APPLICATION_JSON)
            .content(applicationBody))
            .andExpect(MockMvcResultMatchers.status().isCreated())
            .andReturn();
    
    // Create interview feedback
    String feedbackBody = "{ " +
        "\"content\": \"Candidate performed well in technical round\", " +
        "\"isInternal\": false, " +
        "\"interviewRound\": \"Technical Round 1\", " +
        "\"jobApplication\": { \"applicationId\": 1 }, " +
        "\"user\": { \"userId\": 1 } " +
    "}";

    mockMvc.perform(MockMvcRequestBuilders.post("/api/interview-feedbacks")
            .contentType(MediaType.APPLICATION_JSON)
            .content(feedbackBody)
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(MockMvcResultMatchers.status().isCreated())
            .andExpect(MockMvcResultMatchers.jsonPath("$.content").value("Candidate performed well in technical round"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.isInternal").value(false))
            .andExpect(MockMvcResultMatchers.jsonPath("$.interviewRound").value("Technical Round 1"))
            .andReturn();
}