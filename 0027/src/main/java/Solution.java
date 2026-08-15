import java.util.Arrays;

public class Solution
{
	public int removeElement(int[] nums, int val)
	{
		int largest = 0;
		int count = 0;
		for (int i : nums)
		{
			if (i > largest)
			{
				largest = i;
			}
		}

		largest = largest + 1;

		for (int i = 0; i < nums.length; i++)
		{
			if (nums[i] == val) {
				nums[i] = largest;
				count++;
			}
		}

		return nums.length - count;
	}
}
