//package Repository.RpositoryImpl;
//
//import Repository.StudentRepository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class StudentRepositoryImpl implements StudentRepository {
//    private List<Student> studentList = new ArrayList<>();
//
//    private List<Feedback> feedbackList = new ArrayList<>();
//
//    @Override
//    public boolean saveUser(Student student){ // for save user in list
//        return studentList.add(student);
//    }
//
//    @Override
//    public Student fetchStudentByPhoneNumber(String studentPhoneNumber){
//        for(Student student : studentList){
//            if(student.getStudentPhoneNumber().equals(studentPhoneNumber)){
//                return student;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public boolean isStudent(String studentPhoneNumber){
//        for(Student student : studentList){
//            if(student.getStudentPhoneNumber().equals(studentPhoneNumber)){
//                return true;
//            }
//        }
//        return false;
//    }
//
//    @Override
//    public List<Student> getStudentList(){
//        return studentList;
//    }
//
//    @Override
//    public List<Student> getStudentFeedbackList(String studentPhoneNumber) {
//        for(Feedback feedbacks : feedbackList){
//            if(feedbacks.getStudentPhoneNumber().equals(studentPhoneNumber)){
//                return feedbackList;
//            }
//        }
//        return null;
//    }
//}
////TODO add method , getStudent , getStudentList
