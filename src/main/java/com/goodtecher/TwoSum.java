package com.goodtecher;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

	public int[] twoSum(int[] nums, int target) {
		int[] result = new int[2];
		if (nums == null || nums.length == 0) {
			return result;
		}

		HashMap<Integer, Integer> compliment = new HashMap<>();
		for(int i=0; i<nums.length;i++) {
			int idx = target - nums[i];
			if (compliment.containsKey(target - nums[i])) {
				result[0] = compliment.get(target - nums[i]);
				result[1] = i;
				System.out.println("visited: " + compliment);
				return result;
			}
			// 2, 0
			compliment.put(nums[i],i);
		}
		return result;
	}

	public static void main(String[] args) {
		int[] result = new TwoSum().twoSum(new int[] {2,7,9,11}, 9);
		System.out.println(Arrays.toString(result));
		//result = new TwoSum().twoSum(new int[] {11,9,7,2}, 9);
		//System.out.println(Arrays.toString(result));
	}
}
