package com.educate.ComputerCourses.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    String courseId;
    int courseDurationHrs;
    String courseName;
    String traineeName;

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCourseDurationHrs() {
        return courseDurationHrs;
    }

    public void setCourseDurationHrs(int courseDurationHrs) {
        this.courseDurationHrs = courseDurationHrs;
    }

    public String getTraineeName() {
        return traineeName;
    }

    public void setTraineeName(String traineeName) {
        this.traineeName = traineeName;
    }

    public Course(String courseId, String courseName, int courseDurationHrs, String traineeName) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseDurationHrs = courseDurationHrs;
        this.traineeName = traineeName;
    }
    public Course(){

    }
}
