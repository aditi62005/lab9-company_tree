// CompanyTreeDriver.java
public class CompanyTreeDriver {
    public static void main(String[] args) {
        GeneralTreeNode ceo = new GeneralTreeNode("CEO");
        GeneralTreeNode vpSales = new GeneralTreeNode("VP of Sales");
        GeneralTreeNode vpEng = new GeneralTreeNode("VP of Engineering");
        ceo.addChild(vpSales);
        ceo.addChild(vpEng);

        GeneralTreeNode salesNA = new GeneralTreeNode("Sales Manager (NA)");
        GeneralTreeNode salesEU = new GeneralTreeNode("Sales Manager (EU)");
        vpSales.addChild(salesNA);
        vpSales.addChild(salesEU);

        GeneralTreeNode devLead = new GeneralTreeNode("Dev Team Lead");
        GeneralTreeNode qaLead = new GeneralTreeNode("QA Team Lead");
        vpEng.addChild(devLead);
        vpEng.addChild(qaLead);

        GeneralTreeNode dev1 = new GeneralTreeNode("Developer 1");
        GeneralTreeNode dev2 = new GeneralTreeNode("Developer 2");
        devLead.addChild(dev1);
        devLead.addChild(dev2);

        System.out.println("— Preorder —");
        ceo.traversePreorder();

        System.out.println("\n— Postorder —");
        ceo.traversePostorder();
    }
}
