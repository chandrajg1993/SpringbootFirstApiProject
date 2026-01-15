package com.gc.myspringproduct.course;

public class Course {
private int id ;
private String courseName;
private String author;
public String getCourseName() {
	return courseName;
}
public void setCourseName(String courseName) {
	this.courseName = courseName;
}
public Course(int id, String courseName, String author) {
	super();
	this.id = id;
	this.courseName = courseName;
	this.author = author;
}
@Override
public String toString() {
	return "Course [id=" + id + ", courseName=" + courseName + ", author=" + author + "]";
}
public String getAuthor() {
	return author;
}
public void setAuthor(String author) {
	this.author = author;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}



}
