package algorithms;

import application.MinHeap;
import application.MyList;
import application.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GreedySolution {
	public ObservableList<Task> greedySolution(MyList<Task> tasks, double capacity) {
		ObservableList<Task> selected = FXCollections.observableArrayList();
		heapSort(tasks);
		int sum = 0;
		for (int i = tasks.size() - 1; i >= 0; i--) {
			if (sum + tasks.get(i).getTimeReq() <= capacity) {
				sum += tasks.get(i).getTimeReq();
				selected.add(tasks.get(i));
			}
		}

		return selected;
	}

	public static void heapSort(MyList<Task> tasks) {
		int n = tasks.size();
		Task[] arr = new Task[n];
		for (int i = 0; i < n; i++) {
			arr[i] = tasks.get(i);
		}

		MinHeap<Task> heap = new MinHeap<>(n);
		heap.heapify(arr);

		for (int i = 0; i < n; i++) {
			tasks.set(i, heap.extractMin());
		}

	}
}