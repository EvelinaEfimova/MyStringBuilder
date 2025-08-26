import java.util.ArrayDeque;
import java.util.Deque;

public class MyStringBuilder {
    private StringBuilder sb;
    private final Deque<String> history = new ArrayDeque<>();

    public MyStringBuilder() {
        this.sb = new StringBuilder();
    }

    public MyStringBuilder(String initial) {
        this.sb = new StringBuilder(initial);
    }

    private void saveState() {
        history.push(sb.toString());
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    public void undo() {
        if (history.isEmpty()) return;
        sb = new StringBuilder(history.pop());
    }

    public MyStringBuilder append(String str) {
        saveState();
        sb.append(str);
        return this;
    }

    public MyStringBuilder insert(int offset, String str) {
        saveState();
        sb.insert(offset, str);
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        saveState();
        sb.delete(start, end);
        return this;
    }

    public MyStringBuilder replace(int start, int end, String str) {
        saveState();
        sb.replace(start, end, str);
        return this;
    }

    public int length() {
        return sb.length();
    }

    @Override
    public String toString() {
        return sb.toString();
    }

    public static void main(String[] args) {
        MyStringBuilder msb = new MyStringBuilder("Hello");
        msb.append(" World");
        System.out.println(msb);

        msb.delete(5, msb.length());
        System.out.println(msb);

        msb.insert(5, ", Java");
        System.out.println(msb);

        msb.replace(7, msb.length(), "Eve");
        System.out.println(msb);

        msb.undo();
        System.out.println(msb);

        msb.undo();
        System.out.println(msb);

        msb.undo();
        System.out.println(msb);
    }
}
