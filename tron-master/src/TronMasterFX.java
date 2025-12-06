import javafx.application.Application;
import javafx.stage.Stage;
import controller.AppController;

public class TronMasterFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        AppController appController = new AppController(primaryStage);
        appController.showMainMenu();  // 启动时先显示主菜单
    }

    public static void main(String[] args) {
        launch(args);
    }
}
