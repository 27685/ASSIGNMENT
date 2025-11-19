package Q5;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

// -------------------- Entity --------------------
class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID must be > 0");
        this.id = id;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
    protected void touchUpdated() { this.updatedDate = LocalDate.now(); }
}

// -------------------- Institution --------------------
class Institution extends Entity {
    private String institutionName;
    private String code; // >= 3 chars
    private String address;

    public Institution(int id, String institutionName, String code, String address) {
        super(id);
        if (code == null || code.length() < 3) throw new IllegalArgumentException("Institution code must be ≥ 3 chars");
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    public String getInstitutionName() { return institutionName; }
    public String getCode() { return code; }
    public String getAddress() { return address; }
}

// -------------------- Department --------------------
class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, institutionName, code, address);
        if (departmentName == null || departmentName.isBlank()) throw new IllegalArgumentException("Department name required");
        if (departmentHead == null || departmentHead.isBlank()) throw new IllegalArgumentException("Department head required");
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentHead() { return departmentHead; }
}

// -------------------- Course --------------------
class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, institutionName, code, address, departmentName, departmentHead);
        if (courseName == null || courseName.isBlank()) throw new IllegalArgumentException("Course name required");
        if (courseCode == null || courseCode.isBlank()) throw new IllegalArgumentException("Course code required");
        if (credits <= 0) throw new IllegalArgumentException("Credits must be > 0");
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }
}

// -------------------- Instructor --------------------
class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone; // 10 digits

    public Instructor(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits);
        if (instructorName == null || instructorName.isBlank()) throw new IllegalArgumentException("Instructor name required");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
        if (phone == null || !phone.matches("\\d{10}")) throw new IllegalArgumentException("Phone must be 10 digits");
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }

    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}

// -------------------- Student --------------------
class Student extends Instructor {
    private String studentName;
    private String studentID; // unique-ish string
    private int age;

    public Student(int id, String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, String studentID, int age) {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone);
        if (studentName == null || studentName.isBlank()) throw new IllegalArgumentException("Student name required");
        if (studentID == null || studentID.isBlank()) throw new IllegalArgumentException("Student ID required");
        if (age <= 0) throw new IllegalArgumentException("Age must be > 0");
        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }

    public String getStudentName() { return studentName; }
    public String getStudentID() { return studentID; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return studentID + " - " + studentName + " (Age: " + age + ")";
    }
}

// -------------------- ClassSession --------------------
class ClassSession extends Student {
    private int sessionId;
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        int sessionId, LocalDate sessionDate, String topic) {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age);
        if (sessionDate == null) throw new IllegalArgumentException("Session date required");
        if (topic == null || topic.isBlank()) throw new IllegalArgumentException("Topic required");
        if (sessionId <= 0) throw new IllegalArgumentException("Session ID must be > 0");
        this.sessionId = sessionId;
        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public int getSessionId() { return sessionId; }
    public LocalDate getSessionDate() { return sessionDate; }
    public String getTopic() { return topic; }

    @Override
    public String toString() {
        return "Session " + sessionId + " - " + sessionDate + " : " + topic;
    }
}

// -------------------- AttendanceRecord --------------------
class AttendanceRecord extends ClassSession {
    private String recordId; // can be combination
    private String studentID;
    private int sessionID;
    private String status; // Present / Absent

    public AttendanceRecord(int id, String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            int sessionId, LocalDate sessionDate, String topic,
                            String recordId, String status) {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionId, sessionDate, topic);
        if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))
            throw new IllegalArgumentException("Status must be Present or Absent");
        this.recordId = recordId;
        this.studentID = studentID;
        this.sessionID = sessionId;
        this.status = capitalize(status);
    }

    private String capitalize(String s) {
        if (s == null) return s;
        return s.substring(0,1).toUpperCase() + s.substring(1).toLowerCase();
    }

    public String getRecordId() { return recordId; }
    public String getStudentID() { return studentID; }
    public int getSessionID() { return sessionID; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "Record[" + recordId + "] Student: " + studentID + " Session: " + sessionID + " Status: " + status;
    }
}

// -------------------- LeaveRequest --------------------
class LeaveRequest extends AttendanceRecord {
    private LocalDate requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        int sessionId, LocalDate sessionDate, String topic,
                        String recordId, String status,
                        LocalDate requestDate, String reason, boolean approved) {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionId, sessionDate, topic, recordId, status);
        if (reason == null || reason.isBlank()) throw new IllegalArgumentException("Reason required");
        if (requestDate == null) throw new IllegalArgumentException("Request date required");
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public LocalDate getRequestDate() { return requestDate; }
    public String getReason() { return reason; }
    public boolean isApproved() { return approved; }

    public void setApproved(boolean approved) { this.approved = approved; }

    @Override
    public String toString() {
        return "Leave[" + getRecordId() + "] Student: " + getStudentID() + " Date: " + requestDate + " Approved: " + approved;
    }
}

// -------------------- AttendanceSummary (final) --------------------
final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             int sessionId, LocalDate sessionDate, String topic,
                             String recordId, String status,
                             LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionId, sessionDate, topic,
                recordId, status, requestDate, reason, approved);
        if (reportDate == null) throw new IllegalArgumentException("Report date required");
        if (totalPresent < 0 || totalAbsent < 0) throw new IllegalArgumentException("Totals must be ≥ 0");
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public LocalDate getReportDate() { return reportDate; }
    public int getTotalPresent() { return totalPresent; }
    public int getTotalAbsent() { return totalAbsent; }

    /**
     * Generates a percentage summary:
     *             totalPresent
     * percent = ------------------ × 100
     *           totalSessions (present + absent)
     *
     * If total sessions is zero, returns 0.
     */
    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) return 0.0;
        return ( (double) totalPresent / totalSessions ) * 100.0;
    }
}

// -------------------- APP (Menu-driven) --------------------
public class AttendanceApp {
    private static final Scanner sc = new Scanner(System.in);

    // Storage structures
    private static final Map<String, Student> students = new LinkedHashMap<>(); // key: studentID
    private static final Map<Integer, ClassSessionSimple> sessions = new LinkedHashMap<>(); // key: sessionId
    private static final List<AttendanceRecordSimple> records = new ArrayList<>();
    private static final List<LeaveRequestSimple> leaves = new ArrayList<>();

    // Minimal simple wrappers to avoid repeatedly constructing deep inheritance for storage
    // These are used in the app layer; the classes above satisfy the required OOP design.
    static class ClassSessionSimple {
        int sessionId;
        LocalDate date;
        String topic;
        public ClassSessionSimple(int sessionId, LocalDate date, String topic) {
            this.sessionId = sessionId; this.date = date; this.topic = topic;
        }
        public String toString() { return "Session " + sessionId + ": " + date + " - " + topic; }
    }

    static class AttendanceRecordSimple {
        String recordId;
        String studentID;
        int sessionID;
        String status; // Present/Absent
        public AttendanceRecordSimple(String recordId, String studentID, int sessionID, String status) {
            this.recordId = recordId; this.studentID = studentID; this.sessionID = sessionID; this.status = status;
        }
        public String toString() { return "[" + recordId + "] " + studentID + " - S" + sessionID + " : " + status; }
    }

    static class LeaveRequestSimple {
        String requestId;
        String studentID;
        int sessionID;
        LocalDate requestDate;
        String reason;
        boolean approved;
        public LeaveRequestSimple(String requestId, String studentID, int sessionID, LocalDate requestDate, String reason, boolean approved) {
            this.requestId = requestId; this.studentID = studentID; this.sessionID = sessionID; this.requestDate = requestDate; this.reason = reason; this.approved = approved;
        }
        public String toString() { return "[" + requestId + "] " + studentID + " for session " + sessionID + " on " + requestDate + " Approved:" + approved; }
    }

    // Seeded institution/course/instructor defaults (used when creating Student objects)
    private static final String DEFAULT_INSTITUTION = "My Institute";
    private static final String DEFAULT_INST_CODE = "MIN";
    private static final String DEFAULT_ADDRESS = "Main Campus";
    private static final String DEFAULT_DEPT = "Computer Science";
    private static final String DEFAULT_HEAD = "Dr. Head";
    private static final String DEFAULT_COURSE = "Data Structures";
    private static final String DEFAULT_COURSE_CODE = "CS201";
    private static final int DEFAULT_CREDITS = 3;
    private static final String DEFAULT_INSTRUCTOR = "Prof. Smith";
    private static final String DEFAULT_INSTRUCTOR_EMAIL = "smith@inst.edu";
    private static final String DEFAULT_INSTRUCTOR_PHONE = "0780000001";

    // Counters for IDs
    private static int sessionCounter = 0;
    private static int attendanceCounter = 0;
    private static int leaveCounter = 0;
    private static int studentAutoId = 1;

    public static void main(String[] args) {
        System.out.println("27685" + "=== Attendance Management System (Menu-Driven) ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> addStudent();
                case "2" -> viewStudents();
                case "3" -> addSession();
                case "4" -> viewSessions();
                case "5" -> markAttendance();
                case "6" -> requestLeave();
                case "7" -> approveLeaves();
                case "8" -> generateClassSummary();
                case "9" -> generateStudentSummary();
                case "10" -> viewAttendanceRecords();
                case "11" -> viewLeaveRequests();
                case "0" -> { System.out.println("27685" + "Exiting... Goodbye!"); running = false; }
                default -> System.out.println("27685" + "Invalid choice — try again.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("27685" + "\nMenu:");
        System.out.println("27685" + "1. Add Student");
        System.out.println("27685" + "2. View Students");
        System.out.println("27685" + "3. Add Class Session");
        System.out.println("27685" + "4. View Sessions");
        System.out.println("27685" + "5. Mark Attendance (for a session)");
        System.out.println("27685" + "6. Request Leave (student)");
        System.out.println("27685" + "7. Approve/Reject Leave Requests");
        System.out.println("27685" + "8. Generate Class Attendance Summary");
        System.out.println("27685" + "9. Generate Individual Student Summary");
        System.out.println("27685" + "10. View Attendance Records");
        System.out.println("27685" + "11. View Leave Requests");
        System.out.println("27685" + "0. Exit");
        System.out.print("27685" + "Choose: ");
    }

    // ---------- Student management ----------
    private static void addStudent() {
        try {
            System.out.print("Student name: ");
            String name = sc.nextLine().trim();
            System.out.print("Student ID (unique): ");
            String sid = sc.nextLine().trim();
            System.out.print("Age: ");
            int age = Integer.parseInt(sc.nextLine().trim());

            if (students.containsKey(sid)) {
                System.out.println("27685" + "Student ID already exists. Use a unique ID.");
                return;
            }

            // Build Student object using defaults for upstream classes
            Student s = new Student(studentAutoId++, DEFAULT_INSTITUTION, DEFAULT_INST_CODE, DEFAULT_ADDRESS,
                    DEFAULT_DEPT, DEFAULT_HEAD, DEFAULT_COURSE, DEFAULT_COURSE_CODE, DEFAULT_CREDITS,
                    DEFAULT_INSTRUCTOR, DEFAULT_INSTRUCTOR_EMAIL, DEFAULT_INSTRUCTOR_PHONE,
                    name, sid, age);

            students.put(sid, s);
            System.out.println("27685" + "Added: " + s);
        } catch (NumberFormatException nfe) {
            System.out.println("27685" + "Invalid number input. Student not added.");
        } catch (IllegalArgumentException iae) {
            System.out.println("27685" + "Validation error: " + iae.getMessage());
        }
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("27685" + "No students registered.");
            return;
        }
        System.out.println("27685" + "Registered Students:");
        students.values().forEach(s -> System.out.println("27685" + " - " + s));
    }

    // ---------- Session management ----------
    private static void addSession() {
        try {
            System.out.print("Session date (YYYY-MM-DD): ");
            String dateStr = sc.nextLine().trim();
            LocalDate date = LocalDate.parse(dateStr);
            System.out.print("Topic: ");
            String topic = sc.nextLine().trim();
            sessionCounter++;
            sessions.put(sessionCounter, new ClassSessionSimple(sessionCounter, date, topic));
            System.out.println("27685" + "Session added: " + sessions.get(sessionCounter));
        } catch (DateTimeParseException dtpe) {
            System.out.println("27685" + "Invalid date format. Use YYYY-MM-DD.");
        } catch (IllegalArgumentException iae) {
            System.out.println("27685" + "Error: " + iae.getMessage());
        }
    }

    private static void viewSessions() {
        if (sessions.isEmpty()) {
            System.out.println("27685" + "No sessions created.");
            return;
        }
        System.out.println("27685" + "Class Sessions:");
        sessions.values().forEach(s -> System.out.println("27685" + " - " + s));
    }

    // ---------- Attendance ----------
    private static void markAttendance() {
        if (sessions.isEmpty()) {
            System.out.println("27685" + "No sessions exist. Create a session first.");
            return;
        }
        if (students.isEmpty()) {
            System.out.println("27685" + "No students registered. Add students first.");
            return;
        }

        System.out.println("27685" + "Available sessions:");
        sessions.forEach((k,v) -> System.out.println("27685" + k + ": " + v));
        System.out.print("Enter session ID to mark attendance for: ");
        try {
            int sid = Integer.parseInt(sc.nextLine().trim());
            ClassSessionSimple sess = sessions.get(sid);
            if (sess == null) { System.out.println("27685" + "Session not found."); return; }

            // For each student ask status
            System.out.println("27685" + "Marking attendance for " + sess);
            for (String studentID : students.keySet()) {
                System.out.print("Status for " + studentID + " (P=Present / A=Absent) [default P]: ");
                String in = sc.nextLine().trim();
                String status;
                if (in.isEmpty() || in.equalsIgnoreCase("P")) status = "Present";
                else if (in.equalsIgnoreCase("A")) status = "Absent";
                else { System.out.println("27685" + "Invalid input, defaulting to Absent."); status = "Absent"; }

                // create record
                attendanceCounter++;
                String recId = "R" + attendanceCounter;
                AttendanceRecordSimple rec = new AttendanceRecordSimple(recId, studentID, sid, status);
                records.add(rec);
            }
            System.out.println("27685" + "Attendance recorded for session " + sid);
        } catch (NumberFormatException nfe) {
            System.out.println("27685" + "Invalid session id.");
        }
    }

    // ---------- Leave requests ----------
    private static void requestLeave() {
        if (students.isEmpty()) { System.out.println("27685" + "No students registered."); return; }
        if (sessions.isEmpty()) { System.out.println("27685" + "No sessions exist."); return; }

        System.out.print("Student ID requesting leave: ");
        String sid = sc.nextLine().trim();
        if (!students.containsKey(sid)) { System.out.println("27685" + "Unknown student ID."); return; }

        System.out.print("Session ID for which leave is requested: ");
        int sessId;
        try {
            sessId = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException nfe) { System.out.println("27685" + "Invalid session id."); return; }
        if (!sessions.containsKey(sessId)) { System.out.println("27685" + "Session not found."); return; }

        System.out.print("Request date (YYYY-MM-DD) [default today]: ");
        String rd = sc.nextLine().trim();
        LocalDate requestDate = rd.isBlank() ? LocalDate.now() : LocalDate.parse(rd);

        System.out.print("Reason: ");
        String reason = sc.nextLine().trim();
        if (reason.isBlank()) { System.out.println("27685" + "Reason required."); return; }

        leaveCounter++;
        String reqId = "L" + leaveCounter;
        LeaveRequestSimple lr = new LeaveRequestSimple(reqId, sid, sessId, requestDate, reason, false);
        leaves.add(lr);
        System.out.println("27685" + "Leave requested: " + lr);
    }

    private static void approveLeaves() {
        if (leaves.isEmpty()) { System.out.println("27685" + "No leave requests."); return; }
        System.out.println("27685" + "Pending leave requests:");
        for (int i = 0; i < leaves.size(); i++) {
            LeaveRequestSimple lr = leaves.get(i);
            System.out.println("27685" + i + ": " + lr);
        }

        System.out.print("Select index to approve/reject (or 'q' to quit): ");
        String in = sc.nextLine().trim();
        if (in.equalsIgnoreCase("q")) return;
        try {
            int idx = Integer.parseInt(in);
            if (idx < 0 || idx >= leaves.size()) { System.out.println("27685" + "Invalid index."); return; }
            LeaveRequestSimple lr = leaves.get(idx);
            System.out.println("27685" + "1. Approve  2. Reject  3. Skip");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            if (choice.equals("1")) { lr.approved = true; System.out.println("27685" + "Approved."); }
            else if (choice.equals("2")) { lr.approved = false; System.out.println("27685" + "Rejected."); }
            else System.out.println("27685" + "Skipped.");
        } catch (NumberFormatException nfe) { System.out.println("27685" + "Invalid input."); }
    }

    // ---------- Summaries ----------
    private static void generateClassSummary() {
        if (records.isEmpty()) { System.out.println("27685" + "No attendance records to summarize."); return; }
        // For each session compute present/absent
        Map<Integer, Integer> presentCount = new HashMap<>();
        Map<Integer, Integer> absentCount = new HashMap<>();

        for (AttendanceRecordSimple r : records) {
            presentCount.putIfAbsent(r.sessionID, 0);
            absentCount.putIfAbsent(r.sessionID, 0);
            if (r.status.equalsIgnoreCase("Present")) presentCount.put(r.sessionID, presentCount.get(r.sessionID) + 1);
            else absentCount.put(r.sessionID, absentCount.get(r.sessionID) + 1);
        }

        System.out.println("27685" + "\nClass Attendance Summary by Session:");
        for (Integer sid : sessions.keySet()) {
            int p = presentCount.getOrDefault(sid, 0);
            int a = absentCount.getOrDefault(sid, 0);
            int total = p + a;
            double percent = (total == 0) ? 0.0 : ((double) p / total) * 100.0;
            System.out.printf("27685" + " " + "Session %d (%s): Present=%d Absent=%d Attendance=%.2f%%\n",
                    sid, sessions.get(sid).date, p, a, percent);
        }

        // Overall class totals
        int sumPresent = presentCount.values().stream().mapToInt(Integer::intValue).sum();
        int sumAbsent = absentCount.values().stream().mapToInt(Integer::intValue).sum();
        int totalSessions = sessions.size();
        int totalPossible = students.size() * totalSessions;
        System.out.println("27685" + " " + "\nOVERALL:");
        System.out.println("27685" + " " + "Total students: " + students.size());
        System.out.println("27685" + " " + "Sessions held: " + totalSessions);
        System.out.println("27685" + " " + "Total Present (all sessions): " + sumPresent);
        System.out.println("27685" + " " + "Total Absent (all sessions): " + sumAbsent);
        double overallPercent = (totalPossible == 0) ? 0.0 : ((double) sumPresent / totalPossible) * 100.0;
        System.out.printf("27685" + " " + "Overall Attendance Percentage: %.2f%%\n", overallPercent);
    }

    private static void generateStudentSummary() {
        if (records.isEmpty()) { System.out.println("27685" + " " + "No attendance records."); return; }
        System.out.print("Enter student ID to summarize: ");
        String sid = sc.nextLine().trim();
        if (!students.containsKey(sid)) { System.out.println("27685" + " " + "Student not found."); return; }

        int present = 0, absent = 0;
        Set<Integer> sessionsAttended = new HashSet<>();
        for (AttendanceRecordSimple r : records) {
            if (r.studentID.equals(sid)) {
                sessionsAttended.add(r.sessionID);
                if (r.status.equalsIgnoreCase("Present")) present++;
                else absent++;
            }
        }

        // Consider leave-approved sessions as excused (not counted as absent)
        int excused = 0;
        for (LeaveRequestSimple lr : leaves) {
            if (lr.studentID.equals(sid) && lr.approved) excused++;
        }

        int countedSessions = present + absent;
        int totalSessions = sessions.size();

        System.out.println("27685" +" " + "\nAttendance Summary for " + sid + ": " + students.get(sid).getStudentName());
        System.out.println("27685" + " " + "Total Sessions (course): " + totalSessions);
        System.out.println("27685" + " " + "Records found: " + countedSessions);
        System.out.println("27685" + " " + "Present: " + present);
        System.out.println("27685" + " " + "Absent: " + absent);
        System.out.println("27685" + " " + "Excused (approved leaves): " + excused);

        // Compute percent: using counted sessions (present+absent). You may decide to exclude excused:
        int effectiveSessions = countedSessions; // leave requests are not part of counted records here
        double percent = (effectiveSessions == 0) ? 0.0 : ((double) present / effectiveSessions) * 100.0;
        System.out.printf("27685" + " " + "Attendance (present / recorded sessions): %.2f%%\n", percent);

        // Also show presence across all sessions (treat missing records as absent unless excused)
        int missingRecords = totalSessions - countedSessions;
        int adjustedAbsent = absent + Math.max(0, missingRecords - excused);
        int adjustedTotal = present + adjustedAbsent;
        double adjustedPercent = (adjustedTotal == 0) ? 0.0 : ((double) present / adjustedTotal) * 100.0;
        System.out.printf("27685" + " " + "Adjusted Attendance (accounting missing records/excused): %.2f%%\n", adjustedPercent);
    }

    // ---------- View records / leaves ----------
    private static void viewAttendanceRecords() {
        if (records.isEmpty()) { System.out.println("27685" + " " + "No attendance records."); return; }
        System.out.println("27685" + " " + "Attendance Records:");
        records.forEach(r -> System.out.println("27685" + " " + " - " + r));
    }

    private static void viewLeaveRequests() {
        if (leaves.isEmpty()) { System.out.println("27685" + " " + "No leave requests."); return; }
        System.out.println("27685" + " " + "All leave requests:");
        leaves.forEach(l -> System.out.println("27685" + " " + "   - " + l));
    }
}
