class solution:
    def runningSum(self, nums: list[int]) -> list[int]:
        preFixSum = [0] * len(nums)

        preFixSum[0] = nums[0]
        for i in range(1,len(nums)):
             preFixSum[i] = preFixSum[i-1]+nums[i]

        return preFixSum

solObj = solution()
result=solObj.runningSum([1,2,3,4])
print(result)
