import java.util.Arrays;

public class Test
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();
		runTest(solution, "Test 1",
				new int[]{1, 2, 3, 0, 0, 0}, 3,
				new int[]{4, 5, 6},3,
				new int[]{1, 2, 3, 4, 5, 6});
		runTest(solution, "Test 2",
				new int[]{1, 2, 3}, 3,
				new int[]{},0,
				new int[]{1, 2, 3});
		runTest(solution, "Test 3",
				new int[]{0, 0, 0}, 0,
				new int[]{1, 2, 3}, 3,
				new int[]{1, 2, 3});
	}

	public static void runTest(Solution solution, String testName, int[] nums1, int m,
	                           int[] nums2, int n, int[] expectedResult)
	{
		solution.merge(nums1, m, nums2, n);
		assert(Arrays.equals(solution.result(), expectedResult)) : testName + " Failed";
		System.out.println(testName + " Passed");
	}
}
