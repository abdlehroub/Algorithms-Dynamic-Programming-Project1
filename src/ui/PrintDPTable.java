package ui;


import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class PrintDPTable extends Card {
	private TableView<double[]> table ;
	@SuppressWarnings("deprecation")
	public PrintDPTable() {

		table = new TableView<>();
		TableColumn<double[], String> hourColumn = new TableColumn<>("Hour/Task");
		hourColumn.setCellValueFactory(cellData -> {
			double[] row = cellData.getValue();
			int rowIndex = table.getItems().indexOf(row);
			double hourValue = rowIndex; // كل نص ساعة
			return new ReadOnlyObjectWrapper<>(String.format("%.1fh", hourValue).replace(".0", ""));
		});
		hourColumn.getStyleClass().add("first-column-cell");

		table.getColumns().add(hourColumn);

	

	
		table.getStyleClass().add("schedule-table");
		autoResizeTableHeight(table);
		this.getChildren().add(table);

	}
	
	public void setTableData(double[][] dp) {
		ObservableList<double[]> rows = FXCollections.observableArrayList();
		// إضافة الأعمدة تلقائيًا
		for (int col = 0; col < dp[0].length; col++) {
			final int c = col;

			TableColumn<double[], Double> column = new TableColumn<>("Task " + col);

			column.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue()[c]));

			table.getColumns().add(column);
			table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
			table.autosize();

		}

		for (double[] row : dp) {
			rows.add(row);
		}

		table.setItems(rows);
	}

	public void autoResizeTableHeight(TableView<double[]> table) {
		table.setFixedCellSize(50);
		int rows = table.getItems().size();
		double rowHeight = table.getFixedCellSize();
		double headerHeight = 50;

		double calculatedHeight = headerHeight + (rows * rowHeight) + 2;

		// Limit the height so it never passes 800
		double finalHeight = Math.min(calculatedHeight, 810);

		table.setPrefHeight(finalHeight);
	}

}
