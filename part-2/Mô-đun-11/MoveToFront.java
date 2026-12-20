import edu.princeton.cs.algs4.BinaryStdIn;
import edu.princeton.cs.algs4.BinaryStdOut;

public class MoveToFront {
    private static void process(boolean encode) {
        char[] alphabet = new char[256];
        for (int i = 0; i < alphabet.length; i++) alphabet[i] = (char) i;
        while (!BinaryStdIn.isEmpty()) {
            char input = BinaryStdIn.readChar();
            int pos = input;
            if (encode) {
                pos = 0;
                while (alphabet[pos] != input) pos++;
                BinaryStdOut.write(pos, 8);
            }
            else BinaryStdOut.write(alphabet[pos]);
            char symbol = alphabet[pos];
            for (int i = pos; i > 0; i--) alphabet[i] = alphabet[i - 1];
            alphabet[0] = symbol;
        }
        BinaryStdOut.close();
    }

    public static void encode() {
        process(true);
    }

    public static void decode() {
        process(false);
    }

    public static void main(String[] args) {
        if (args.length != 1) throw new IllegalArgumentException();
        if (args[0].equals("-")) encode();
        else if (args[0].equals("+")) decode();
        else throw new IllegalArgumentException();
    }
}
