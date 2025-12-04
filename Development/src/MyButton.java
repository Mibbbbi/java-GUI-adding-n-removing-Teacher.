//class for customizing the labels for Buttons
import javax.swing.*;
import javax.swing.event.MouseInputAdapter;
import java.awt.*;
import java.awt.event.MouseEvent;
// for custom button
public class MyButton extends JButton {
    private Color hoverBackgroundColor;
    private Color pressedBackgroundColor;
    // most action are performed while constructor is called
    public MyButton(String text){
        super(text);
        setPreferredSize(new Dimension(150,25));
        buttonSettings();
    }
    //method for grouping the settings
    private void buttonSettings(){
        setBorderPainted(true);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(true);
        setBackground(new Color(147, 224, 222));

        hoverBackgroundColor = Color.CYAN;
        pressedBackgroundColor = new Color(24, 44, 121);
        //adding click, hover, hover-end events to the buttons.
        addMouseListener(new MouseInputAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setBackground(pressedBackgroundColor);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverBackgroundColor);
            }
            @Override
            public void mouseExited(MouseEvent e){
                setBackground(new Color(147, 224, 222));
            }
        });
    }
}
