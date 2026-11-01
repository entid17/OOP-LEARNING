package Bai9;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GradeClassifierTest {

    @ParameterizedTest
    @CsvSource({
            "3.0, Yếu",
            "6.0, Trung bình",
            "7.0, Khá",
            "9.0, Giỏi"
    })
    void testEquivalenceClasses(double gpa, String expected) {
        assertEquals(expected, GradeClassifier.classifyGrade(gpa));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, 11.0})
    void testInvalidEquivalenceClasses(double gpa) {
        assertThrows(
                IllegalArgumentException.class,
                () -> GradeClassifier.classifyGrade(gpa)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "0.0, Yếu",
            "0.1, Yếu",
            "4.9, Yếu",
            "5.0, Trung bình",
            "5.1, Trung bình",
            "6.4, Trung bình",
            "6.5, Khá",
            "6.6, Khá",
            "7.9, Khá",
            "8.0, Giỏi",
            "8.1, Giỏi",
            "9.9, Giỏi",
            "10.0, Giỏi"
    })
    void testValidBoundaries(double gpa, String expected) {
        assertEquals(expected, GradeClassifier.classifyGrade(gpa));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.1, 10.1})
    void testInvalidBoundariesAndMessages(double gpa) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> GradeClassifier.classifyGrade(gpa)
        );

        assertEquals(
                "GPA không hợp lệ: " + gpa,
                exception.getMessage()
        );
    }
}
