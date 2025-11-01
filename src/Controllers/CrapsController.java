package src.Controllers;


import javax.swing.*;

import src.model.crapsModel;
import src.model.crapsModel.Result;
import src.view.crapsView;

//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;

public class CrapsController {
    private crapsModel model;
    private crapsView view;

    public CrapsController(crapsModel m, crapsView v) {
        this.model = m;
        this.view = v;
        setupView();
        setupListeners();
    }

    private void setupView() {
        view.setBalance(model.getPlayerBalance());
        view.setPointDisplay(model.getPoint());
        view.setLastRoll(0);
        view.setRounds(model.getRoundsPlayed());
        view.appendLog("Bienvenido al juego de Craps. Saldo inicial: $" + String.format("%.2f", model.getPlayerBalance()));
    }

    private void setupListeners() {
        view.getStartButton().addActionListener(e -> {
            view.showCard("GAME");
            model.newRoundReset();
            view.appendLog("Comienza la partida. Coloca tu apuesta y presiona 'Tiro de salida'.");
        });

        view.getRulesButton().addActionListener(e -> view.showCard("RULES"));
        view.getExitButton().addActionListener(e -> System.exit(0));
        view.getBackToMenu().addActionListener(e -> view.showCard("MENU"));

        view.getBtnComeOut().addActionListener(e -> {
            double bet = (Double)view.getSpBet().getValue();
            if (bet <= 0) { JOptionPane.showMessageDialog(view, "Apuesta inválida."); return; }
            model.setCurrentBet(bet);
            Result res = model.playComeOut();
            view.setLastRoll(res.value);
            view.setPointDisplay(model.getPoint());
            model.applyResult(res);
            view.setBalance(model.getPlayerBalance());
            view.setRounds(model.getRoundsPlayed());
            view.appendLog(model.getLastMessage() + String.format(" | Apuesta: $%.2f", bet));
            checkBankruptcy();
        });

        view.getBtnRoll().addActionListener(e -> {
            if (!model.isRoundActive()) {
                JOptionPane.showMessageDialog(view, "No hay punto. Realiza primero el tiro de salida.");
                return;
            }
            Result res = model.rollAfterPoint();
            view.setLastRoll(res.value);
            model.applyResult(res);
            view.setBalance(model.getPlayerBalance());
            view.setPointDisplay(model.getPoint());
            view.setRounds(model.getRoundsPlayed());
            view.appendLog(model.getLastMessage() + String.format(" | Apuesta: $%.2f", model.getCurrentBet()));
            checkBankruptcy();
        });

        view.getBtnNewRound().addActionListener(e -> {
            model.newRoundReset();
            view.setPointDisplay(model.getPoint());
            view.appendLog("Nueva ronda. Coloca tu apuesta.");
        });

        view.getBtnAbandon().addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(view, "¿Deseas abandonar la partida? Se cerrará la aplicación.", "Abandonar juego", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                view.appendLog("Jugador abandonó. Saldo final: $" + String.format("%.2f", model.getPlayerBalance()));
                System.exit(0);
            }
        });
    }

    private void checkBankruptcy() {
        if (model.getPlayerBalance() <= 0) {
            view.appendLog("Te quedaste sin saldo. Fin del juego.");
            JOptionPane.showMessageDialog(view, "Te quedaste sin saldo. El juego terminará.");
            System.exit(0);
        }
    }
}
