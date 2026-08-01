import java.util.Arrays;

public class Solution
{
	public int removeDuplicates(int[] nums)
	{
		// create a new array with exact same size of nums
		int lastNumber = nums[nums.length - 1] + 1;
		int[] newNums = new int[nums.length];
		Arrays.fill(newNums, lastNumber);
		int k = 0;

		// loop through each number in nums
		for (int i = 0; i < nums.length; i++)
		{
			// for each value in nums found set to false
			boolean found = false;

			// loop through each number in newNums
			for (int j = 0; j < newNums.length; j++)
			{
				if (nums[i] == newNums[j])
					found = true;
			}

			if (found == false) {
				newNums[i] = nums[i];
				k++;
			} else {
				nums[i] = lastNumber;
			}
		}

		Arrays.sort(nums);
		return k;
	}
}
