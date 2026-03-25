public class MiniGit {

    public static void main(String[] args) {

        if(args.length == 0) {
            System.out.println("Please provide a command.");
            return;
        }

        String command = args[0];

        try {

            switch(command) {

                case "init":
                    Repository.init();
                    break;

                case "add":
                    Repository.add(args[1]);
                    break;

                case "commit":
                    Repository.commit(args[1]);
                    break;

                case "log":
                    Repository.log();
                    break;

                case "branch":
                    Repository.branch(args[1]);
                    break;

                case "checkout":
                    Repository.checkout(args[1]);
                    break;

                default:
                    System.out.println("Unknown command.");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }
}