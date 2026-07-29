class solution:
    
    def __init__(self, nums: list[int]):
        for i in range(1,len(nums)):
            nums[i]=nums[i-1]+nums[i]
        self.prefix = nums

        

    def sumRange(self, left: int, right: int) -> int:
        if left == 0:
            return self.prefix[right]
        return self.prefix[right] - self.prefix[left-1]

solObj = solution([-2, 0, 3, -5, 2, -1])

res=solObj.sumRange(0,5)
print(res)