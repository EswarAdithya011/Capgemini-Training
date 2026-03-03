package hibernate1;

public class MainApp {

    public static void main(String[] args) {

        StudentCRUD crud = new StudentCRUDImp();

        // SAVE
        Student1 s = new Student1();
        s.setStudentId(11);
        s.setName("Kodi");
        s.setPhone(9876543210L);

        crud.saveStudent(s);

        // UPDATE NAME
        crud.updateStudentName(11, "Goodu TInu");

        // UPDATE PHONE
        crud.updateStudentPhone(11, 9999999999L);

        // FIND
        crud.findStudent(11);

        // DELETE
        crud.deleteStudent(3);

        System.out.println("All operations done");
    }
}
