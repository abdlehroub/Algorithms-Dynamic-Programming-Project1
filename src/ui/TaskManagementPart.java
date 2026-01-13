package ui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;

public class TaskManagementPart extends Card {
	private Button addBtn;
	private Button updateBtn;
	private Button deleteBtn;
	private TasksTable uploadedTv;
	private TextField searchTf;
	private RadioButton nameRb;
	private RadioButton reqHoursRb;
	private RadioButton prodValueRb;

	public TaskManagementPart() {
		// The part of table view that displays all uploaded tasks
		this.setVisible(false);

		Label uploadedL = new Label("Uploaded Tasks");
		uploadedL.getStyleClass().add("card-title");

		uploadedTv = new TasksTable(false);

//				----------------------------------------------------

		searchTf = new TextField();
		searchTf.getStyleClass().add("text-field-modern");
		searchTf.setPrefWidth(900);
		searchTf.setPromptText("Search");

		ToggleGroup groub = new ToggleGroup();
		nameRb = new RadioButton("Name ");
		nameRb.setToggleGroup(groub);
		nameRb.setSelected(true);
		reqHoursRb = new RadioButton("Required Hours");
		reqHoursRb.setToggleGroup(groub);
		prodValueRb = new RadioButton("Productivity Value");
		prodValueRb.setToggleGroup(groub);
		HBox filterHb = new HBox();
		filterHb.setSpacing(150);
		HBox radioHb = new HBox();
		radioHb.getChildren().addAll(nameRb, reqHoursRb, prodValueRb);
		filterHb.getChildren().addAll(searchTf, radioHb);

//				----------------------------------------------------

		// The part of tasks management (Add, Update, Delete )
		addBtn = new Button("➕ Add Task");
		addBtn.getStyleClass().add("modern-button");

		updateBtn = new Button("🖍 Update Task");
		updateBtn.getStyleClass().add("modern-button");

		deleteBtn = new Button("🗑 Delete Task");
		deleteBtn.getStyleClass().add("modern-button");

		HBox taskManageHb = new HBox();
		taskManageHb.setSpacing(20);
		taskManageHb.setAlignment(Pos.CENTER);
		taskManageHb.getChildren().addAll(addBtn, updateBtn, deleteBtn);

		this.getChildren().addAll(uploadedL, filterHb, uploadedTv, taskManageHb);
	}

	public Button getAddBtn() {
		return addBtn;
	}

	public void setAddBtn(Button addBtn) {
		this.addBtn = addBtn;
	}

	public Button getUpdateBtn() {
		return updateBtn;
	}

	public void setUpdateBtn(Button updateBtn) {
		this.updateBtn = updateBtn;
	}

	public Button getDeleteBtn() {
		return deleteBtn;
	}

	public void setDeleteBtn(Button deleteBtn) {
		this.deleteBtn = deleteBtn;
	}

	public TasksTable getUploadedTv() {
		return uploadedTv;
	}

	public void setUploadedTv(TasksTable uploadedTv) {
		this.uploadedTv = uploadedTv;
	}

	public TextField getSearchTf() {
		return searchTf;
	}

	public RadioButton getNameRb() {
		return nameRb;
	}

	public void setNameRb(RadioButton nameRb) {
		this.nameRb = nameRb;
	}

	public RadioButton getReqHoursRb() {
		return reqHoursRb;
	}

	public void setReqHoursRb(RadioButton reqHoursRb) {
		this.reqHoursRb = reqHoursRb;
	}

	public RadioButton getProdValueRb() {
		return prodValueRb;
	}

	public void setProdValueRb(RadioButton prodValueRb) {
		this.prodValueRb = prodValueRb;
	}

	public void setSearchTf(TextField searchTf) {
		this.searchTf = searchTf;
	}

}
