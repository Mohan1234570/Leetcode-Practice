class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> res = new ArrayList<>();

        int n = arr.length;

        for(int size = n; size>1; size--){

            int maxIndex = 0;

            for(int i=0; i<size; i++){
                if(arr[i]>arr[maxIndex]){
                    maxIndex = i;
                }
            }

            if(maxIndex == size-1){
                continue;
            }

            if(maxIndex != 0){
                flip(arr,maxIndex+1);
                res.add(maxIndex+1);
            }

            flip(arr,size);
            res.add(size);
        }

        return res;
    }

    public void flip(int[] arr, int size){
       int left = 0;
       int right = size-1;

       while(left<right){
          int temp = arr[left];
          arr[left] = arr[right];
          arr[right] = temp;
          left++;
          right--;
       }
    }
}