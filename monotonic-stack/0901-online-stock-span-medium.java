class StockSpanner {
    private java.util.Deque<int[]> stack = new java.util.ArrayDeque<>();
    public StockSpanner() {
    }
    public int next(int price) {
        int span = 1;
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }
        stack.push(new int[]{price, span});
        return span;
    }
}
