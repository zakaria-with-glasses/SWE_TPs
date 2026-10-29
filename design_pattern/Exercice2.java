public interface ProgramInterface {
    void go();
}

public class Program1 implements ProgramInterface {
    public void go() {
        System.out.println("Je suis le traitement 1");
    }
}

public class Program2 implements ProgramInterface {
    public void go() {
        System.out.println("Je suis le traitement 2");
    }
}

public class Program3 implements ProgramInterface {
    public void go() {
        System.out.println("Je suis le traitement 3");
    }
}
public class Program4 implements ProgramInterface {
    public void go() {
        System.out.println("Je suis le traitement 4");
    }
}
public class ProgramFactory {
    public static ProgramInterface createProgram(int n) {
        switch (n) {
            case 1: return new Program1();
            case 2: return new Program2();
            case 3: return new Program3();
            default: return null;
        }
    }
}

public class Client {
    public static void execute(int n) {
        Program p = ProgramFactory.createProgram(n);
        if (p != null)
            p.go();
    }

    public static void maini(int n) {
        System.out.println("I am main"+n);
        execute(n);
    }

    public static void main(String[] args) {
        if (args.length == 0)
            return;

        int method = Integer.parseInt(args[0]);
        int program = method;

        if (args.length > 1)
            program = Integer.parseInt(args[1]);

        switch (method) {
            case 1: maini(program); break;
            case 2: maini(program); break;
            case 3: maini(program); break;
	    case 4: maini(program); break;
            default:
                System.out.println("Invalid main");
        }
    }
}
