import java.util.ArrayList;
import java.util.List;

public class Solution {
	public List<Integer> getRow(int rowIndex) {
		List<List<Integer>> outerList = new ArrayList<>();
		List<Integer> innerList = new ArrayList<>();
		int rowNumber = rowIndex + 1;
		for (int i = 1; i < rowNumber + 1; i++){
			if (i == 1) {innerList.add(1);}
			else {
				innerList.addFirst(1);
				innerList.addLast(1);
				// get above list
				List<Integer> above = outerList.get(i - 2);
				// loop to add elements that are between first and last elements
				for (int j = 1; j <= i - 2; j++){
					// find two elements from above list
					int firstElement = above.get(j - 1);
					int secondElement = above.get(j);
					innerList.add(j, firstElement +  secondElement);
				}
			}

			// add each row to result
			outerList.add(innerList);
			// erase inner list for next loop
			innerList = new ArrayList<>();
		}

		return outerList.get(rowIndex);
	}
}