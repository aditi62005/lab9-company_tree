// GeneralTreeNode.java
import java.util.ArrayList;
import java.util.List;

public class GeneralTreeNode {
    String name;
    GeneralTreeNode parent;
    List<GeneralTreeNode> children;

    public GeneralTreeNode(String name) {
        this.name = name;
        this.parent = null;
        this.children = new ArrayList<>();
    }

    public void addChild(GeneralTreeNode child) {
        child.parent = this;
        this.children.add(child);
    }

    public void traversePreorder() {
        System.out.println(this.name);
        for (GeneralTreeNode c : children) {
            c.traversePreorder();
        }
    }

    public void traversePostorder() {
        for (GeneralTreeNode c : children) {
            c.traversePostorder();
        }
        System.out.println(this.name);
    }
}
