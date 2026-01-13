package ui;

import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;

public class InformationPart extends Card{
	
	public InformationPart() {

				Label dpL = new Label("💡   Dynamic Programming Recurrence Relation");
				dpL.getStyleClass().add("card-title");

				// Text area with the relation of the dynamic programming
				TextArea dpRelationTa = new TextArea(
						"dp[time] = { \n" +
								"0 , if time < t1 ; \n" +
								"p1 , if i = 1 and time >= t1 ; \n" +
								"dp[time] , if i >= 2 and time < ti ; \n" +
								"max( dp[time] , dp[time - ti] + pi ) , if i >= 2 and time >= ti \n" +
								"}"
					);
				dpRelationTa.setEditable(false);
				dpRelationTa.getStyleClass().add("equation-box");
				dpRelationTa.setMinHeight(100);
				dpRelationTa.setMaxHeight(100);

				// Clarify the dynamic relation
				TextArea whereTa = new TextArea();
				infoBox(whereTa, "Where:\n" + "time = available time capacity \n" + "i = task (1 to n)\n"
						+ "dp[time] = max productivity using first i tasks with time hours", 130, 800);

				TextArea decisionTa = new TextArea();
				infoBox(decisionTa, "Decision:\nChoose the max between: \ndp[time],\ndp[time - ti] + pi",
						130, 800);

				HBox dpInfoHb = new HBox(20, whereTa, decisionTa);

				// Time and space complexity part
				Label complexityL = new Label("Algorithm Time & Space Complexity");
				complexityL.getStyleClass().add("card-title");

				TextArea complexityTa = new TextArea("Time: O(n × TotalTime)\t\t•\t\tSpace: O(TotalTime)");
				complexityTa.setEditable(false);
				complexityTa.getStyleClass().add("complexity-box");
				complexityTa.setMinHeight(50);
				complexityTa.setMaxHeight(50);

				this.getChildren().addAll(dpL, dpRelationTa, dpInfoHb, complexityL, complexityTa);
	}
	
//	------------------InfoBox Style Function------------------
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

}
