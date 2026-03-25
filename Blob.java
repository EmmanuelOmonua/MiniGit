import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.io.File;

public class Blob {

    private String content;
    private String hash;

    public Blob(String filename) throws Exception {

        content = new String(Files.readAllBytes(Paths.get(filename)));
        hash = generateHash(content);

        saveBlob();

    }

    private String generateHash(String input) throws Exception {

        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] hashBytes = md.digest(input.getBytes());

        StringBuilder sb = new StringBuilder();

        for(byte b : hashBytes)
            sb.append(String.format("%02x", b));

        return sb.toString();
    }

    private void saveBlob() throws Exception {

        String objectPath = ".minigit/objects/" + hash;
        File blobFile = new File(objectPath);

        if(!blobFile.exists()) {
            Files.write(Paths.get(objectPath), content.getBytes());
        }

    }

    public String getHash() {
        return hash;
    }

}