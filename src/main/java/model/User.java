package model;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class User {
    private final int id;
    private String username;
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private LocalDate birthday;
    private LocalDate registrationDate;

    public User(int id,String username, String email, String password, LocalDate birthday) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.birthday = birthday;
        this.registrationDate = LocalDate.now();
    }

    @Override
    public String toString(){
        return "Username: "+this.username+", Email: "+this.email;
    }
}

