package ui;

import application.MyList;
import application.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TaskForm extends Stage {
	private TextField titleField;
	private Spinner<Double> timeField;
	private Spinner<Double> prodValueField;
	private Button saveButton;
	private Button cancelButton;

	public TaskForm(Task task, MyList<Task> tasksList, boolean isUpdate) {
		// إعداد الستايل والمحتوى
		VBox root = new VBox(10);
		root.setPadding(new Insets(10));

		Label formTitleL = new Label(isUpdate ? "🖍  Update Task" : "➕  Add Task");
		formTitleL.getStyleClass().add("card-title");
		Label formDescL = new Label(isUpdate ? "Add new task to your tasks.\r\n" : "Update the selected task.\r\n");
		formDescL.getStyleClass().add("subtitle-dark");

		Card formCard = new Card();

		VBox LabelVb = new VBox();
		Label nameL = new Label("Name");
		Label timeL = new Label("Time Required");
		Label prodL = new Label("Productivity Value");
		LabelVb.setSpacing(35);
		LabelVb.getChildren().addAll(nameL, timeL, prodL);

		VBox filedsVb = new VBox();
		filedsVb.setSpacing(10);

		titleField = new TextField();
		titleField.setPromptText("Task Title");
		titleField.getStyleClass().add("text-field-modern");

		timeField = new Spinner<Double>();
		prodValueField = new Spinner<Double>();
		modifySpinner(timeField);
		modifySpinner(prodValueField);

		HBox buttonHB = new HBox();
		saveButton = new Button(isUpdate ? "Update Task" : "Add Task");
		cancelButton = new Button("Cancel");
		buttonHB.setSpacing(10);
		buttonHB.getChildren().addAll(saveButton, cancelButton);

		// إذا تعديل، نعبي الحقول بالبيانات القديمة
		if (isUpdate && task != null) {
			titleField.setText(task.getName());
			timeField.getValueFactory().setValue(task.getTimeReq());
			prodValueField.getValueFactory().setValue(task.getProductivityValue());
		}

		saveButton.setOnAction(e -> {
			if (isUpdate) {
				task.setName(titleField.getText());
				task.setTimeReq(timeField.getValue());
				task.setProductivityValue(prodValueField.getValue());
			} else {
				Task newTask = new Task(titleField.getText(), timeField.getValue(), prodValueField.getValue());
				tasksList.add(newTask);
			}
			this.close();
		});

		cancelButton.setOnAction(e -> this.close());

		filedsVb.getChildren().addAll(titleField, timeField, prodValueField);
		HBox formHb = new HBox();
		formHb.setSpacing(20);
		formHb.getChildren().addAll(LabelVb, filedsVb);
		formCard.getChildren().addAll(formTitleL, formDescL, formHb, buttonHB);
		root.getChildren().addAll(formCard);
		Scene scene = new Scene(root, 500, 315);
		scene.getStylesheets().add(getClass().getResource("/application/style.css").toExternalForm());
		this.setScene(scene);
		this.setTitle(isUpdate ? "Update Task" : "Add Task");
		this.initModality(Modality.APPLICATION_MODAL); // يمنع التفاعل مع النافذة الرئيسية
		this.setResizable(false);
	}

	public void modifySpinner(Spinner<Double> sp) {
		sp.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.5, Integer.MAX_VALUE, 1));
		sp.setEditable(true);
		sp.setPrefWidth(200);
		// Block Any Invalid Input
		sp.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
			if (!newValue.matches("\\d*") || (newValue.matches("\\d*") && Integer.parseInt(newValue) < 1)) {
				sp.getEditor().setText(oldValue);
			} else {
				sp.getValueFactory().setValue(Double.parseDouble(newValue));
			}
		});
		sp.getStyleClass().add("modern-spinner");
	}
}
