package src.model;

import java.util.Random;

public class crapsModel {
    private Random rand = new Random();
    private int point = 0; // 0 means no point established
    private int roundsPlayed = 0;
    private double playerBalance = 100.0; // saldo inicial por defecto
    private double currentBet = 1.0;
    private String lastMessage = "";
    private int lastRoll = 0;
    private boolean roundActive = false; // si estamos en una ronda con point establecido

    public void CrapsModel() {}

    public int rollDice() {
        int d1 = rand.nextInt(6) + 1;
        int d2 = rand.nextInt(6) + 1;
        lastRoll = d1 + d2;
        return lastRoll;
    }

    public Result playComeOut() {
        int total = rollDice();
        lastMessage = "Tiro de salida: " + total;
        if (total == 7 || total == 11) {
            roundsPlayed++;
            roundActive = false;
            lastMessage += " -> Ganaste (7/11).";
            return new Result(ResultType.WIN, total);
        } else if (total == 2 || total == 3 || total == 12) {
            roundsPlayed++;
            roundActive = false;
            lastMessage += " -> Craps: Perdiste (2,3,12).";
            return new Result(ResultType.LOSE, total);
        } else {
            point = total;
            roundActive = true;
            lastMessage += " -> Punto establecido: " + point;
            return new Result(ResultType.POINT_ESTABLISHED, total);
        }
    }

    public Result rollAfterPoint() {
        if (!roundActive) {
            lastMessage = "No hay punto activo. Realiza tiro de salida.";
            return new Result(ResultType.ERROR, lastRoll);
        }
        int total = rollDice();
        lastMessage = "Rolando con punto " + point + ": resultado " + total;
        if (total == point) {
            roundsPlayed++;
            roundActive = false;
            lastMessage += " -> Ganaste (obtuviste el punto).";
            point = 0;
            return new Result(ResultType.WIN, total);
        } else if (total == 7) {
            roundsPlayed++;
            roundActive = false;
            lastMessage += " -> Perdías (7 antes del punto).";
            point = 0;
            return new Result(ResultType.LOSE, total);
        } else {
            lastMessage += " -> Sigue la ronda.";
            return new Result(ResultType.CONTINUE, total);
        }
    }

    public void newRoundReset() {
        point = 0;
        roundActive = false;
        lastMessage = "Nueva ronda lista. Coloca tu apuesta.";
    }

    public int getPoint() { return point; }
    public boolean isRoundActive() { return roundActive; }
    public int getRoundsPlayed() { return roundsPlayed; }
    public double getPlayerBalance() { return playerBalance; }
    public void setPlayerBalance(double b) { playerBalance = b; }
    public double getCurrentBet() { return currentBet; }
    public void setCurrentBet(double b) { currentBet = b; }
    public String getLastMessage() { return lastMessage; }
    public int getLastRoll() { return lastRoll; }

    public void applyResult(Result r) {
        // Simplificación de pagos:
        // Si gana: paga 1:1 (playerBalance += bet)
        // Si pierde: pierde bet (playerBalance -= bet)
        if (r.type == ResultType.WIN) {
            playerBalance += currentBet;
        } else if (r.type == ResultType.LOSE) {
            playerBalance -= currentBet;
        }
    }

    // Result class
    public static class Result {
        public ResultType type;
        public int value;
        public Result(ResultType t, int v) { this.type = t; this.value = v; }
    }

    public enum ResultType {
        WIN, LOSE, POINT_ESTABLISHED, CONTINUE, ERROR
    }
}
