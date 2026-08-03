public class TestSolution
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();
		runTest(solution, "Test 1", new int[]{1, 2, 3}, 2, 1);
		runTest(solution, "Test 2", new int[]{1, 2, 3}, 3, 2);
		runTest(solution, "Test 3", new int[]{1, 2, 4}, 3, 2);
		runTest(solution, "Test 4", new int[]{1, 2, 4}, 5, 3);
	}

	public static void runTest(Solution solution, String testName, int[] input, int target, int answer)
	{
		int result = solution.searchInsert(input, target);
		assert result == answer : testName + " failed";
		System.out.println(testName + " passed");
	}
}
