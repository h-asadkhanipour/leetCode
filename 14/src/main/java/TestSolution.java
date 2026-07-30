public class TestSolution
{
	public static void main(String[] args)
	{
		Solution solution = new Solution();
		String answer;
		String[] test1, test2, test3, test4, test5, test6, test7;

		test1 = new String[]{"hi", "hello"};
		answer = solution.longestCommonPrefix(test1);
		assert answer.equals("h") : "failed";
		System.out.println("Test 1 Passed");

		test2 = new String[]{"flower","flow","flight"};
		answer = solution.longestCommonPrefix(test2);
		assert answer.equals("fl") : "failed";
		System.out.println("Test 2 Passed");

		test3 = new String[]{"a"};
		answer = solution.longestCommonPrefix(test3);
		assert answer.equals("a") : "failed";
		System.out.println("Test 3 Passed");

		test4 = new String[]{"dog", "racecar", "car"};
		answer = solution.longestCommonPrefix(test4);
		assert answer.equals("") : "failed";
		System.out.println("Test 4 Passed");

		test5 = new String[]{"ab", "a"};
		answer = solution.longestCommonPrefix(test5);
		assert answer.equals("a") : "failed";
		System.out.println("Test 5 Passed");

		test6 = new String[]{"a", "ab"};
		answer = solution.longestCommonPrefix(test6);
		assert answer.equals("a") : "failed";
		System.out.println("Test 6 Passed");

		test7 = new String[]{"aac","cab","abb"};
		answer = solution.longestCommonPrefix(test7);
		assert answer.equals("") : "failed";
		System.out.println("Test 7 Passed");
	}
}
