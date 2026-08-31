import java.util.ArrayList;
import java.util.Scanner;

public class DynamicArrayDemo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Integer> dynamicArr = new ArrayList<>();

            System.out.println("Enter number of elements to add: ");
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                System.out.println("Enter element " + (i + 1) + ":");
                dynamicArr.add(sc.nextInt());
            }

            System.out.println("Enter index to access: ");
            int idx = sc.nextInt();
            if (idx >= 0 && idx < dynamicArr.size()) {
                System.out.println("Element at index " + idx + " = " + dynamicArr.get(idx));
            } else {
                System.out.println("Invalid index!");
            }

            System.out.println("Enter index to insert at: ");
            int inIdx = sc.nextInt();
            System.out.println("Enter value to insert: ");
            int insVal = sc.nextInt();
            if (inIdx >= 0 && inIdx <= dynamicArr.size()) {
                dynamicArr.add(inIdx, insVal);
                System.out.println(insVal + " inserted at index " + inIdx);
            } else {
                System.out.println("Invalid index!");
            }

            System.out.println("Enter index to remove: ");
            int remIdx = sc.nextInt();
            if (remIdx >= 0 && remIdx < dynamicArr.size()) {
                int removed = dynamicArr.remove(remIdx);
                System.out.println("Removed element: " + removed);
            } else {
                System.out.println("Invalid index!");
            }

            System.out.println("Final ArrayList elements: " + dynamicArr);
        }
    }
}


    

