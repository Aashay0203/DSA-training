public class trapWater {
    public static int calVol(int arr[]){
        int n = arr.length;
        int vol = 0;
        //calculating Left Max
        int lfMaxArr[] = new int[n];
        lfMaxArr[0] = arr[0];
        for(int i = 1; i<n; i++){
            lfMaxArr[i] = Math.max(arr[i], lfMaxArr[i-1]);              
        }
        //calculating right Max
        int lfMinArr[] = new int[n];
        lfMinArr[n-1] = arr[n-1];
        for(int i = n-2; i>= 0; i--){
            lfMinArr[i] = Math.max(arr[i], lfMinArr[i+1]);              
        }

        //loop
        for(int i = 0; i < n; i++){
            int wtLev = Math.min(lfMaxArr[i], lfMinArr[i]);
            vol = vol + (wtLev - arr[i]);
        }
        return vol ;
    }
    public static void main(String[] args) {
        int arr[] = {4,2,0,6,3,2,5};
        System.out.println(calVol(arr));     
    }
}
