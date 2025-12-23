package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class tictactoe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;
    JLabel status;

    public tictactoe() {
        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        status = new JLabel("Player X Turn", JLabel.CENTER);
        status.setFont(new Font("Arial", Font.BOLD, 20));
        add(status, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        add(panel, BorderLayout.CENTER);

        JButton reset = new JButton("Restart");
        reset.addActionListener(e -> resetGame());
        add(reset, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (!button.getText().equals("")) return;

        if (playerX) {
            button.setText("X");
            status.setText("Player O Turn");
        } else {
            button.setText("O");
            status.setText("Player X Turn");
        }

        if (checkWin()) {
            JOptionPane.showMessageDialog(this,
                    (playerX ? "Player X Wins!" : "Player O Wins!"));
            resetGame();
        } else if (isDraw()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        }

        playerX = !playerX;
    }

    boolean checkWin() {
        int[][] winCombos = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };

        for (int[] combo : winCombos) {
            if (!buttons[combo[0]].getText().equals("") &&
                buttons[combo[0]].getText().equals(buttons[combo[1]].getText()) &&
                buttons[combo[1]].getText().equals(buttons[combo[2]].getText())) {
                return true;
            }
        }
        return false;
    }

    boolean isDraw() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    void resetGame() {
        for (JButton button : buttons) {
            button.setText("");
        }
        playerX = true;
        status.setText("Player X Turn");
    }

    public static void main(String[] args) {
        new tictactoe();
    }
}
