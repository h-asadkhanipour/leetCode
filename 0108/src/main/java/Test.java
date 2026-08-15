public class Test
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();

		runTest(solution, "Test 1", new int[]{1}, new TreeNode(1, null, null));
		runTest(solution, "Test 2", new int[]{1, 3}, new TreeNode(3, new TreeNode(1), null));
		runTest(solution, "Test 3", new int[]{-10, -3, 0, 5, 9},
				new TreeNode(0,
						new TreeNode(-3, new TreeNode(-10), null),
						new TreeNode(9, new TreeNode(5), null)));
	}

	public static void runTest(Solution solution, String testName, int[] input, TreeNode expectedResult)
	{
		TreeNode result = solution.sortedArrayToBST(input);
		assert(result.equals(expectedResult)): testName + " Failed";
		System.out.println(testName + " Passed");
	}
}
