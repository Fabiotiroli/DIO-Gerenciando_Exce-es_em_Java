import DAO.MenuOption;
import DAO.UserDAO;
import DAO.UserModel;
import validator.ValidatorException;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import static validator.UserValidator.verifyModel;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    final private static UserDAO dao = new UserDAO();
    public static void main(String[] args) throws ValidatorException {
        System.out.println("Hello, World!");

        while (true){
        var scanner = new Scanner(System.in);
        System.out.println("Please enter a operation: ");
        System.out.println("1. Add User");
        System.out.println("2. Update User");
        System.out.println("3. Delete User");
        System.out.println("4. Find User by Id");
        System.out.println("5. Find All User");
        System.out.println("6. Exit");

        var userInput = scanner.nextInt();
        var selectedOption = MenuOption.values()[userInput -1];


            switch (selectedOption){

                case SAVE -> {
                    dao.save(requestUserInformation());
                                System.out.println("User Saved");}
                case UPDATE -> {dao.update(requestUserInformation());
                    System.out.println("User Updated");
                }
                case DELETE -> {
                    dao.delete(requestUserId());
                    System.out.println("User Deleted");
                }
                case FIND_BY_ID -> { long id = requestUserId();
                    var userId = dao.findById(id);
                    System.out.printf("User %s Found", id );
                    System.out.println(userId);

                }
                case FIND_ALL -> {
                    var users = dao.findAll();
                    System.out.println("User Found");
                    users.forEach(System.out::println);
                }

            }

        }
    }

    private static UserModel requestUserInformation() throws ValidatorException {
        OffsetDateTime birthday2 = OffsetDateTime.now();
        OffsetDateTime birthday3 = OffsetDateTime.now();
        System.out.println("Please enter a username: ");
        String username = scanner.nextLine();

        System.out.println("Please enter your email address: ");
        String email = scanner.nextLine();
        System.out.println("Please enter your BirthDay: dd/MM/yyyy ");
        String birthdayString = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        //var birthday = OffsetDateTime.parse(birthdayString, formatter);
        LocalDate now = LocalDate.now();
        var user = new UserModel(0, username, email, now);
        verifyModel(user);
        return user;
    }

    private static int requestUserId(){
        System.out.println("Please enter the id for delete: ");
        int id = scanner.nextInt();
        return id;
    }

}