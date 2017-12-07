import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public final class FreqStack {
    private final Map<Integer, Integer> counts = new HashMap<>();
    // Index f - 1 records pushes that reached frequency f, oldest to newest.
    private final ArrayList<ArrayDeque<Integer>> levels = new ArrayList<>();

    public void push(int value) {
        int frequency = counts.merge(value, 1, Integer::sum);
        if (frequency > levels.size()) levels.add(new ArrayDeque<>());
        levels.get(frequency - 1).addLast(value);
    }

    public int pop() {
        if (levels.isEmpty()) throw new NoSuchElementException("Frequency stack is empty");
        int frequency = levels.size();
        ArrayDeque<Integer> highest = levels.get(frequency - 1);
        int value = highest.removeLast();
        if (highest.isEmpty()) levels.remove(frequency - 1);
        if (frequency == 1) counts.remove(value);
        else counts.put(value, frequency - 1);
        return value;
    }

    public static void main(String[] args) {
        FreqStack stack = new FreqStack();
        for (int value : new int[] {5, 7, 5, 7, 4, 5}) stack.push(value);
        for (int i = 0; i < 4; i++) System.out.println(stack.pop());
    }
}
