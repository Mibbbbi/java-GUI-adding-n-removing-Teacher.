//class for customizing the labels for GUI
import javax.swing.*;
import java.awt.*;
// for custom label in the program
public class MyLabel extends JLabel {

    public MyLabel(String text){
        super(text);
        labelDesign();
    }
    //fixing the font and the color for all labels in the program.
    public void labelDesign(){
        setFont(new Font("arial",Font.BOLD,13));
        setForeground(new Color(7, 7, 42));
    }

}
