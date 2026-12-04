package mockito.business;

import mockito.service.CourseService;
import mockito.service.stubs.CourseServiceStub;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseBusinessStubTest {

    @Test
    void testCoursesRelatedToSpring_When_UsingAStub() {
        // given
        CourseService stubService = new CourseServiceStub();

        CourseBusiness business = new CourseBusiness(stubService);

        // when
        var filteredCourses = business.retriveCoursesRelatedToSpring("Leandro");

        // then

        assertEquals(4, filteredCourses.size());
    }
    @Test
    void testCoursesRelatedToSpring_When_UsingAFooBarStudent() {
        // given
        CourseService stubService = new CourseServiceStub();

        CourseBusiness business = new CourseBusiness(stubService);

        // when
        var filteredCourses = business.retriveCoursesRelatedToSpring("Foo bar");

        // then

        assertEquals(0, filteredCourses.size());
    }

}