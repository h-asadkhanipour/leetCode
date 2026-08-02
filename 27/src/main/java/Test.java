public class Test
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();

		runTest(solution, "Test 1", new int[]{0, 1, 2, 2}, 2, new int[]{0, 1});
		runTest(solution, "Test 2", new int[]{0, 1, 3, 4}, 1, new int[]{0, 3, 4});
		runTest(solution, "Test 3", new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2, new int[]{0, 1, 3, 0, 4});
		runTest(solution, "Test 4", new int[]{3, 2, 2, 3}, 3, new int[]{2, 2});
	}

	static void runTest(Solution solution, String testName, int[] input, int val, int[] expected)
	{
		int result = solution.removeElement(input, val);
		assert (result == expected.length) : testName + " failed";
		System.out.println(testName + " passed");

	}

}