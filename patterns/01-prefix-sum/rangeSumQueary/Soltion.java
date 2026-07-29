package rangeSumQueary;

public class Soltion {
    int [] prefix;
    public Soltion(int[] nums) {
        for (int i =1;i<nums.length;i++){
            nums[i] = nums[i-1]+nums[i];
        }
        this.prefix=nums;
    }
    
    public int sumRange(int left, int right) {
        if(left == 0){
            return prefix[right];
        }
        return prefix[right] - prefix[left-1];
    }

    public static void main(String[] args) {
        Soltion solObj = new Soltion(new int[]{-2, 0, 3, -5, 2, -1});
        int result=solObj.sumRange(2, 5);
        System.out.println(result);

    
    }
}

