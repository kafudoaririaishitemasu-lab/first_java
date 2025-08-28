//package Repository.RpositoryImpl;
//
//import Repository.BatchRepository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class BatchRepositoryImpl implements BatchRepository {
//
//    private List<Batch> batchList = new ArrayList<>();
//
//    @Override
//    public boolean saveBatch(Batch batch) {
//        return batchList.add(batch);
//    }
//
//    @Override
//    public Batch fetchBatch(String batchName) {
//        for(Batch batch : batchList){
//            if(batch.getBatchName().equals(batchName)){
//                return batch;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public List<Batch> fetchBatchList() {
//        return batchList;
//    }
//
//    @Override
//    public boolean isBatchExistsOrNot(String batchName) {
//        for(Batch batch : batchList){
//            if(batch.getBatchName().equals(batchName)){
//                return true;
//            }
//        }
//        return false;
//    }
//
//    //        TODO not complete
//    @Override
//    public boolean saveQuestion(String batchName, String question) {
//        fetchBatch(batchName).getFeedbackTemplate
//        return false;
//    }
//
//    //        TODO not complete
//    @Override
//    public boolean isQuestionExsistOrNot(int questionNumber) {
//        return false;
//    }
//
//    //        TODO not complete
//    @Override
//    public boolean editQuestion(String batchName, int questionNumber, String editedQuestion) {
//        return false;
//    }
//
//    //        TODO not complete
//    @Override
//    public boolean deleteQuestion(String batchName, int questionNumber) {
//        return false;
//    }
//
//    //        TODO not complete
//    @Override
//    public List<Feedback> getBatchFeedbackList(String batchName) {
//        return null;
//    }
//
//    //        TODO not complete
//    @Override
//    public Feedback getFeedbackTemplate(String batchName) {
//        return null;
//    }
//
//    //        TODO not complete
//    @Override
//    public boolean submitFeedback(String batchName, Feedback studentFeedback) {
//        return false;
//    }
//}
//
//
////TODO:
//   // check both admin and student exist while sigup
//
//    //add option to show feedback template of a batch
//
