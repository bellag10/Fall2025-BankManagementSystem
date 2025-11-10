package edu.utsa.cs3443.bankmanagementsystemfx;

import edu.utsa.cs3443.bankmanagementsystemfx.model.Bank;
import edu.utsa.cs3443.bankmanagementsystemfx.model.Teller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    private Stage stage;
    private Bank myBank;

    @FXML
    private Label loginFailedLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameTextbox;

    @FXML
    void loginButtonClicked(ActionEvent event) {

        myBank = Bank.getBankInstance();
        String username = usernameTextbox.getText();
        String password = passwordField.getText();


        //If username or password are empty
        if(username.isEmpty() || password.isEmpty()) {
            loginFailedLabel.setText("Username or password is empty.");
        }
        else {
            Teller teller = myBank.findTeller(username, password);
            if(teller == null) {
                loginFailedLabel.setText("Enter valid username and password.");
            }
            else {
                login(teller);
            }
        }
    }

    private void login(Teller teller) {
        myBank.setCurrentTeller(teller);
        //Load the BankController and bank-view.fxml
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("bank-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            BankController bankController = fxmlLoader.getController();
            bankController.setStage(this.stage);
            this.stage.setScene(scene);
            this.stage.show();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }


}
