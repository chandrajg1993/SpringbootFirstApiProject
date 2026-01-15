package com.gc.myspringproduct.course;

import java.util.List;

public interface CourseInterface {

	public List<Course> getCourse();

	public Course getCourse(long id);

	public Course addCourse(Course course);

	public Course updateCourse(Course course);

	public void deteleCourse(long id);

}
