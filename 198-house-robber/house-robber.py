class Solution:
    def total(self, nums: list[int], i : int, dp : list[int]):
        if i >= len(nums):
            return 0
        if(dp[i] != -1):
            return dp[i]
        take = nums[i] + self.total(nums,i+2,dp)
        nottake = self.total(nums,i+1,dp)
        dp[i] = max(take,nottake)
        return dp[i]
    def rob(self, nums: list[int]) -> int:
        dp=[-1] * len(nums)
        return self.total(nums,0,dp)