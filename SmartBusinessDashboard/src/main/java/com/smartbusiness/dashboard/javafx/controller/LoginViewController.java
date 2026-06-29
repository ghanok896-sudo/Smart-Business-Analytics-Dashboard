package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginViewController {
	@FXML
	private TextField username;
	@FXML
	private PasswordField password;
	@FXML
	private Label message;

	@FXML
	public void login() {
		String user = username.getText();
		String pass = password.getText();
		if (user.equals("admin") && pass.equals("admin123")) {
			try {
				FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
				Scene scene = new Scene(loader.load());
				Stage stage = (Stage) username.getScene().getWindow();
				stage.setScene(scene);
				stage.setTitle("Smart Business Analytics Dashboard");
				stage.show();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			message.setText("Invalid Username or Password");
		}
	}
}