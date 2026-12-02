import database.DatabaseInitializer;
import model.Complaint;
import repository.ComplaintRepository;

import java.util.List;

public class ComplaintTest {

    public static void main(String[] args) {
        DatabaseInitializer.createTables();
        ComplaintRepository repository = new ComplaintRepository();

        List<Complaint> complaints = repository.getAllComplaints();
        System.out.println("Total complaints: " + complaints.size());
        for (Complaint c : complaints) {
            System.out.println("ID: " + c.getComplaintId() + " | Subject: " + c.getSubject() + " | Status: " + c.getStatus());
        }
    }
}
