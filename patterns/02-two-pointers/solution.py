class solution:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        start =0
        end=len(numbers)-1
        
        while start < end:
            res = numbers[start] + numbers[end]
            if res == target:
                return [start+1,end+1]

            elif res < target:
                start +=1
            else:
                end -= 1
        