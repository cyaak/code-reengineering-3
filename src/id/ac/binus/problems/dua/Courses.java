package id.ac.binus.problems.dua;

/*
 * 
 * Smell code			: duplicate abstraction
 * potential cause(s)	:isinya sama dengan course data
 * solution(s)			:hapus class
 * 
 * smell code 			: unnecessary abstraction
 * reason 				: class courseData tidak berguna
 * solustion			: hapus class courseData
 * 
 * smell code			: 
 * 
 */

public class Courses {
	private String courseId;
	private String courseName;
	private String courseCredit;
	
	private CourseData couserData;
	public String getCourseId() { 
		return couserData.courseId;
	}
	public void setCourseId(String courseId) {
		this.couserData.courseId = courseId;
	}
	public String getCourseName() {
		return couserData.courseName;
	}
	public void setCourseName(String courseName) {
		this.couserData.courseName = courseName;
	}
	public String getCourseCredit() {
		return couserData.courseCredit;
	}
	public void setCourseCredit(String courseCredit) {
		this.couserData.courseCredit = courseCredit;
	}
}
