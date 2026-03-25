import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Repository {

    static final String GIT_DIR = ".minigit";
    static final String COMMITS_DIR = ".minigit/commits";
    static final String HEAD_FILE = ".minigit/HEAD";

    public static void init() throws Exception {

        File gitDir = new File(GIT_DIR);

        if(gitDir.exists()) {
            System.out.println("Repository already exists.");
            return;
        }

        new File(".minigit/objects").mkdirs();
        new File(COMMITS_DIR).mkdirs();

        Files.write(Paths.get(HEAD_FILE), "".getBytes());

        System.out.println("Initialized empty repository.");

    }

    public static void add(String filename) {

        try {

            Blob blob = new Blob(filename);

            System.out.println("File added.");
            System.out.println("Hash: " + blob.getHash());

        }
        catch(Exception e) {
            e.printStackTrace();
        }

    }

    public static void commit(String message) throws Exception {

        String parent = "";

        if(new File(HEAD_FILE).exists()) {
            parent = new String(Files.readAllBytes(Paths.get(HEAD_FILE))).trim();
        }

        Commit commit = new Commit(message, parent);

        Files.write(Paths.get(COMMITS_DIR + "/" + commit.getId()),
                    commit.toString().getBytes());

        Files.write(Paths.get(HEAD_FILE), commit.getId().getBytes());

        System.out.println("Commit created: " + commit.getId());

    }

    public static void log() throws Exception {

        String current = new String(Files.readAllBytes(Paths.get(HEAD_FILE))).trim();

        while(!current.equals("")) {

            String commitData = new String(
                Files.readAllBytes(Paths.get(COMMITS_DIR + "/" + current))
            );

            System.out.println(commitData);
            System.out.println();

            String parent = Utils.getParent(commitData);

            if(parent == null || parent.equals(""))
                break;

            current = parent;

        }

    }

	public static void branch(String name) throws Exception {

    		String currentBranch = getCurrentBranch();
    		String currentCommit = getBranchCommit(currentBranch);

   		Files.write(Paths.get(".minigit/branches/" + name),
                	currentCommit.getBytes());

    		System.out.println("Branch created: " + name);
	}

	public static void checkout(String name) throws Exception {

    		File branchFile = new File(".minigit/branches/" + name);

    		if(!branchFile.exists()) {
        		System.out.println("Branch does not exist.");
        		return;
    		}

    		Files.write(Paths.get(HEAD_FILE), name.getBytes());

    		System.out.println("Switched to branch: " + name);
	}

}