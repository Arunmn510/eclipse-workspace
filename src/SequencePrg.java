public class SequencePrg {
    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 1, 1, 1, 1,0, 1};
        int count = 1;
        int max = 1;

        for (int i = 0; i < arr.length-1; i++){
            if (arr[i] == arr[i+1]){
                count++;
            } else {
                count = 1;
            }

            if(count > max){
                max = count;
            }
        }
        System.out.println(count);
        System.out.println(max);

//        for (int i = 0; i < arr.length-1; i++) {
//            if (arr[i] == arr[i + 1]) {
//                count++;
//            }
//        }

    }
}
