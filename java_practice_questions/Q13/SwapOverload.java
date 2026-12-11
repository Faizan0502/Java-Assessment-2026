class SwapOverload {
    void swap(int a, int b) {
        System.out.println("Integer after swap: " + b + " " + a);
    }
    void swap(float a, float b) {
        System.out.println("Float after swap: " + b + " " + a);
    }
    void swap(char a, char b) {
        System.out.println("Character after swap: " + b + " " + a);
    }
    public static void main(String[] args) {
        SwapOverload obj = new SwapOverload();
        obj.swap(10, 20);
        obj.swap(2.5f, 5.5f);
        obj.swap('A', 'B');
    }
}
