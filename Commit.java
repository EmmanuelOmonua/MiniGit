import java.time.LocalDateTime;
import java.security.MessageDigest;

public class Commit {

    private String message;
    private String parent;
    private String timestamp;
    private String id;

    public Commit(String message, String parent) throws Exception {

        this.message = message;
        this.parent = parent;
        this.timestamp = LocalDateTime.now().toString();

        this.id = generateHash(message + timestamp + parent);

    }

    private String generateHash(String input) throws Exception {

        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] hashBytes = md.digest(input.getBytes());

        StringBuilder sb = new StringBuilder();

        for(byte b : hashBytes)
            sb.append(String.format("%02x", b));

        return sb.toString();

    }

    public String getId() {
        return id;
    }

    public String toString() {

        return "Commit: " + id +
               "\nDate: " + timestamp +
               "\nMessage: " + message +
               "\nParent: " + parent;

    }

}