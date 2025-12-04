//class for customizing the labels for Table
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
// for custom JTable
public class MyTable extends JTable {
    public MyTable(Object[][] data,Object[] column){
        super(data,column);
        // setting border with thickness 2 and new color
        setBorder(new LineBorder(new Color(94, 0, 0),2));
        // setting fixed size to the table.
        setPreferredScrollableViewportSize(new Dimension(1200,200));
    }
}
