public class Solution
{
	public String longestCommonPrefix(String[] strs)
	{
		// handle specific case
		if (strs.length == 0 || strs == null) return "";

		// assume first word is the smallest word
		// find real smallest word in array
		int minLen = strs[0].length();
		for (String str : strs)
			minLen = Math.min(minLen, str.length());

		// maximum of exitIndex is length of smallest word
		int exitIndex = minLen;

		// loop according to smallest word length
		for (int i = 0; i < minLen; i++)
		{
			// find character of first word at that index
			char c = strs[0].charAt(i);

			// loop for all word in array of words
			// to check all word have this character
			for (String str : strs)
			{
				if (str.charAt(i) != c)
					return strs[0].substring(0, i);
			}
		}

		// return longest possible common prefix
		return strs[0].substring(0, exitIndex);
	}
}
