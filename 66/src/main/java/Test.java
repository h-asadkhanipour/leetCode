import java.util.Arrays;

public class Test
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();

		runTest(solution, "Test 1", new int[] {1, 2, 3}, new int[] {1, 2, 4});
		runTest(solution, "Test 2", new int[] {9, 9, 9}, new int[] {1, 0, 0, 0});
	}

	public static void runTest(Solution solution, String testName, int[] input, int[] expectedResult)
	{
		int[] result = solution.plusOne(input);

		assert(Arrays.equals(expectedResult, result)) : testName + " failed";
		System.out.println(testName + " passed");

	}

}
