import java.util.Objects;

public class TreeNode
{
	int val;
	TreeNode left;
	TreeNode right;
	TreeNode(){}

	TreeNode(int val)
	{
		this.val = val;
	}

	TreeNode(int val, TreeNode left, TreeNode right)
	{
		this.val = val;
		this.left = left;
		this.right = right;
	}

	@Override
	public boolean equals(Object object)
	{
		if (!(object instanceof TreeNode))
			return false;
		TreeNode node = (TreeNode) object;

		if  (this.val != node.val)
			return false;

		return Objects.equals(this.left, node.left) && Objects.equals(this.right, node.right);
	}
}
