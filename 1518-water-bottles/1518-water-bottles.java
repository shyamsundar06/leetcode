class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int total=numBottles;
        int empty=numBottles;
        while(empty>=numExchange)
        {
            int newbottles=empty/numExchange;
            int rem=empty%numExchange;
            empty=rem+newbottles;
            total+=newbottles;
        }
        return total;
    }
}