import org.junit.Rule;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.rules.TemporaryFolder;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class StudentListTest {
    private StudentList list1;
    private StudentList list2;
    private File tempFile1;
    private File tempFile2;
    @Rule
    public TemporaryFolder testFolder = new TemporaryFolder();

    @BeforeEach
    void setUp() {
        try {
            testFolder.create();
            tempFile1 = testFolder.newFile("testdata1.csv");
            tempFile2 = testFolder.newFile("testdata2.csv");
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile1));
            writer.write(String.join(
                    "\n",
                    "Student_ID,Major_Category,Year_of_Study,Pre_Semester_GPA,Weekly_GenAI_Hours,Primary_Use_Case,Prompt_Engineering_Skill,Tool_Diversity,Paid_Subscription,Traditional_Study_Hours,Perceived_AI_Dependency,Institutional_Policy,Anxiety_Level_During_Exams,Post_Semester_GPA,Skill_Retention_Score,Burnout_Risk_Level",
                    "100001,Humanities,Senior,2.418,23.31,Copywriting/Drafting,Beginner,1,True,8.13,5,Allowed_With_Citation,6,2.393,86.44,High",
                    "100002,Medical,Junior,3.821,1.12,Ideation,Advanced,5,False,16.65,3,Allowed_With_Citation,9,3.696,69.39,Low",
                    "100003,Business,Freshman,3.398,21.26,Summarizing_Reading,Beginner,2,False,10.35,5,Strict_Ban,9,3.499,73.93,Medium",
                    "100004,Business,Senior,3.789,1.82,Copywriting/Drafting,Intermediate,4,False,15.23,2,Allowed_With_Citation,2,4.0,63.58,Medium",
                    "100005,STEM,Sophomore,3.635,9.29,Debugging/Troubleshooting,Advanced,4,False,12.55,4,Allowed_With_Citation,4,3.798,100.0,Medium",
                    "100006,STEM,Junior,3.449,6.5,Debugging/Troubleshooting,Beginner,1,False,14.19,4,Allowed_With_Citation,5,3.666,65.92,High",
                    "100007,STEM,Freshman,3.622,31.41,Summarizing_Reading,Advanced,5,True,13.11,8,Allowed_With_Citation,7,4.0,67.97,Medium",
                    "100008,Arts,Junior,2.746,5.33,Copywriting/Drafting,Intermediate,3,False,18.45,2,Actively_Encouraged,1,2.965,85.09,Medium",
                    "100009,Business,Sophomore,3.42,2.0,Debugging/Troubleshooting,Beginner,2,True,2.87,1,Strict_Ban,5,3.396,55.71,Medium",
                    "100010,Business,Sophomore,3.046,19.99,Debugging/Troubleshooting,Intermediate,2,True,12.49,3,Strict_Ban,8,2.978,87.18,High",
                    "100011,STEM,Graduate,3.407,5.16,Summarizing_Reading,Advanced,3,False,11.43,5,Allowed_With_Citation,3,3.617,95.42,High",
                    "100012,Medical,Junior,2.627,3.62,Direct_Answer_Generation,Intermediate,3,False,8.05,3,Actively_Encouraged,3,2.699,72.41,Medium",
                    "100013,Arts,Senior,3.479,2.86,Copywriting/Drafting,Beginner,2,False,8.95,2,Actively_Encouraged,4,3.612,67.68,High",
                    "100014,STEM,Junior,3.225,8.95,Direct_Answer_Generation,Beginner,1,False,25.3,2,Allowed_With_Citation,3,3.935,64.47,Medium",
                    "100015,STEM,Freshman,3.202,1.22,Copywriting/Drafting,Beginner,1,False,16.52,2,Allowed_With_Citation,4,3.122,70.7,Low",
                    "100016,STEM,Senior,2.076,14.74,Debugging/Troubleshooting,Beginner,1,True,12.59,4,Allowed_With_Citation,4,2.228,70.66,Medium",
                    "100017,Humanities,Sophomore,2.931,2.08,Direct_Answer_Generation,Advanced,3,False,15.15,5,Strict_Ban,8,3.214,59.69,Medium",
                    "100018,Business,Senior,3.156,8.03,Direct_Answer_Generation,Advanced,4,False,10.7,4,Allowed_With_Citation,5,3.39,90.65,Medium",
                    "100019,Humanities,Junior,2.975,0.51,Summarizing_Reading,Beginner,1,False,10.84,1,Allowed_With_Citation,2,3.412,53.95,Medium"
                    )
            );
            writer.close();
            writer = new BufferedWriter(new FileWriter(tempFile2));
            writer.write(String.join(
                    "\n",
                    "Student_ID,Major_Category,Year_of_Study,Pre_Semester_GPA,Weekly_GenAI_Hours,Primary_Use_Case,Prompt_Engineering_Skill,Tool_Diversity,Paid_Subscription,Traditional_Study_Hours,Perceived_AI_Dependency,Institutional_Policy,Anxiety_Level_During_Exams,Post_Semester_GPA,Skill_Retention_Score,Burnout_Risk_Level",
                    "100312,STEM,Sophomore,3.695,11.05,Debugging/Troubleshooting,Intermediate,1,False,17.08,4,Allowed_With_Citation,5,4.0,84.26,Medium",
                    "100313,STEM,Senior,2.391,0.28,Debugging/Troubleshooting,Beginner,2,False,12.76,2,Allowed_With_Citation,5,2.564,86.21,Low",
                    "100314,Medical,Sophomore,3.795,2.26,Summarizing_Reading,Intermediate,2,False,25.64,1,Strict_Ban,1,4.0,68.26,Low",
                    "100315,Arts,Freshman,3.067,8.17,Debugging/Troubleshooting,Advanced,3,True,17.36,2,Actively_Encouraged,5,3.666,100.0,Low",
                    "100316,Business,Graduate,3.91,1.92,Ideation,Beginner,2,False,11.83,3,Actively_Encouraged,4,4.0,88.9,Medium",
                    "100317,Humanities,Freshman,3.162,15.07,Copywriting/Drafting,Advanced,4,True,13.03,3,Actively_Encouraged,1,3.432,95.56,Medium",
                    "100318,STEM,Freshman,2.808,4.48,Debugging/Troubleshooting,Advanced,4,False,19.21,2,Strict_Ban,6,3.352,83.04,Low",
                    "100319,STEM,Sophomore,2.338,4.23,Direct_Answer_Generation,Intermediate,1,False,14.77,4,Allowed_With_Citation,4,2.779,60.3,Medium",
                    "100320,STEM,Freshman,2.831,40.0,Debugging/Troubleshooting,Intermediate,1,False,11.65,7,Allowed_With_Citation,9,3.204,86.64,High",
                    "100321,Business,Freshman,2.714,1.01,Ideation,Intermediate,3,True,12.34,2,Strict_Ban,5,2.827,76.14,Medium"
                    )
            );

            writer.close();
            list1 = new StudentList(tempFile1.getPath());
            list2 = new StudentList(tempFile2.getPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterEach
    void tearDown() {
        tempFile1.delete();
        tempFile2.delete();
    }

    @Test
    void constructors() {
        assertDoesNotThrow(() -> {
            StudentList l = new StudentList(tempFile1.getPath());
        });
        assertDoesNotThrow(() -> {
            StudentList l = new StudentList();
        });
    }

    @Test
    void getNumStudents() {
        assertEquals(19, list1.getNumStudents());
        assertEquals(10, list2.getNumStudents());
    }

    @Test
    void getAveragePreSemesterGPA() {
        assertEquals(3.180, list1.getAveragePreSemesterGPA(), 0.001);
        assertEquals(3.071, list2.getAveragePreSemesterGPA(), 0.001);
    }

    @Test
    void getAveragePostSemesterGPA() {
        assertEquals(3.348, list1.getAveragePostSemesterGPA(), 0.001);
        assertEquals(3.382, list2.getAveragePostSemesterGPA(), 0.001);
    }

    @Test
    void getAverageGPAChange() {
        assertEquals(0.168, list1.getAverageGPAChange(), 0.001);
        assertEquals(0.311, list2.getAverageGPAChange(), 0.001);
    }

    @Test
    void getAverageSkillRetention() {
        assertEquals(73.72, list1.getAverageSkillRetention(), 0.01);
        assertEquals(82.93, list2.getAverageSkillRetention(), 0.01);
    }

    @Test
    void getListWithAIHours() {
        StudentList list1_under10AI = list1.getListWithAIHours(10, true);
        StudentList list2_over2AI = list2.getListWithAIHours(2, false);
        assertEquals(14, list1_under10AI.getNumStudents());
        assertEquals(7, list2_over2AI.getNumStudents());
    }

    @Test
    void getListWithStudyHours() {
        StudentList list1_under4study = list1.getListWithStudyHours(4, true);
        StudentList list2_over12study = list2.getListWithStudyHours(12, false);
        assertEquals(1, list1_under4study.getNumStudents());
        assertEquals(8, list2_over12study.getNumStudents());
    }
}