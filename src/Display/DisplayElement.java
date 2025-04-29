package Display;
import javax.swing.*;
interface DisplayElement {
    JPanel getPanel();
    void setPanel();
    void refresh();
}