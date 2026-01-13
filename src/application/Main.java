package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import algorithms.DPSolution;
import algorithms.GreedySolution;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import ui.CalculateOptimalPart;
import ui.Card;
import ui.InformationPart;
import ui.PrintDPTable;
import ui.TaskForm;
import ui.TaskManagementPart;
import ui.TasksTable;
import ui.UploadPart;

public class Main extends Application {

	private MyList<Task> tasksModel = new MyList<>();

	@Override
	public void start(Stage stage) {

		// Header with a title and small description
		Label titleL = new Label("Daily Task Scheduling System");
		titleL.getStyleClass().add("title");

		Label descriptionL = new Label("Optimize your productivity using Dynamic Programming (Knapsack Algorithm)");
		descriptionL.getStyleClass().add("subtitle");

		VBox headerVb = new VBox(5, titleL, descriptionL);
		headerVb.getStyleClass().add("header-box");

//		----------------------------------------------------

		// Content container has all interface components
		VBox contentVb = new VBox(25);
		contentVb.setPadding(new Insets(30));
		contentVb.getStyleClass().add("content-wrapper");

		InformationPart infoPart = new InformationPart();

//		----------------------------------------------------

		// Upload card to upload file has the tasks
		UploadPart uploadPart = new UploadPart();

//		----------------------------------------------------

		// The part of table view that displays all uploaded tasks
		TaskManagementPart taskManagmentPart = new TaskManagementPart();

//		----------------------------------------------------

		// The Part Of Apply the Algorithms on the Uploaded Data
		CalculateOptimalPart calcOptimal = new CalculateOptimalPart();

//		----------------------------------------------------
		Card solutionsVb = new Card();
		solutionsVb.setVisible(false);

		Label solutionsL = new Label("⚖   Algorithm Comparison");
		solutionsL.getStyleClass().add("card-title");

		Label solutionsSubL = new Label(
				"Compare the Dynamic Programming (optimal) solution with the Greedy approach\r\n");
		solutionsSubL.getStyleClass().add("subtitle-dark");

		HBox tabsHb = new HBox(10);
		tabsHb.setPadding(new Insets(10));
		tabsHb.setAlignment(Pos.CENTER);
		tabsHb.getStyleClass().addAll("button-container");
		Button dpTab = new Button("Dynamic Programming");
		dpTab.setStyle(
				"-fx-background-color: #e3f2fd; -fx-text-fill: #1976d2; -fx-padding: 12px 30px; -fx-background-radius: 8px; -fx-border-color: #90caf9;-fx-border-radius: 8px; -fx-border-width: 1px;");
		dpTab.setPrefWidth(695);

		// Greedy Approach Button
		Button greedyTab = new Button("Greedy Approach");
		greedyTab.setStyle(
				"-fx-background-color: #fafafa; -fx-text-fill: #666666; -fx-padding: 12px 30px; -fx-background-radius: 8px;-fx-border-color: #e8e8e8;-fx-border-radius: 8px; -fx-border-width: 1px;");
		greedyTab.setPrefWidth(695);

		tabsHb.getChildren().addAll(dpTab, greedyTab);
		tabsHb.setMaxHeight(50);
		tabsHb.setMinHeight(50);

//		----------------------------------------------------
		// The part of table view that displays all Selected tasks Using DP
		Card selectedDpTableVb = new Card();

		Label selectedDpL = new Label("Uploaded Tasks");
		selectedDpL.getStyleClass().add("card-title");

		TasksTable selectedDpTv = new TasksTable(false);
		selectedDpTableVb.getChildren().addAll(selectedDpL);

//		----------------------------------------------------
		// The part of table view that displays all Selected tasks Using Greedy Solution
		Card selectedGreedyTableVb = new Card();

		Label selectedGreedyL = new Label("Uploaded Tasks");
		selectedGreedyL.getStyleClass().add("card-title");

		TasksTable selectedGreedyTv = new TasksTable(true);
		selectedGreedyTv.setVisible(false);

		selectedGreedyTableVb.getChildren().addAll(selectedGreedyL);

		StackPane statSp = new StackPane();

		StackPane resSp = new StackPane();
		resSp.getChildren().addAll(selectedDpTv, selectedGreedyTv);
		solutionsVb.getChildren().addAll(solutionsL, solutionsSubL, tabsHb, statSp, resSp);

//		----------------------------------------------------

		TextArea printDP = new TextArea();
		printDP.setEditable(false);
		printDP.setStyle("-fx-font-family: monospace;"); 
		printDP.setWrapText(false);
		printDP.setVisible(false);

		Card dpTableC = new Card();
		solutionsVb.setVisible(false);

		Label dpTableL = new Label("⚖   Dynamic Final Table");
		dpTableL.getStyleClass().add("card-title");

		Label dpTableDesc = new Label(
				"Show The Final Array OF The Dynamic Solution with all Backtracking Requires\r\n");
		dpTableDesc.getStyleClass().add("subtitle-dark");

		dpTableC.getChildren().addAll(dpTableL, dpTableDesc, printDP);
		dpTableC.setVisible(false);

//		----------------------------------------------------

		// Add all sections to content container
		contentVb.getChildren().addAll(infoPart, uploadPart, taskManagmentPart, calcOptimal, solutionsVb, dpTableC);

		// Wrap root
		VBox root = new VBox();
		root.getChildren().addAll(headerVb, contentVb);

		// The main pane has all of the parts
		ScrollPane mainSp = new ScrollPane();
		mainSp.setContent(root);
		mainSp.setFitToWidth(true);

		Scene scene = new Scene(mainSp, 1540, 790);
		scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

		stage.setTitle("Daily Task Scheduling System");
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();

//		------------------Actions Part------------------

		// Upload From File Button Action
		uploadPart.getUploadFileBtn().setOnAction(e -> {
			try {
				/*
				 * Call The Function uploadFromFile(Spinner<Integer> timeSp) to Read The File Of
				 * the Tasks And Update the Value of The Spinner Base On The Value In The File,
				 * Then Display The Uploaded tasks and Button Spinner to Calculate the Solutions
				 */
				uploadFromFile(calcOptimal.getNumberSpinner());
				taskManagmentPart.getUploadedTv().setItems(tasksModel.asObsrvableList());
				taskManagmentPart.setVisible(true);
				calcOptimal.setVisible(true);
			} catch (FileNotFoundException e1) {
				showError("File IO", "File Not Found!");
			} catch (NullPointerException e2) {
				showError("Empty Spinner", "There Is No Value in Time Available!");
			}
		});

		// Add Task Button, When clicked display popup window with task fields
		taskManagmentPart.getAddBtn().setOnAction(e -> {
			/*
			 * When the Button clicked, popup window displayed with fields, The popup Window
			 * is Stage Form Can be for Add or Update depends on flag argument, if the flag
			 * = false then the window will be for add task fill the fields in the window
			 * then click save button to add to the tasksModel.
			 */
			TaskForm popup = new TaskForm(null, tasksModel, false);
			popup.initOwner(stage); // ربط بالنافذة الرئيسية
			popup.showAndWait();
		});

		// Update Task, Display window with fields filled based on the selected task.
		taskManagmentPart.getUpdateBtn().setOnAction(e -> {
			/*
			 * Select the task to update from the table, if the selection != null then pop
			 * up window with fields filled base on the selected task form the table, if the
			 * selection == null then pop up an error alert says no task selected
			 */
			Task task = taskManagmentPart.getUploadedTv().getSelectionModel().getSelectedItem();
			if (task != null) {
				TaskForm popup = new TaskForm(task, tasksModel, true);
				popup.initOwner(stage); // ربط بالنافذة الرئيسية
				popup.showAndWait();
			} else {
				showError("Update Error", "Select A Task From Table!");
			}
		});

		// When Clicked Then Validate That the Selection the Table != Null Then Delete.
		taskManagmentPart.getDeleteBtn().setOnAction(e -> {
			/*
			 * Get the Selection form the table, If The Selection != null the remove it From
			 * the List else print an Alert shows that there is error, No Selected Task
			 */
			Task task = taskManagmentPart.getUploadedTv().getSelectionModel().getSelectedItem();
			if (task != null) {
				tasksModel.remove(task);
				taskManagmentPart.getUploadedTv().getItems().remove(task);
			} else {
				showError("Delete Error", "Select A Task From Table!");
			}
		});

//		----------------------------------------------------

		// Apply both DP & Greedy
		calcOptimal.getCalcOptimalBtn().setOnAction(e -> {
			/*
			 * Create two Lists One for the DP Solution and other for Greedy Solution then
			 * call the solutions functions from the Solutions Classes then display the
			 * tables and the details of each Algorithm In TableView & Labels.
			 */
			// Create the lists
			DPSolution dp = new DPSolution();
			double spValue = 0;
			try {
				spValue = calcOptimal.getNumberSpinner().getValue();

			} catch (NullPointerException ex) {
				showError("Spinner Error", "NO Time Available Selected!");

			}
			long start = System.nanoTime();
			double[] dpTable = dp.dpTable1D(tasksModel, spValue);
			ObservableList<Task> dpSelectedList = dp.dpResult(tasksModel, spValue);
			long end = System.nanoTime();
			double timeDp = (end - start) / 1000000.0;
			dpSelectedList.addAll();
			GreedySolution gd = new GreedySolution();
			start = System.nanoTime();
			ObservableList<Task> greedySelectedList = gd.greedySolution(tasksModel, spValue);
			end = System.nanoTime();
			double timeGr = (end - start) / 1000000.0;

//			 Set Items of DP Solution, Greedy Solution Tables
			selectedDpTv.setItems(dpSelectedList);
			selectedGreedyTv.setItems(greedySelectedList);

			// Find the total values of the tasks selected in DP
			int totalTime = 0;
			int totalProd = 0;
			int selected = 0;
			for (Task task : dpSelectedList) {
				totalTime += task.getTimeReq();
				totalProd += task.getProductivityValue();
				selected++;
			}

			// Create DP Statistics Card Using the total values
			VBox dpStatsCard = statCard(selected, totalTime, totalProd, timeDp);
			dpStatsCard.getStyleClass().add("stats-card");

			// Find the total values of the tasks selected in Greedy
			totalTime = 0;
			totalProd = 0;
			selected = 0;
			for (Task task : greedySelectedList) {
				totalTime += task.getTimeReq();
				totalProd += task.getProductivityValue();
				selected++;
			}

			// Create Greedy Statistics Card Using the total values
			VBox greedyStatsCard = statCard(selected, totalTime, totalProd, timeGr);
			greedyStatsCard.getStyleClass().add("stats-blue-card");

			// Add the Cards to the StackPane
			statSp.getChildren().clear();
			statSp.getChildren().addAll(dpStatsCard, greedyStatsCard);
			solutionsVb.setVisible(true);

			// To Back to the DP Solution on each recalculate Operation
			dpTab.fire();

			printDP.clear();
			printDP.appendText(String.format("%-6s %-10s %-20s %-15s \n", "Time", "DP Value", "Chosen Task",
					"Time Require"));
			printDP.appendText("--------------------------------------------------------------------\n");

			for (int time = 0; time < dpTable.length; time++) {
				int taskIndex = dp.getTaskAtTime()[time]; 
				Task taskAtTime = (taskIndex != -1) ? tasksModel.get(taskIndex) : null;
				String taskName = (taskAtTime != null) ? taskAtTime.getName() : "";
				String timeReq = (taskAtTime != null) ? String.format("%.2f", taskAtTime.getTimeReq()) : ""; 
																												
				printDP.appendText(String.format("%-6d %-10.2f %-20s %-15s%n", time, dpTable[time], taskName, timeReq));
			}

			printDP.setVisible(true);
			printDP.getStyleClass().add("dp-area");
			dpTableC.setVisible(true);

		});

//		----------------------------------------------------

		// Display the table of the DP Solution
		dpTab.setOnAction(e -> {
			/*
			 * First,Display the table of the DP Solution and hide Greedy Solution table,
			 * then set the Card of DP visible and the card of Greedy invisible with styles
			 * of the buttons to clarify the selection
			 */
			selectedDpTv.setVisible(true);
			selectedGreedyTv.setVisible(false);
			statSp.getChildren().get(0).setVisible(true);
			statSp.getChildren().get(1).setVisible(false);

			dpTab.setStyle(
					"-fx-background-color: #e3f2fd; -fx-text-fill: #1976d2; -fx-padding: 12px 30px; -fx-background-radius: 8px; -fx-border-color: #90caf9; -fx-border-radius: 8px;-fx-border-width: 1px;");
			greedyTab.setStyle(
					"-fx-background-color: #fafafa; -fx-text-fill: #666666; -fx-padding: 12px 30px; -fx-background-radius: 8px;-fx-border-color: #e8e8e8; -fx-border-radius: 8px;-fx-border-width: 1px;");
		});

//		----------------------------------------------------

		// Display the table of the Greedy Solution
		greedyTab.setOnAction(e -> {
			/*
			 * First,Display the table of the Greedy Solution and hide DP Solution table,
			 * then set the Card of Greedy visible and the card of DP invisible with styles
			 * of the buttons to clarify the selection
			 */
			selectedDpTv.setVisible(false);
			selectedGreedyTv.setVisible(true);
			statSp.getChildren().get(0).setVisible(false);
			statSp.getChildren().get(1).setVisible(true);

			greedyTab.setStyle(
					"-fx-background-color: #e3f2fd; -fx-text-fill: #1976d2; -fx-padding: 12px 30px; -fx-background-radius: 8px; -fx-border-color: #90caf9;-fx-border-radius: 8px; -fx-border-width: 1px;");
			dpTab.setStyle(
					"-fx-background-color: #fafafa; -fx-text-fill: #666666; -fx-padding: 12px 30px; -fx-background-radius: 8px;-fx-border-color: #e8e8e8; -fx-border-radius: 8px;-fx-border-width: 1px;");
		});

//		----------------------------------------------------

		// Search on Tasks base on name, required hours, or productivity value
		taskManagmentPart.getSearchTf().setOnKeyTyped(e -> {
			/*
			 * Show who is the RadioButton selected, then if the search TextField is not
			 * empty then iterate over all the tasks and involve any task matches the
			 * criteria of the search to filtered ObservableList then to the table. If the
			 * search TextField is Empty then return the tasksModel to the Table.
			 */
			ObservableList<Task> filterdList = FXCollections.observableArrayList();
			// Verify that the search TextField is not empty
			if (!taskManagmentPart.getSearchTf().getText().isEmpty()) {
				// Search By Task's Name
				if (taskManagmentPart.getNameRb().isSelected()) {
					for (Task task : tasksModel) {
						if (task.getName().startsWith(taskManagmentPart.getSearchTf().getText()))
							filterdList.add(task);
					}
					// Search By Task's required hours
				} else if (taskManagmentPart.getReqHoursRb().isSelected()) {
					for (Task task : tasksModel) {
						if (String.valueOf(task.getTimeReq()).startsWith(taskManagmentPart.getSearchTf().getText()))
							filterdList.add(task);
					}
					// Search By Task's Productivity value
				} else if (taskManagmentPart.getProdValueRb().isSelected()) {
					for (Task task : tasksModel) {
						if (String.valueOf(task.getProductivityValue())
								.startsWith(taskManagmentPart.getSearchTf().getText()))
							filterdList.add(task);
					}
				}
				taskManagmentPart.getUploadedTv().setItems(filterdList);
			} else {
				// If the TextField Is Empty then return the main tasksModel To The table
				taskManagmentPart.getUploadedTv().setItems(tasksModel.asObsrvableList());
			}
		});

	}

//	------------------FileChooser Function------------------
	public File fileChooser() {
		/*
		 * Function to Open FileChooser Dialog in JavaFX and Accept Only .txt Files The
		 * Function Return the File Selected From the Dialog, If No Selection return
		 * null.
		 */
		FileChooser fileChooser = new FileChooser();
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showOpenDialog(new Stage());
		return file;
	}

//	------------------Upload From File Function------------------
	public void uploadFromFile(Spinner<Double> hoursSp) throws FileNotFoundException {
		/*
		 * Upload From File Function Used to Upload Tasks From .txt File and store it in
		 * MyList. The File Comes From the FileChooser. Using Scanner to Read Lines and
		 * Split it to Create Task Objects. -------------------------------
		 * Functionality: The First Line Contains The #Of tasks and The Free Time So
		 * Using the flag first we read it and pass the #OfTasks as Initial size of the
		 * tasksModel list & set Free time Spinner value to #Of tasks in file. Other
		 * Lines have the format Name, Time Required, Productivity Value, So when the
		 * flag first=false, then read those lines and split it and create Tasks objects
		 * From it.
		 */
		File file = fileChooser();
		try (Scanner in = new Scanner(file)) {
			boolean first = true;
			// First Line Format: #Of Tasks = Integer, Total Available Time = Integer
			String firstLine[] = in.nextLine().split("[=,]");
			int numOfTasks = Integer.parseInt(firstLine[1].trim());
			double totalTime = Double.parseDouble(firstLine[3].trim());
			hoursSp.getValueFactory().setValue(totalTime);
			tasksModel.resize(tasksModel.size() + numOfTasks);
			while (in.hasNextLine()) {
				// Other Lines Format: Name, Time Required, Productivity Value
				String[] line = in.nextLine().split(",");
				String name = line[0];
				double time = Double.parseDouble(line[1].trim());
				double prodValue = Double.parseDouble(line[2].trim());
				Task task = new Task(name, time, prodValue);
				tasksModel.add(task);
			}
		} catch (NumberFormatException e) {
			showError("File Format", "File Format Error!");
		} catch (NullPointerException e) {
			showError("File IO", "NO File Selected!");

		} catch (NoSuchElementException e) {
			showError("File IO", "The File Is Empty!");
		} catch (Exception e) {
			showError("File Format", "File Format Error!");
		}
	}

//	------------------Statistics Card Function------------------
	public VBox statCard(int selected, double totalTime, double totalProd, double time) {
		/*
		 * This is Function to create generic form for the card shows the difference
		 * between the DP Solution & Greedy Solution. Built using VBox Contains 4 HBoxes
		 * that have the Statistical Information
		 */
		VBox statsCard = new VBox();
		statsCard.setPrefHeight(100);
		HBox row1 = statLine("Selected Tasks:", selected + " Task");
		HBox row2 = statLine("Total Time:", totalTime + " Hours");
		HBox row3 = statLine("Total Productivity:", totalProd + "");
		HBox row4 = statLine("Efficiency:", (totalProd) / totalTime + " Per Hour");
		HBox row5 = statLine("Actual Running Time:", time + " MS");

		statsCard.getChildren().addAll(row1, row2, row3, row4, row5);
		return statsCard;
	}

//	------------------Statistics Line Function------------------
	public HBox statLine(String label, String value) {
		/*
		 * This is Function to create generic form for the Lines shows some Values
		 * clarify the difference between the DP Solution & Greedy Solution. Built using
		 * HBox, Labels as title & value, Spacer to create Horizontal space.
		 */
		HBox row = new HBox();
		Label labelL = new Label(label);
		labelL.getStyleClass().add("stats-label");
		Region spacer = new Region();
		HBox.setHgrow(spacer, Priority.ALWAYS);
		Label valueL = new Label(value);
		valueL.getStyleClass().add("stats-value");
		row.getChildren().addAll(labelL, spacer, valueL);
		return row;
	}

	private void showError(String title, String message) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}

	public static void main(String[] args) {
		launch();
	}

}
