package sk.foxer;

public class Main {
    public static void main(String[] args) {
        DynamicArray<Integer> dynamicArray = new DynamicArray<>();
        System.out.println(dynamicArray.isEmpty());
        System.out.println(dynamicArray.getSize());
        System.out.println(dynamicArray.getCapacity());
    }
}