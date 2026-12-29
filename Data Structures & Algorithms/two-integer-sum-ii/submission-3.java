class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int num = numbers.length;

        int start = 0;
        int end = num - 1;

        Arrays.sort(numbers);

        while(start < end){

            int sum = numbers[start] + numbers[end];

            if(sum == target){
                return new int[]{start + 1, end + 1};
            }

            else if(sum < target){
                start++;
            }

            else{
                end--;
            }
        }
        return new int[]{};
    }
}
