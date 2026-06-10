import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
MORE TO DO:
Images?
More unique upgrades!
Move the cookie button to the middle.
Add grandmas somewhere.
 */

public class GUI implements ActionListener {
    JFrame frame;
    JPanel buttonPanel;
    JPanel textPanel;
    JPanel fillerPanel;
    JLabel label;
    JLabel upgrade1Cost;
    JLabel upgrade2Cost;
    JButton cookieButton;
    JButton upgradeButton1;
    JButton upgradeButton2;
    JButton SuperchargedUpgradeButton;
    Game game;
    ActionListener guiUpdate;
    Timer updateTimer;


    public GUI() {
        game = new Game();
        frame = new JFrame(); //OUR WINDOW
        buttonPanel = new JPanel();
        textPanel = new JPanel();
        fillerPanel = new JPanel();
        label = new JLabel("El cookies: ");
        upgrade1Cost = new JLabel("El cost 2 upgrade: " + game.upgrade1Cost);
        upgrade2Cost = new JLabel("El cost 2 upgrade: " + game.upgrade2Cost);
        cookieButton = new JButton("Click here 4 Cookie!");
        upgradeButton1 = new JButton("The upgrader!");
        upgradeButton2 = new JButton( "Ze slow cooker 2000!");
        SuperchargedUpgradeButton = new JButton( "Supercharged upgrade button! WOAH!");
        cookieButton.setBackground(Color.GREEN);
        upgradeButton1.setBackground(Color.ORANGE);
        upgradeButton2.setBackground(Color.RED);
        SuperchargedUpgradeButton.setBackground(Color.PINK);
        cookieButton.addActionListener(e -> {
            game.cookieClick();
            label.setText("El cookies: " + game.cookieCounter);
        });
        upgradeButton1.addActionListener(e -> game.upgradeButton1());
        upgradeButton2.addActionListener(e -> game.upgradeButton2());

        //panel elements
        buttonPanel.add(cookieButton);
        buttonPanel.add(upgradeButton1);
        buttonPanel.add(upgradeButton2);
        textPanel.add(label);
        textPanel.add(upgrade1Cost);
        textPanel.add(upgrade2Cost);
        //panel properties
        buttonPanel.setSize(400,100);
        buttonPanel.setBackground(Color.BLUE);
        buttonPanel.setLayout(new GridLayout(1,4));
        textPanel.setSize(400,100);
        textPanel.setBackground(Color.BLUE);
        textPanel.setLayout(new GridLayout(1,4));
        fillerPanel.setBackground(Color.BLUE);

        frame.add(buttonPanel,BorderLayout.NORTH);
        fillerPanel.add(textPanel,BorderLayout.NORTH);
        frame.add(fillerPanel,BorderLayout.CENTER);
        //frame properties
        frame.setBackground(Color.GREEN);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setVisible(true);

        //timer go here
        guiUpdate = new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("El cookies: " + game.cookieCounter);
                upgrade1Cost.setText("El cost 2 upgrade: " + game.upgrade1Cost);
                upgrade2Cost.setText("El cost 2 upgrade: " + game.upgrade2Cost);
                if (game.cookieCounter >= 200) {
                    buttonPanel.add(SuperchargedUpgradeButton);
                }
            }
        };
        updateTimer = new Timer(250, guiUpdate);
        updateTimer.start();
    }


    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
