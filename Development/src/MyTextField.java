//class for customizing the labels for text fields
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
//custom text field in my program
public class MyTextField extends JTextField {

    public MyTextField(int col){
        super(col);
        //setting up the border of the text field with thickness and rounded corners.
        setBorder(new LineBorder(Color.BLACK,2,true));
    }
}
