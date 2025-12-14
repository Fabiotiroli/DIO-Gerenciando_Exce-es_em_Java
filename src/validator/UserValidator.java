package validator;

import DAO.UserModel;

public class UserValidator {

    private UserValidator(){}


    public  static void verifyModel(final UserModel model) throws ValidatorException {
        if (stringIsBlank(model.getName()))
            throw new ValidatorException("User name is blank");
        if (model.getName().length() < 3)
            throw new ValidatorException("User name must be at least 3 characters");
        if (stringIsBlank(model.getEmail()))
            throw new ValidatorException("User email is blank");
        if (model.getEmail().length() < 3)
            throw new ValidatorException("User email must be at least 3 characters");
        if (!(model.getEmail().contains("@")))
            throw new ValidatorException("User email must contain @");
        if (model.getBirthday() == null)
            throw new ValidatorException("User birthday is null");

    }

    public static boolean stringIsBlank(final String value) {
        return value == null || value.isBlank();
    }

}
