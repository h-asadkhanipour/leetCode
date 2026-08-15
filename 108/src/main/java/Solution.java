import java.util.Arrays;

public class Solution
{
	public TreeNode sortedArrayToBST(int[] nums)
	{
		if(nums == null || nums.length == 0)
			return null;

		int startIndex = nums.length / 2;

		TreeNode root = new TreeNode(nums[startIndex]);
		int[] left = Arrays.copyOfRange(nums, 0, startIndex);
		int[] right = Arrays.copyOfRange(nums, startIndex + 1, nums.length);
		root.left = sortedArrayToBST(left);
		root.right = sortedArrayToBST(right);

		return root;
	}
}
