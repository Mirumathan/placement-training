public class Main {
    public static void main(String[] args) {

        String[] arr = {"Java", "Python", "Java", "C", "Python"};

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j <= i; j++) {

                if (arr[i].equals(arr[j])) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(arr[i]);
            }
        }
    }
}