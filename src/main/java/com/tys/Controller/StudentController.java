package com.tys.Controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tys.dto.StudentDTO;
import com.tys.entity.Course;
import com.tys.entity.Student;
import com.tys.entity.User;
import com.tys.repo.CourseRepo;
import com.tys.repo.StudentRepo;
import com.tys.repo.UserRepo;
import com.tys.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class StudentController {

	private final UserRepo userRepo;

	private final StudentRepo studentRepo;

	private final CourseRepo courseRepo;

	private final UserService userService;

	@GetMapping("/add-student")
	public String addStudentPage(Model model, Principal principal) {

		Integer uid = userService.getUid(principal);

		List<Course> courses = courseRepo.findByUserUid(uid);

		model.addAttribute("student", new StudentDTO());
		model.addAttribute("courses", courses);

		return "add-student";
	}

	@PostMapping("/add-student")
	public String saveStudent(@ModelAttribute("student") StudentDTO dto, Principal principal) {

		Optional<User> opt = userRepo.findByEmail(principal.getName());

		if (opt.isEmpty()) {
			return "redirect:/login?msg=Please Login Again!!";
		}

		List<Course> selectedCourses = courseRepo.findAllById(dto.getCourseIds());

		Student student = new Student();
		student.setName(dto.getName());
		student.setEmail(dto.getEmail());
		student.setCourses(selectedCourses);
		student.setUser(opt.get());

		studentRepo.save(student);

		return "redirect:/dashboard?msg=Student added successfully!!";
	}

	@GetMapping("/view-students")
	public String viewStudentPage(Principal principal, Model model) {

		Integer uid = userService.getUid(principal);

		List<Student> students = studentRepo.findByUserUid(uid);

		model.addAttribute("students", students);

		return "view-students";
	}
	
		
	@GetMapping("/edit-student")
	public String editStudent(@RequestParam Integer sid, Model model) {

	    Student student = studentRepo.findById(sid)
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    List<Course> allCourses = courseRepo.findAll();

	    List<Integer> selectedCourses = student.getCourses()
	            .stream()
	            .map(Course::getId)
	            .toList();

	    model.addAttribute("student", student);
	    model.addAttribute("allCourses", allCourses);
	    model.addAttribute("selectedCourses", selectedCourses);

	    return "edit-student";
	}
	
	@PostMapping("/edit-student")
	public String updateStudent(
	        @RequestParam Integer id,
	        @RequestParam String name,
	        @RequestParam String email,
	        @RequestParam(required = false) List<Integer> courseIds
	) {

	    Student student = studentRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    student.setName(name);
	    student.setEmail(email);

	    if (courseIds == null) {
	        courseIds = new ArrayList<>();
	    }

	    List<Course> courses = courseRepo.findAllById(courseIds);

	    student.setCourses(courses);

	    studentRepo.save(student);

	    return "redirect:/dashboard?msg=Student updated successfully!";
	}
	
	@GetMapping("/delete-student")
	public String deleteStudent(@RequestParam("sid") Integer sid) {

	    Student student = studentRepo.findById(sid)
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    List<Course> courses = student.getCourses();

	    for (Course course : courses) {
	        course.getStudents().remove(student);
	        courseRepo.save(course);
	    }

	    studentRepo.delete(student);

	    return "redirect:/dashboard?msg=Student deleted successfully!";
	}
}
