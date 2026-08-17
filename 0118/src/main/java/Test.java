import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		Solution solution = new Solution();

		List<List<Integer>> expectedResult1 = new ArrayList<>();
		expectedResult1 = List.of(
				List.of(1));

		List<List<Integer>> expectedResult2 = new ArrayList<>();
		expectedResult2 = List.of(
				List.of(1),
				List.of(1, 1));

		List<List<Integer>> expectedResult3 = new ArrayList<>();
		expectedResult3 = List.of(
				List.of(1),
				List.of(1, 1),
				List.of(1, 2, 1));

		List<List<Integer>> expectedResult4 = new ArrayList<>();
		expectedResult4 = List.of(
				List.of(1),
				List.of(1, 1),
				List.of(1, 2, 1),
				List.of(1, 3, 3, 1));

		runTest(solution, "Test 1", 1, expectedResult1);
		runTest(solution, "Test 2", 2, expectedResult2);
		runTest(solution, "Test 3", 3, expectedResult3);
		runTest(solution, "Test 4", 4, expectedResult4);


	}

	public static void runTest(Solution solution, String testName, int numRow, List<List<Integer>> expectedResult){
		List<List<Integer>> result = solution.generate(numRow);
		assert (result.equals(expectedResult)) : testName + " failed";
		System.out.println(testName + " passed");
	}
}
