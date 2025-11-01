//import javax.swing.*;

import src.Controllers.CrapsController;
import src.model.crapsModel;
import src.view.crapsView;

public class crapsMain {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            crapsModel model = new crapsModel();
            crapsView view = new crapsView();
            new CrapsController(model, view);
            view.setVisible(true);
        });
    }
}



