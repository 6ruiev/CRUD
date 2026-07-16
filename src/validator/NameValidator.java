package validator;
import java.util.regex.Pattern;

public enum NameValidator {
    NAME("^(?=.{1,50}$)\\p{Lu}\\p{Ll}+ \\p{Lu}\\p{Ll}+$"),
    FACULTY("^[\\p{L}\\s]{1,50}$"),
    SUBJECT("^[\\p{L}\\s]{1,30}$");

    private final Pattern pattern;

    NameValidator(String regex) {
        this.pattern = Pattern.compile(regex);
    }

    public boolean matches(String input) {
        return input != null && pattern.matcher(input).matches();
    }
}