package algorithms;

import application.MyList;
import application.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Arrays;

public class DPSolution {

    private int[] prevTime;      
    private int[] taskAtTime;    

    public double[] dpTable1D(MyList<Task> tasks, double capacity) {
        int maxTime = (int) (capacity * 2); 
        double[] dp = new double[maxTime + 1];

        prevTime = new int[maxTime + 1];
        setTaskAtTime(new int[maxTime + 1]);
        Arrays.fill(prevTime, -1);
        Arrays.fill(getTaskAtTime(), -1);

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            int scaledTime = (int) (task.getTimeReq() * 2);
            double value = task.getProductivityValue();

            for (int t = maxTime; t >= scaledTime; t--) {
                double newVal = dp[t - scaledTime] + value;
                if (newVal > dp[t]) {
                    dp[t] = newVal;
                    prevTime[t] = t - scaledTime;
                    taskAtTime[t] = i;
                }
            }
        }

        return dp;
    }

    public ObservableList<Task> dpResult(MyList<Task> tasks, double capacity) {
        ObservableList<Task> selected = FXCollections.observableArrayList();
        if (prevTime == null || getTaskAtTime() == null) return selected;

        int w = (int) (capacity * 2);

        while (w > 0 && getTaskAtTime()[w] != -1) {
            Task task = tasks.get(getTaskAtTime()[w]);
            selected.add(0, task); 
            w = prevTime[w];
        }

        return selected;
    }

	public int[] getTaskAtTime() {
		return taskAtTime;
	}

	public void setTaskAtTime(int[] taskAtTime) {
		this.taskAtTime = taskAtTime;
	}
}
