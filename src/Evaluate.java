public class Evaluate {
    public static void main(String[] args) throws Exception {
        Stack<Double> ops = new Stack<>(Double.class);
        Stack<Double> vals = new Stack<>(Double.class);

        while (!StdIn.isEmpty()) {
            String s = StdIn.readString();
            if (s.equals("(")) {
                // ignora
            } else if (s.equals("+")) {
                ops.push(1.0);
            } else if (s.equals("-")) {
                ops.push(2.0);
            } else if (s.equals("*")) {
                ops.push(3.0);
            } else if (s.equals("/")) {
                ops.push(4.0);
            } else if (s.equals("sqrt")) {
                ops.push(5.0);
            } else if (s.equals(")")) {
                double op = ops.pop();
                double v = vals.pop();
                if (op == 1.0) v = vals.pop() + v;
                else if (op == 2.0) v = vals.pop() - v;
                else if (op == 3.0) v = vals.pop() * v;
                else if (op == 4.0) v = vals.pop() / v;
                else if (op == 5.0) v = Math.sqrt(v);
                vals.push(v);
            } else {
                vals.push(Double.parseDouble(s));
            }
        }

        StdOut.println(vals.pop());
    }
}