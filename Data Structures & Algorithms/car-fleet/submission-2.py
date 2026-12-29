class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        grouped = sorted(zip(position, speed), reverse=True)
        time_stack = []
        for i in grouped:
            time = (target - i[0]) / i[1]
            if not time_stack or time > time_stack[-1]:
                time_stack.append(time)
        return len(time_stack)