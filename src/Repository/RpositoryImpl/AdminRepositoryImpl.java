//package Repository.RpositoryImpl;
//
//import Repository.AdminRepository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class AdminRepositoryImpl implements AdminRepository {
//    List<Admin> adminsList = new ArrayList<>();
//
//    public boolean saveAdmin(Admin admin){
//        return adminsList.add(admin);
//    }
//
//    public Admin fetchAdminByPhoneNumber(String adminPhoneNumber){
//        for(Admin admin : adminsList){
//            if(admin.getAdminPhoneNumber().equals(adminPhoneNumber)){
//                return admin;
//            }
//        }
//        return null;
//    }
//}
