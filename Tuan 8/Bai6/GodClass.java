package Bai6;

abstract class Person {
    private final String id;
    private final String name;

    protected Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    private final double gpa;

    public Student(String studentId, String name, double gpa) {
        super(studentId, name);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }
}

class TeachingAssistant extends Person {
    public TeachingAssistant(String id, String name) {
        super(id, name);
    }
}

class Course {
    private final String courseId;
    private final String courseName;
    private final int credits;

    public Course(String courseId, String courseName, int credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }
}

class GradeReport {
    private static final double ASSIGNMENT_WEIGHT = 0.2;
    private static final double MIDTERM_WEIGHT = 0.3;
    private static final double FINAL_WEIGHT = 0.5;

    private static final double EXCELLENT_THRESHOLD = 8.5;
    private static final double GOOD_THRESHOLD = 7.0;
    private static final double AVERAGE_THRESHOLD = 5.5;

    private final Student student;
    private final Course course;

    private final double midtermScore;
    private final double finalScore;
    private final double assignmentScore;

    public GradeReport(
            Student student,
            Course course,
            double midtermScore,
            double finalScore,
            double assignmentScore
    ) {
        this.student = student;
        this.course = course;
        this.midtermScore = midtermScore;
        this.finalScore = finalScore;
        this.assignmentScore = assignmentScore;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getMidtermScore() {
        return midtermScore;
    }

    public double getFinalScore() {
        return finalScore;
    }

    public double getAssignmentScore() {
        return assignmentScore;
    }

    public double calculateFinalGrade() {
        return assignmentScore * ASSIGNMENT_WEIGHT
                + midtermScore * MIDTERM_WEIGHT
                + finalScore * FINAL_WEIGHT;
    }

    public String getAcademicStatus() {
        double grade = calculateFinalGrade();

        if (grade >= EXCELLENT_THRESHOLD) {
            return "Giỏi";
        }

        if (grade >= GOOD_THRESHOLD) {
            return "Khá";
        }

        if (grade >= AVERAGE_THRESHOLD) {
            return "Trung bình";
        }

        return "Yếu";
    }
}

class TranscriptPrinter {
    public void printTranscript(GradeReport report) {
        Student student = report.getStudent();
        Course course = report.getCourse();

        System.out.println(
                "Sinh viên: " + student.getName()
                        + " (" + student.getId() + ")"
        );

        System.out.println(
                "Môn học: " + course.getCourseName()
                        + " (" + course.getCourseId() + ") - "
                        + course.getCredits() + " tín chỉ"
        );

        System.out.println(
                "Điểm GK: " + report.getMidtermScore()
                        + " | Điểm CK: " + report.getFinalScore()
                        + " | Điểm BT: " + report.getAssignmentScore()
        );

        System.out.printf(
                "Điểm tổng kết: %.1f - Học lực: %s%n",
                report.calculateFinalGrade(),
                report.getAcademicStatus()
        );
    }
}

public class GodClass {
    public static void main(String[] args) {
        Student student = new Student(
                "SV001", "Nguyễn Văn An", 3.2
        );

        Course course = new Course(
                "OOP", "Lập trình hướng đối tượng", 3
        );

        GradeReport report = new GradeReport(
                student, course, 8.0, 9.0, 9.0
        );

        TranscriptPrinter printer = new TranscriptPrinter();
        printer.printTranscript(report);
    }
}
