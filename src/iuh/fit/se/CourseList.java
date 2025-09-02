package iuh.fit.se;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CourseList {
    private ArrayList<Course> courses;

    public CourseList() {
        courses = new ArrayList<>();
    }

    public boolean addCourse(Course course) {
        if (existsCourse(course.getId())) {
            System.out.println("Khóa học với mã " + course.getId() + " đã tồn tại!");
            return false;
        }
        courses.add(course);
        return true;
    }

    public boolean existsCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id))
                return true;
        }
        return false;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public boolean removeCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                courses.remove(c);
                return true;
            }
        }
        System.out.println("Không tìm thấy khóa học với mã " + id);
        return false;
    }

    public Course findCourseById(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id))
                return c;
        }
        return null;
    }

    public ArrayList<Course> findCoursesByTitle(String keyword) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                result.add(c);
        }
        return result.isEmpty() ? null : result;
    }

    public ArrayList<Course> findCoursesByDepartment(String department) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDepartment().equalsIgnoreCase(department))
                result.add(c);
        }
        return result.isEmpty() ? null : result;
    }

    public ArrayList<Course> sortCoursesByTitle() {
        ArrayList<Course> sortedList = new ArrayList<>(courses);
        Collections.sort(sortedList, Comparator.comparing(Course::getTitle));
        return sortedList;
    }

    public Course findCourseWithMaxCredit() {
        if (courses.isEmpty())
            return null;

        Course maxCourse = courses.get(0);
        for (Course c : courses) {
            if (c.getCredit() > maxCourse.getCredit())
                maxCourse = c;
        }
        return maxCourse;
    }

    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty())
            return null;

        java.util.HashMap<String, Integer> deptCount = new java.util.HashMap<>();
        for (Course c : courses) {
            deptCount.put(c.getDepartment(), deptCount.getOrDefault(c.getDepartment(), 0) + 1);
        }

        String maxDept = null;
        int maxCount = 0;
        for (String dept : deptCount.keySet()) {
            if (deptCount.get(dept) > maxCount) {
                maxCount = deptCount.get(dept);
                maxDept = dept;
            }
        }
        return maxDept;
    }
}

