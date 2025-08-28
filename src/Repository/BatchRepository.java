//package Repository;
//
//import java.util.List;
//
//public interface BatchRepository {
//
//    boolean saveBatch(Batch batch);
//
//    Batch fetchBatch(String batchName);
//
//    List<Batch> fetchBatchList();
//
//    boolean isBatchExistsOrNot(String batchName);
//
//    boolean saveQuestion(String batchName , String question);
//
//    boolean isQuestionExsistOrNot(int questionNumber);
//
//    boolean editQuestion(String batchName, int questionNumber, String editedQuestion);
//
//    boolean deleteQuestion(String batchName, int questionNumber);
//
//    List<Feedback> getBatchFeedbackList(String batchName);
//
//    Feedback getFeedbackTemplate(String batchName);
//
//    boolean submitFeedback(String batchName, Feedback studentFeedback);
//
//
//
//
//
//}
