package mockito.business;

import mockito.service.CourseService;

import java.util.ArrayList;
import java.util.List;

// SUT - System (Method) under test
public class CourseBusiness {

    // CourseService is a depedency!!!
    private CourseService service;

    public CourseBusiness(CourseService service) {
        this.service = service;
    }

    public List<String> retriveCoursesRelatedToSpring(String student){

        var filteredCourses = new ArrayList<String>();
        if("Foo bar".equals(student)) return filteredCourses;
        var allCourses = service.retrieveCourses(student);

        for(String course : allCourses){
            if (course.contains("Spring")){
                filteredCourses.add(course);
            }
        }
        return filteredCourses;
    }
}
