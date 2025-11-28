public class merge {

    public static void mergeSort(int arr[], int si, int ei){
        int mid = si + (ei-si)/2; // claculating mid
        if(si>=ei){
            return;
        }else{
            mergeSort(arr, si, mid); // break arr for left
            mergeSort(arr, mid +1, ei );// break arr for right
            merge(arr, si, mid, ei); // after breaking finish totally merging start
        }
    }

    public static void merge(int arr[], int si, int mid, int ei){
        int i = si;
        int j = mid+1;
        int k = 0;
        int temp[] = new int[ei-si+1];
        while(i<mid+1 && j<= ei){
            if(arr[i]<arr[j]){
                temp[k] = arr[i];
                i++;
                k++;
            }else{
                temp[k] = arr[j];
                j++;
                k++;
            }
        }

        //left ke remaining elements
        while(i<mid+1){
            temp[k++] = arr[i++];
        }

        //right ke remaining elements
        while(j<=ei){
            temp[k++] = arr[j++];
        }

        //copying elements of temp to arr
        for( k =0,i=si; k< temp.length; i++, k++){
            arr[i] = temp[k];
        }
    
    }

    //traversal
    public static void traversal(int arr[]){
        for(int i =0; i<arr.length; i++){
            System.out.print(arr[i]+ ",");
        }
    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8,-2};
        mergeSort(arr, 0, arr.length-1);
        traversal(arr);
    }
}
