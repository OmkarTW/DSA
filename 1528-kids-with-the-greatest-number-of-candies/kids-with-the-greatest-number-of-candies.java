class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans = new ArrayList<>();

        int largest = Integer.MIN_VALUE;

        for(int g : candies){
            if(g > largest){
                largest = g;
            }
        }

        for(int i = 0; i < candies.length; i++){
            if(extraCandies + candies[i] >= largest){
                ans.add(true);
            }
            else{
                ans.add(false);
            }
        }

        return ans;
    }
}