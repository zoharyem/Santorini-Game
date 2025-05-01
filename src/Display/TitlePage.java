package Display;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TitlePage {
    private boolean toPlay = false;
    private final JFrame titlePage = new JFrame("Title Page");

    public TitlePage() {
        this.setPage();
    }

    private void setPage() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 300;
        c.gridy = 300;
        panel.add(new JLabel("Let's Play SANTORINI!"),c);
        JButton button = new JButton("Play!");
        button.addActionListener(new playListener(this));
        c.gridx = 300;
        c.gridy = 500;
        panel.add(button,c);
        this.titlePage.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });
        this.titlePage.setSize(600,600);
        this.titlePage.add(panel);
        this.titlePage.setVisible(true);
    }

    public void waitToPlay() {
        while (!this.toPlay) {
            //printing to console makes this work.
            System.out.print("");
        }
        this.titlePage.setVisible(false);
    }

    public void play() {
        this.toPlay = true;
    }

    private static class playListener implements ActionListener {
        private final TitlePage page;
        public playListener(TitlePage page) {
            this.page = page;
        }
        @Override
        public void actionPerformed(ActionEvent e)
        {
            this.page.play();
        }
    }


}