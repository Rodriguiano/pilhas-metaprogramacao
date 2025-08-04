import java.lang.reflect.Array;
import java.lang.reflect.Method;

public class Stack<Item> {
    private Item[] a;
    private int N;

    @SuppressWarnings("unchecked")
    public Stack(Class<Item> c) {
        a = (Item[]) Array.newInstance(c, 10); // capacidade inicial
        N = 0;
    }

    public boolean isEmpty() {
        return N == 0;
    }

    public void push(Item item) {
        if (N == a.length) resize(2 * a.length);
        a[N++] = item;
    }

    public Item pop() {
        if (isEmpty()) throw new RuntimeException("Stack underflow");
        Item item = a[--N];
        a[N] = null;
        if (N > 0 && N == a.length / 4) resize(a.length / 2);
        return item;
    }

    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        Item[] temp = (Item[]) Array.newInstance(a.getClass().getComponentType(), capacity);
        for (int i = 0; i < N; i++) temp[i] = a[i];
        a = temp;
    }

    public int size() {
        return N;
    }

    // Metaprogramação: aplicar método por reflexão
    public void apply(String methodName) throws Exception {
        Method method = a[--N].getClass().getMethod(methodName);
        a[N] = (Item) method.invoke(a[N]);
        N++;
    }
}