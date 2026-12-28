class Solution:
    def maxLevel(self, x: int, fastRate: int, slowRate: int, t: int) -> int:
        if x >= 100 or t == 0:
            return x
        if(x < 70):
            if (t < fastRate):
                return x
            return self.maxLevel(x + 1, fastRate, slowRate, t - fastRate)
        elif(x >= 70):
            if(slowRate > t):
                return x
            return self.maxLevel(x + 1, fastRate, slowRate, t - slowRate)
        