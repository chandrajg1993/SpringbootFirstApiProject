package com.gc.myspringproduct.course;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class CourseListData implements CourseInterface {
	List<Course> data;

	public CourseListData() {

		data = new ArrayList<>();

		data.add(new Course(1, "Learn AWS", "in28Minutes"));
		data.add(new Course(2, "Learn Java", "Ajeet"));
		data.add(new Course(3, "Learn Kotlin", "Deep"));
		data.add(new Course(4, "Learn Flutter", "Ramesh"));
		data.add(new Course(5, "Learn ReactNatvie", "Deepak"));
	}

	@Override
	public List<Course> getCourse() {
		// TODO Auto-generated method stub
		return data;
	}

	@Override
	public Course getCourse(long id) {
		Course c = null;
		for (Course course : data) {
			if (course.getId() == id) {
				c = course;
				break;

			}
		}

		// TODO Auto-generated method stub
		return c;
	}

	@Override
	public Course addCourse(Course course) {

		data.add(course);
		// TODO Auto-generated method stub
		return course;
	}

	@Override
	public Course updateCourse(Course course) {

		data.forEach(e -> {
			if (e.getId() == course.getId()) {
				e.setCourseName(course.getCourseName());
				e.setAuthor(course.getAuthor());

			}

		});

		// TODO Auto-generated method stub
		return course;
	}

	@Override
	public void deteleCourse(long id) {
		data = this.data.stream().filter(e -> e.getId() != id).collect(Collectors.toList());
	}

}
