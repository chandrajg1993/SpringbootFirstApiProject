package com.gc.myspringproduct.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
	@Autowired
	private CourseInterface courseInterface;

	/*
	 * @RequestMapping("/Course") public List<Course> retrieveAllCourses() { return
	 * Arrays.asList(new Course(1, "Learn AWS", "in28Minutes"), new Course(2,
	 * "Learn Java", "Ajeet"), new Course(3, "Learn Kotlin", "Deep"), new Course(4,
	 * "Learn Flutter", "Ramesh"), new Course(5, "Learn ReactNatvie", "Deepak")); }
	 */

	@GetMapping("/Course")
	public List<Course> dataList() {
		return this.courseInterface.getCourse();
	}

	@GetMapping("/Course/{id}")
	public Course dataList(@PathVariable String id) {
		return this.courseInterface.getCourse(Long.parseLong(id));
	}

	@PostMapping(path = "Course", consumes = "application/json")
	public Course addNewCourse(@RequestBody Course course) {

		return this.courseInterface.addCourse(course);

	}

	@PutMapping("/Course")
	public Course updateData(@RequestBody Course course) {

		return this.courseInterface.updateCourse(course);

	}


	@DeleteMapping("/Course/{id}")
	public ResponseEntity<HttpStatus> deleteData(@PathVariable String id) {
		try {
			this.courseInterface.deteleCourse(Long.parseLong(id));
			return new ResponseEntity<>(HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

			// TODO: handle exception
		}


	}
}
