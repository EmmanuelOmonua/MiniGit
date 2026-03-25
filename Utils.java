public class Utils {

    public static String getParent(String commitData) {

        String[] lines = commitData.split("\n");

        for(String line : lines) {

            if(line.startsWith("Parent:")) {
                return line.replace("Parent:", "").trim();
            }

        }

        return null;
    }

}