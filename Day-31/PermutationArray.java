public class PermutationArray {
    public static void findPermutation(int arr[], int idx){
        if(idx == arr.length){
            printArray(arr);
            return;
        }

        for(int i = idx; i<arr.length; i++){
            swap(arr, i, idx);

            findPermutation(arr, idx+1);

            swap(arr, i, idx);
        }
    }

    public static void swap(int arr[], int idx1, int idx2){
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }

    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[] = {1,2,3};
        findPermutation(arr, 0);
    }
}