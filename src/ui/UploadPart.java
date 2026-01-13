package ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class UploadPart extends Card {
	private Button uploadFileBtn;
	public UploadPart() {
		// Upload card to upload file has the tasks

		Label uploadL = new Label("📤   Upload Tasks File");
		uploadL.getStyleClass().add("card-title");
		Label uploadDescL = new Label(
				" Upload a text file containing tasks in the format: Task Name, Time Required (hours), Productivity Value\n\n");
		uploadDescL.getStyleClass().add("subtitle-dark");

		uploadFileBtn = new Button("📤   Choose File (tasks.txt)");
		uploadFileBtn.getStyleClass().add("button");

		TextArea fileFormatTa = new TextArea();
		infoBox(fileFormatTa,
				"📄 File Format:\n\n" + "Task Name, Time (hours), Productivity Value\n\n" + "Example:\n"
						+ "Email responses, 1, 10\n" + "Project planning, 3, 40\n" + "Client meeting, 2, 35\n"
						+ "Code review, 1.5, 25",
				200, 800);
		fileFormatTa.setMinHeight(200);

		this.getChildren().addAll(uploadL, uploadDescL, uploadFileBtn, fileFormatTa);
	}

	public void infoBox(TextArea ta, String content, double height, double width) {
		/*
		 * This is Function to Give the info boxes the style and sizes, built to reduce
		 * the number of lines written.
		 */
		ta.setText(content);
		ta.setEditable(false);
		ta.setWrapText(true);
		ta.getStyleClass().add("info-box");
		ta.setMaxHeight(height);
		ta.setPrefWidth(width);
	}
	public Button getUploadFileBtn() {
		return uploadFileBtn;
	}
}
