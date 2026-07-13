import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    private Student s1;
    private Student s2;

    @BeforeEach
    void setUp() {
        s1 = new Student("100006,STEM,Junior,3.449,6.5,Debugging/Troubleshooting,Beginner,1,False,14.19,4,Allowed_With_Citation,5,3.666,65.92,High");
        s2 = new Student("100340,Humanities,Graduate,2.315,15.4,Copywriting/Drafting,Beginner,2,True,5.34,4,Allowed_With_Citation,5,2.428,55.3,Low");
    }

    @Test
    void constructor() {
        assertDoesNotThrow(() -> {
                    Student s = new Student("100406,Medical,Senior,2.554,6.65,Debugging/Troubleshooting,Beginner,1,False,10.74,6,Strict_Ban,6,2.777,84.58,Medium");
                }
        );
    }

    @Test
    void getYearOfStudy() {
        assertEquals("Junior", s1.getYearOfStudy());
        assertEquals("Graduate", s2.getYearOfStudy());
    }

    @Test
    void getMajorCategory() {
        assertEquals("STEM", s1.getMajorCategory());
        assertEquals("Humanities", s2.getMajorCategory());
    }

    @Test
    void getPreSemesterGPA() {
        assertEquals(3.449, s1.getPreSemesterGPA());
        assertEquals(2.315, s2.getPreSemesterGPA());

    }

    @Test
    void getPostSemesterGPA() {
        assertEquals(3.666, s1.getPostSemesterGPA());
        assertEquals(2.428, s2.getPostSemesterGPA());
    }

    @Test
    void getWeeklyAIHours() {
        assertEquals(6.5, s1.getWeeklyAIHours());
        assertEquals(15.4, s2.getWeeklyAIHours());
    }

    @Test
    void getTraditionalStudyHours() {
        assertEquals(14.19, s1.getTraditionalStudyHours());
        assertEquals(5.34, s2.getTraditionalStudyHours());
    }

    @Test
    void getPerceivedAIDependency() {
        assertEquals(4, s1.getPerceivedAIDependency());
        assertEquals(4, s2.getPerceivedAIDependency());
    }

    @Test
    void getSkillRetention() {
        assertEquals(65.92, s1.getSkillRetention());
        assertEquals(55.3, s2.getSkillRetention());
    }

    @Test
    void getAnxietyLevel() {
        assertEquals(5, s1.getAnxietyLevel());
        assertEquals(5, s2.getAnxietyLevel());
    }
}