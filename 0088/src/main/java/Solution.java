import java.util.Arrays;

public class Solution
{
	int[] nums1;
	public void merge(int[] nums1, int m, int[] nums2, int n)
	{
		int j = 0;
		this.nums1 = nums1;

		for (int i = m; i < m + n; i++) {
			this.nums1[i] = nums2[j];
			j++;
		}

		Arrays.sort(this.nums1);
	}

	public int[] result()
	{
		return nums1;
	}
}
