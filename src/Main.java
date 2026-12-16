public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 2601, "Big Data");
        s1.updateGPA(3.5);
        s1.addCredits(20);

        Student s2 = new Student("Aisha", 2602, "Software Engineering");
        s2.updateGPA(3.7);
        s2.addCredits(10);

        Student s3 = new Student("Dias", 2603, "Big Data");
        s3.updateGPA(3.9);
        s3.addCredits(25);

        Student s4 = new Student("Madina", 2604, "Cybersecurity");
        s4.updateGPA(3.2);
        s4.addCredits(15);

        Student s5 = new Student("Timur", 2605, "Big Data");
        s5.updateGPA(3.6);
        s5.addCredits(20);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

        Course course = new Course("OOP", "Amilbek N.", 2);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);

        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest Credit Student: " + course.highestCreditStudent());
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }
}