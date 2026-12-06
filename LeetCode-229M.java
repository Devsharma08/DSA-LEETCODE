class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // asuming worst - there could be 2 elements appearning more than n/3 times
        int container1 = 0 ;
        int count1 = 0 ;
        int container2 = 0 ;
        int count2 = 0 ;

        for(int num : nums){
            if(num==container1) count1++;
            else if(num==container2) count2++;
            else if(count1==0){
                container1 = num;
                count1++;
            } 
            else if(count2 == 0){
                container2 = num;
                count2++;
            }
            else {
                count1--;
                count2--;
            }
        } 

        List<Integer> list = new ArrayList<>();
        int len = nums.length;
        count1 = 0;
        count2 = 0;
        for(int num : nums){
            if(num==container1){
                count1++;
                
            }   
            else if(num==container2){
                count2++;
                
            }
            
        }

        if((len/3) < count1){
            list.add(container1);
        }

        if((len/3) < count2 && container1 != container2){    
            list.add(container2);
        }

        return list;
    }
}