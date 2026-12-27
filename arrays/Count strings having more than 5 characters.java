public class Main {
    public static void main(String[] args) {

        String[] arr = {"Java", "Python", "Apple", "Computer", "Hello"};

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].length() > 5) {
                count++;
            }
        }

        System.out.println(count);
    }
}