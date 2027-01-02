class Solution {
    public int mostWordsFound(String[] arr){
        int ans = 0;
        for(int i = 0;i<arr.length;i++){
        String word = arr[i];
        int max = word.split(" ").length;
        if(ans<max)ans = max;
        }return ans;
        
    }
}