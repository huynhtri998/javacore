package dataStructure.tree;

import java.util.ArrayList;

public class TreeNode {
    String value;
    ArrayList<TreeNode> children;

    TreeNode(String value) {
        this.value = value;
        children = new ArrayList<TreeNode>();
    }

    public void addNode(TreeNode treeNode){
        this.children.add(treeNode);
    }
}
