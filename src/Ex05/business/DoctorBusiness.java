package Ex05.business;



import Ex05.dao.DoctorDAO;
import Ex05.dao.DoctorDAO;
import Ex05.model.Doctor;

public class DoctorBusiness {
    private DoctorDAO doctorDAO = new DoctorDAO();

    public void displayDoctors() {
        doctorDAO.getAllDoctors();
    }

    public void addNewDoctor(Doctor doctor) {
        if (doctor.getDoctorId() == null || doctor.getDoctorId().trim().isEmpty()) {
            System.out.println(" Không được để trống Mã Bác sĩ!");
            return;
        }
        if (doctor.getFullName() == null || doctor.getFullName().trim().isEmpty()) {
            System.out.println(" Không được để trống Họ tên!");
            return;
        }

        if (doctorDAO.addDoctor(doctor)) {
            System.out.println("Đã thêm bác sĩ thành công vào DB!");
        }
    }

    public void displayStats() {
        doctorDAO.getStatsBySpecialty();
    }
}