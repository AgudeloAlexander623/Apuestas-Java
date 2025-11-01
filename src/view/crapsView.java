package src.view;

import javax.swing.*;
import java.awt.*;

public class crapsView extends JFrame {
    // Panels
    JPanel mainPanel;
    CardLayout cards;

    // Components for menu
    JPanel menuPanel;
    JButton startButton;
    JButton rulesButton;
    JButton exitButton;

    // Components for game table
    JPanel gamePanel;
    JLabel lblBalance;
    JLabel lblPoint;
    JLabel lblLastRoll;
    JLabel lblRounds;
    JTextArea taLog;
    JButton btnComeOut;
    JButton btnRoll;
    JButton btnNewRound;
    JButton btnAbandon;
    JSpinner spBet;

    // Components for rules/about
    JPanel rulesPanel;
    JTextArea taRules;
    JButton backToMenu;

    public crapsView() {
        setTitle("Mini Proyecto - Craps");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        cards = new CardLayout();
        mainPanel = new JPanel(cards);

        buildMenuPanel();
        buildGamePanel();
        buildRulesPanel();

        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(gamePanel, "GAME");
        mainPanel.add(rulesPanel, "RULES");

        add(mainPanel);
        cards.show(mainPanel, "MENU");
    }

    private void buildMenuPanel() {
        menuPanel = new JPanel(new BorderLayout());
        JLabel title = new JLabel("<html><h1 style='text-align:center'>Juego de Craps</h1></html>", SwingConstants.CENTER);
        menuPanel.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(3,1,10,10));
        startButton = new JButton("Iniciar Partida");
        rulesButton = new JButton("Reglas / Acerca");
        exitButton = new JButton("Salir");

        center.add(startButton);
        center.add(rulesButton);
        center.add(exitButton);

        JPanel wrapper = new JPanel();
        wrapper.add(center);
        menuPanel.add(wrapper, BorderLayout.CENTER);
    }

    private void buildGamePanel() {
        gamePanel = new JPanel(new BorderLayout(8,8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblBalance = new JLabel("Saldo: $0.00");
        lblPoint = new JLabel("Punto: -");
        lblLastRoll = new JLabel("Último tiro: -");
        lblRounds = new JLabel("Rondas jugadas: 0");
        top.add(lblBalance);
        top.add(Box.createHorizontalStrut(20));
        top.add(lblPoint);
        top.add(Box.createHorizontalStrut(20));
        top.add(lblLastRoll);
        top.add(Box.createHorizontalStrut(20));
        top.add(lblRounds);

        gamePanel.add(top, BorderLayout.NORTH);

        taLog = new JTextArea(12,40);
        taLog.setEditable(false);
        JScrollPane sp = new JScrollPane(taLog);
        gamePanel.add(sp, BorderLayout.CENTER);

        JPanel control = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        control.setBorder(BorderFactory.createTitledBorder("Controles"));

        control.add(new JLabel("Apuesta: $"));
        spBet = new JSpinner(new SpinnerNumberModel(1.0, 1.0, 1000.0, 1.0));
        control.add(spBet);

        btnComeOut = new JButton("Tiro de salida");
        btnRoll = new JButton("Lanzar (si hay punto)");
        btnNewRound = new JButton("Nueva ronda");
        btnAbandon = new JButton("Abandonar juego");

        control.add(btnComeOut);
        control.add(btnRoll);
        control.add(btnNewRound);
        control.add(btnAbandon);

        gamePanel.add(control, BorderLayout.SOUTH);
    }

    private void buildRulesPanel() {
        rulesPanel = new JPanel(new BorderLayout());
        taRules = new JTextArea();
        taRules.setEditable(false);
        taRules.setLineWrap(true);
        taRules.setWrapStyleWord(true);

        String rulesText =
            "Reglas del Craps (resumen):\n\n" +
            "1) El objetivo del juego es predecir el valor de los dados en el lanzamiento de salida (come-out) o en rondas posteriores.\n" +
            "2) Tiro de salida: si sale 7 u 11, el jugador gana. Si sale 2,3,12 (craps), el jugador pierde.\n" +
            "3) Si en el tiro de salida sale 4,5,6,8,9 u 10, ese número se convierte en el 'punto'.\n" +
            "   - Con punto establecido, el jugador sigue lanzando:\n" +
            "     * Si obtiene el punto antes de sacar 7 -> gana.\n" +
            "     * Si sale 7 antes del punto -> pierde.\n" +
            "4) En esta implementación hay saldo inicial (por defecto $100). Antes de cada ronda colocas una apuesta.\n" +
            "   - Ganancia/pérdida simplificada: gana 1:1 (se suma la apuesta); si pierde, se resta la apuesta.\n" +
            "5) Puedes jugar tantas rondas como quieras y abandonar en cualquier momento con el botón 'Abandonar juego'.\n\n" +
            "Controles en la interfaz:\n" +
            "- 'Tiro de salida': realiza el come-out roll.\n" +
            "- 'Lanzar (si hay punto)': lanzar dados durante la fase de punto.\n" +
            "- 'Nueva ronda': reinicia el punto y te permite volver a apostar.\n" +
            "- 'Abandonar juego': termina la partida.\n\n" +
            "Notas: Esta versión es educativa y simplifica los pagos y las apuestas para enfocarse en la mecánica del juego.";

        taRules.setText(rulesText);
        rulesPanel.add(new JScrollPane(taRules), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backToMenu = new JButton("Volver al menú");
        bottom.add(backToMenu);
        rulesPanel.add(bottom, BorderLayout.SOUTH);
    }

    // Métodos auxiliares para actualizar la vista
    public void showCard(String name) { cards.show(mainPanel, name); }
    public void setBalance(double b) { lblBalance.setText(String.format("Saldo: $%.2f", b)); }
    public void setPointDisplay(int p) { lblPoint.setText("Punto: " + (p==0 ? "-" : p)); }
    public void appendLog(String s) { taLog.append(s + "\n"); taLog.setCaretPosition(taLog.getDocument().getLength()); }
    public void setLastRoll(int r) { lblLastRoll.setText("Último tiro: " + (r==0 ? "-" : r)); }
    public void setRounds(int r) { lblRounds.setText("Rondas jugadas: " + r); }

    // Getters para componentes que el controller usará
    public JButton getStartButton() { return startButton; }
    public JButton getRulesButton() { return rulesButton; }
    public JButton getExitButton() { return exitButton; }
    public JButton getBtnComeOut() { return btnComeOut; }
    public JButton getBtnRoll() { return btnRoll; }
    public JButton getBtnNewRound() { return btnNewRound; }
    public JButton getBtnAbandon() { return btnAbandon; }
    public JSpinner getSpBet() { return spBet; }
    public JButton getBackToMenu() { return backToMenu; }
}
