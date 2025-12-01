/*
 * This class creates an interface to test out Bitset operations. It contains a 
 * main function to start the interface.
 * 
 * @author Daniel Kollar-Gasiewski
 */
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TestSetsSwing {
    private static JFrame bitsetPanel;
    private static GridBagLayout gbLayout;
    private static GridBagConstraints gbConstraints;

    public static void main(String[] args) {
        Bitset setA = new Bitset (16);
        Bitset setB = new Bitset (8);

        // create component to display options
        bitsetPanel = new JFrame("Bitset Test");
        gbLayout = new GridBagLayout();
        bitsetPanel.setLayout(gbLayout);
        gbConstraints = new GridBagConstraints();
        gbConstraints.fill = GridBagConstraints.BOTH;

        JLabel setALabel = new JLabel();
        setALabel.setText("Set A Values: ");
        addComponent(setALabel, 0, 0, 0, 0, 1, 1);
        
        JTextArea setAText = new JTextArea();
        setAText.setToolTipText("Enter integers of value < 16, place a space in between each value");
        addComponent(setAText, 1, 0, 0, 1, 1, 1);

        JLabel setAValues = new JLabel();
        setAValues.setText("Set A: " + setA.toString());
        
        JLabel setACardinality = new JLabel();
        setACardinality.setText("cardinality: " + String.valueOf(setA.cardinality()));

        JButton setAButton = new JButton("Enter");
        setAButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setA.clear();
                String setValues = setAText.getText();
                if (!setValues.isBlank()) {
                    String[] valuesArray = setValues.split(" ");
                    for (String value: valuesArray) {
                        setA.include(Integer.parseInt(value));
                    }
                }
                setACardinality.setText("cardinality: " +  String.valueOf(setA.cardinality()));
                setAValues.setText("Set A: " + setA.toString());
            }
        });
        addComponent(setAButton, 0, 0, 0, 2, 1, 1);

        addComponent(setAValues, 1, 0, 1, 0, 1, 2);
        addComponent(setACardinality, 0, 0, 1, 2, 1, 1);

        JLabel setBLabel = new JLabel();
        setBLabel.setText("Set B Values: ");
        addComponent(setBLabel, 0, 0, 2, 0, 1, 1);
        
        JTextArea setBText = new JTextArea();
        setBText.setToolTipText("Enter integers of value < 8, place a space in between each value");
        addComponent(setBText, 1, 0, 2, 1, 1, 1);

        JLabel setBValues = new JLabel();
        setBValues.setText("Set B: " + setB.toString());
        
        JLabel setBCardinality = new JLabel();
        setBCardinality.setText("cardinality: " + String.valueOf(setB.cardinality()));

        JButton setBButton = new JButton("Enter");
        setBButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setB.clear();
                String setValues = setBText.getText();
                if (!setValues.isBlank()) {
                    String[] valuesArray = setValues.split(" ");
                    for (String value: valuesArray) {
                        setB.include(Integer.parseInt(value));
                    }
                }
                setBCardinality.setText("cardinality: " +  String.valueOf(setB.cardinality()));
                setBValues.setText("Set B: " + setB.toString());
            }
        });
        addComponent(setBButton, 0, 0, 2, 2, 1, 1);

        addComponent(setBValues, 1, 0, 3, 0, 1, 2);
        addComponent(setBCardinality, 0, 0, 3, 2, 1, 1);

        JLabel results = new JLabel();
        results.setOpaque(true);
        results.setBackground(Color.WHITE);
        results.setVerticalAlignment(SwingConstants.NORTH);

        JButton intersectionButton = new JButton("Intersection (A * B)");
        intersectionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                results.setText(setA.intersect(setB).toString()); 
            }
        });
        addComponent(intersectionButton, 1, 0, 4, 0, 1, 1);

        JButton unionButton = new JButton("Union (A + B)");
        unionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                results.setText(setA.union(setB).toString()); 
            }
        });
        addComponent(unionButton, 1, 0, 4, 1, 1, 1);


        JButton differenceButton = new JButton("Difference (A - B)");
        differenceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                results.setText(setA.difference(setB).toString()); 
            }
        });
        addComponent(differenceButton, 1, 0, 4, 2, 1, 1);


        JButton subsetButton = new JButton("Determine Subset");
        subsetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String subsetResult = "";
                subsetResult += "Set A is a subset of set B: " + setA.isSubset(setB) + ". ";
                subsetResult += "Set B is a subset of set A: " + setB.isSubset(setA) + ".";
                results.setText(subsetResult); 
            }
        });
        addComponent(subsetButton, 1, 0, 4, 3, 1, 1);

        
        addComponent(results, 1, 1, 5, 0, 1, 4);

        bitsetPanel.setSize(300, 400);
        bitsetPanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bitsetPanel.setVisible(true);
    }

    /*
     * This method adds a component to main JFrame.
     * 
     * @param c The component that will be added to the JFrame
     * @param weightx The weightx of the component
     * @param weighty The weighty of the component
     * @param y The y coordinate of the component
     * @param x The x coordinate of the component
     * @param height The height of the component
     * @param width The width of the component
     */
    private static void addComponent(Component c, int weightx, int weighty, int y, int x, int height, int width) {
        gbConstraints.weightx = weightx;
        gbConstraints.weighty = weighty;

        gbConstraints.gridx = x;
        gbConstraints.gridy = y;

        gbConstraints.gridheight = height;
        gbConstraints.gridwidth = width;

        gbLayout.setConstraints(c, gbConstraints);
        bitsetPanel.add(c);
    }
}