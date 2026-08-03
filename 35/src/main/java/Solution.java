public class Solution
{
	public int searchInsert(int[] nums, int target)
	{
		int result = -1;

		if (target < nums[0]) {
			result = 0;
			return result;
		} else if (target > nums[nums.length - 1]) {
			result = nums.length;
			return result;
		} else {
			for (int i = 0; i < nums.length; i++)
			{
				if (target == nums[i]) {
					result = i;
					break;
				}
				if (target > nums[i] && target < nums[i + 1]){
					result = i + 1;
					break;
				}
			}

			return result;
		}
	}
}
