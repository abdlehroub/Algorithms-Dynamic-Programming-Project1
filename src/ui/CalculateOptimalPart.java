package ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CalculateOptimalPart extends Card {
	private Spinner<Double> numberSpinner;
	private Button calcOptimalBtn;

	public CalculateOptimalPart() {
		this.setVisible(false);

		Label calcOptimalL = new Label("🛠   Calculate Optimal Solution");
		calcOptimalL.getStyleClass().add("card-title");

		Label calcOptimalDescL = new Label(
				"Enter your available time and click calculate to find the best task combination\r\n");
		calcOptimalDescL.getStyleClass().add("subtitle-dark");

		Label inputL = new Label(" Total Available Time (hours)");
		inputL.getStyleClass().add("input-label");

		// Spinner To Select the Total Of Hours
		numberSpinner = new Spinner<>();
		numberSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.5, Integer.MAX_VALUE, 1));
		numberSpinner.setEditable(true);
		// Block Any Invalid Input
		numberSpinner.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
			if (newValue.isEmpty())
				return;

			try {
				double value = Double.parseDouble(newValue);
				if (value < 0 || (value * 2) % 1 != 0) {
					numberSpinner.getEditor().setText(oldValue);
				} else {
					numberSpinner.getValueFactory().setValue(value);
				}
			} catch (NumberFormatException e) {
				numberSpinner.getEditor().setText(oldValue);
			} catch (NullPointerException e) {
				numberSpinner.getEditor().setText(0.5 + "");
			}
		});

		numberSpinner.getStyleClass().add("modern-spinner");
		numberSpinner.setPrefWidth(1200);

		calcOptimalBtn = new Button("🚀   Calculate");
		calcOptimalBtn.getStyleClass().add("modern-button");
		calcOptimalBtn.setPrefHeight(35);
		calcOptimalBtn.setPrefWidth(200);

		HBox field = new HBox();
		field.setSpacing(20);
		field.getChildren().addAll(numberSpinner, calcOptimalBtn);

		VBox inputVb = new VBox();
		inputVb.getChildren().addAll(inputL, field);

		this.getChildren().addAll(calcOptimalL, calcOptimalDescL, inputVb);
	}

	public Spinner<Double> getNumberSpinner() {
		return numberSpinner;
	}

	public void setNumberSpinner(Spinner<Double> numberSpinner) {
		this.numberSpinner = numberSpinner;
	}

	public Button getCalcOptimalBtn() {
		return calcOptimalBtn;
	}

	public void setCalcOptimalBtn(Button calcOptimalBtn) {
		this.calcOptimalBtn = calcOptimalBtn;
	}

}
