package Recursion;

public class Recursion2 {
        public boolean groupSum(int start, int[] nums, int target){
            // recursive backtracking? use vs. not use and then backtrack

            if (target == 0) return true;
            if (start == nums.length) return false; // if already all used, then false
            if (nums[start] == target) return true; // if equal, then true

            // try to use the current number in array
            if (groupSum(start+1, nums, target-nums[start])) return true;

            // since before is false, then try to not use it
            return groupSum(start+1, nums, target);
        }

        public boolean groupNoAdj(int start, int[] nums, int target){
            if (target == 0) return true;

            if (start >= nums.length) return false;
            if (nums[start] == target) return true;

            // try with this number, then add 2 to idx
            if (groupNoAdj(start+2, nums, target-nums[start])) return true;

            return groupNoAdj(start+1, nums, target);
        }

        public boolean groupSumClump(int start, int[] nums, int target){
            if (target == 0) return true;

            if (start >= nums.length) return false;
            if (nums[start] == target) return true;

            // find num of nums with a loop
            int len = 1;
            while (start + len < nums.length && nums[start+len] == nums[start]) len++;

            // try with next num not same
            if (groupSumClump(start+len, nums, target-nums[start]*len)) return true;

            return groupSumClump(start+len, nums, target);
        }
}
