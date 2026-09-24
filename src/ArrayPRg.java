public class ArrayPRg {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 1, 1, 0, 1};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
           for (int j = i + 1; j < arr.length; j++) {

               if (arr[j] == arr[j+1]) {
                   count++;
               }
           }
        }
    }
}
