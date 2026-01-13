package ui;

import application.Task;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TasksTable extends TableView<Task>{
	
	@SuppressWarnings({ "unchecked", "deprecation" })
	public TasksTable(boolean addEfficency) {
		
		TableColumn<Task, String> nameC = new TableColumn<Task, String>("Name");
		TableColumn<Task, Integer> timeC = new TableColumn<Task, Integer>("Time Required (hours)");
		TableColumn<Task, Integer> prodValueC = new TableColumn<Task, Integer>("Productivity Value");
		this.getColumns().addAll(nameC, timeC, prodValueC);
		
		nameC.setCellValueFactory(new PropertyValueFactory<Task, String>("name"));
		timeC.setCellValueFactory(new PropertyValueFactory<Task, Integer>("timeReq"));
		prodValueC.setCellValueFactory(new PropertyValueFactory<Task, Integer>("productivityValue"));
		
		
		if(addEfficency){
			TableColumn<Task, Float> efficiencyGreedyC = new TableColumn<Task, Float>("Efficiency (Value/Hour)");
			efficiencyGreedyC.setCellValueFactory(new PropertyValueFactory<Task, Float>("weight"));
			this.getColumns().add(efficiencyGreedyC);

		}
		
		
		this.getStyleClass().add("clean-table");
		this.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		this.autosize();
	}

}
