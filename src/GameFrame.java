import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        this.add(new GamePanel());
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack(); // Ajuste la taille du JFrame à la taille du panneau de jeu
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new GameFrame(); // Crée une nouvelle instance de GameFrame
    }
}
