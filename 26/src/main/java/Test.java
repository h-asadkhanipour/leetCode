public class Test
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();

		runTest(solution, "Test 1", new int[]{1, 1, 1}, new int[]{1});
		runTest(solution, "Test 2", new int[]{1, 1, 2}, new int[]{1, 2});
		runTest(solution, "Test 3", new int[]{1, 1, 2, 2}, new int[]{1, 2});
		runTest(solution, "Test 4", new int[]{1, 1, 2, 2, 4}, new int[]{1, 2, 4});
	}

	static void runTest(Solution solution, String testName, int[] input, int[] expected)
	{
		int result = solution.removeDuplicates(input);
		assert (result == expected.length) : testName + " failed";
		System.out.printf("%s passed\n", testName);
		for (int i = 0; i < result; i++)
		{
			assert (input[i] == expected[i]) : testName + " failed" ;
			System.out.printf("%s passed\n", testName);
		}
	}
}
