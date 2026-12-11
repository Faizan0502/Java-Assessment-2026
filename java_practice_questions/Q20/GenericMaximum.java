class GenericMaximum {
    public static <T extends Comparable<T>> T findMaximum(T[] array) {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Integer[] numbers = {10, 50, 30, 20};
        Float[] values = {2.5f, 8.7f, 4.1f};
        String[] names = {"Apple", "Mango", "Banana"};
        System.out.println("Maximum Integer = " + findMaximum(numbers));
        System.out.println("Maximum Float = " + findMaximum(values));
        System.out.println("Maximum String = " + findMaximum(names));
    }
}
