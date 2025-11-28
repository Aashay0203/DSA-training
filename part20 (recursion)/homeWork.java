class homeWork{
    public static void findOccurence(int arr[], int key, int i){
        if(i >= arr.length){
            return;
        }

        if(arr[i] == key){
            System.out.println("Key Found at index: " + i);
            findOccurence(arr, key, i+1);
        }else{
            findOccurence(arr, key, i+1);
        }
        
    }

    public static void numsToString(int n , StringBuilder str){
        if(n == 0){
            System.out.println(str);
            return;
        }else{
            int num  = n %10;
            if(num == 0){
                str.append("zero ");
            }else if(num == 1){
                str.append("one ");
            }else if(num == 2){
                str.append("two ");
            }else if(num == 3){
                str.append("three ");
            }else if(num == 4){
                str.append("four ");
            }else if(num == 5){
                str.append("five ");
            }else if(num == 6){
                str.append("six ");
            }else if(num == 8){
                str.append("Eight ");
            }else if (num == 9){
                str.append("nine ");
            }

            n = n/10;
            numsToString(n, str);
        }
    }

    public static void lenOfString(String str,int len){
        if(str.equals("")){
            System.out.println(len);
            return ;
        }else{
            String newStr = str.substring(1);
            len += 1;
            lenOfString(newStr,len);
        }
    }
    public static void main(String[] args) {
        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key = 2;
        //findOccurence(arr, key , 0);
        int n = 1234;
        int num = 0;
        // Reverse an number
        while (n!= 0){
            int a = n%10;
            num = num*10 + a;
            n /= 10;
        }
        //System.out.println(num);
        //numsToString(num, new StringBuilder(""));

        lenOfString("Abhinav", 0);
    }
}