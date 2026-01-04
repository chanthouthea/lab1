package com.chanthou.register
import java.util.Scanner

val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>()
val scanner = Scanner(System.`in`)

fun main() {
    while (true) {
        println("Hello, Kotlin!")
        showMenu()
        print("Enter choice (1-7): ")
        when (scanner.nextLine()) {
            "1" -> registerStudent()
            "2" -> createCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7" -> {
                println("Goodbye!")
                return
            }
            else -> println("Invalid option. Try again.")
        }
    }
}

fun registerStudent() {
    println("---------- NEW STUDENT REGISTRATION ----------")
    print("Enter Student ID: ")
    val id = scanner.nextLine()
    print("Enter Student Name: ")
    val name = scanner.nextLine()
    print("Enter Email (optional): ")
    val emailInput = scanner.nextLine().ifBlank { null }
    print("Enter Major: ")
    val major = scanner.nextLine()

    students.add(Student(id, name, emailInput, major))
    println("Student $name registered successfully!")
}

fun createCourse() {
    println("---------- NEW COURSE CREATION ----------")
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()
    print("Enter Course Name: ")
    val courseName = scanner.nextLine()
    print("Enter Credits: ")
    val credits = scanner.nextLine().toInt()

    courses.add(Course(courseId, courseName, credits))
    println("Course $courseName created successfully!")
}

fun enrollStudentInCourse() {
    println("---------- ENROLL STUDENT IN COURSE ----------")
    print("Enter Student ID: ")
    val studentId = scanner.nextLine()
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()

    // Check if the student exists
    if (students.none { it.id == studentId }) {
        println("Student ID not found.")
        return
    }

    // Check if the course exists
    if (courses.none { it.courseId == courseId }) {
        println("Course ID not found.")
        return
    }

    // Enroll the student
    enrollments.add(Enrollment(studentId, courseId))
    println("Student with ID $studentId enrolled in course $courseId successfully!")
}

fun viewCourseStudents() {
    println("---------- VIEW STUDENTS IN A COURSE ----------")
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()

    val enrolledStudents = enrollments.filter { it.courseId == courseId }
    if (enrolledStudents.isEmpty()) {
        println("No students enrolled in course $courseId.")
        return
    }

    println("Students enrolled in course $courseId:")
    for (enrollment in enrolledStudents) {
        val student = students.find { it.id == enrollment.studentId }
        println("- ${student?.name} (ID: ${student?.id})")
    }
}

fun viewAllStudents() {
    println("---------- ALL STUDENTS ----------")
    if (students.isEmpty()) {
        println("No students registered.")
        return
    }

    for (student in students) {
        println("- ${student.name} (ID: ${student.id}, Email: ${student.email ?: "N/A"}, Major: ${student.major})")
    }
}

fun viewAllCourses() {
    println("---------- ALL COURSES ----------")
    if (courses.isEmpty()) {
        println("No courses available.")
        return
    }

    for (course in courses) {
        println("- ${course.courseName} (ID: ${course.courseId}, Credits: ${course.credits})")
    }
}

fun showMenu() {
    println("\n=== Student Course Registration System ===")
    println("1. Register New Student")
    println("2. Create New Course")
    println("3. Enroll Student in Course")
    println("4. View Students in a Course")
    println("5. View All Students")
    println("6. View All Courses")
    println("7. Exit")
}