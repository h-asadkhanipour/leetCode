public class Solution
{
	public int[] twoSum(int[] nums, int target)
	{
		// make result array
		int[] result = new int[2];

		// loop to find indices of elements that are equal to target
		for (int i = 0; i < nums.length - 1; i++)
		{
			for (int j = i + 1; j < nums.length; j++)
			{
				if (nums[i] + nums[j] == target)
				{
					result[0] = i;
					result[1] = j;
					break;
				}
			}
		}

		return result;
	}
}
