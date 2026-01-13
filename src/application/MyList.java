package application;

import java.util.Iterator;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MyList<T extends Comparable<T>> implements Iterable<T> {
	private T[] list;
	private ObservableList<T> observableList;
	private int size = 0;

	@SuppressWarnings("unchecked")
	public MyList() {
		list = (T[]) new Comparable[10];
		observableList = FXCollections.observableArrayList();
	}

	@SuppressWarnings("unchecked")
	public MyList(int length) {
		list = (T[]) new Comparable[length];
		observableList = FXCollections.observableArrayList();
	}

	@SuppressWarnings("unchecked")
	public boolean add(T t) {
		if (size == list.length) {
			T[] newList = (T[]) new Comparable[list.length * 2];

			for (int i = 0; i < size; i++) {
				newList[i] = list[i];
			}

			list = newList;
		}

		list[size] = t;
		size++;
		observableList.add(t);
		return true;
	}

	public T get(int index) {
		if (index < 0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException();
		} else {
			return list[index];
		}
	}

	public int get(T obj) {
		for (int i = 0; i < size; i++) {
			if (obj == list[i])
				return i;
		}
		return -1;
	}

	public T remove(int index) {
		if (index < 0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException();
		} else {
			list[index] = null;
			for (int i = index; i < size - 1; i++) {
				list[i] = list[i + 1];
			}
			T t = list[size - 1];
			list[size - 1] = null;
			observableList.remove(index);
			size--;
			return t;
		}
	}

	public T set(int index, T t) {
		if (index < 0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException();
		} else {
			list[index] = t;
			observableList.set(index, t);
			return list[index];
		}
	}

	@SuppressWarnings("unchecked")
	public void insert(int index, T t) {
		if (index < 0 || index > size) {
			throw new ArrayIndexOutOfBoundsException();
		}

		if (size == list.length) {
			T[] temp = list.clone();
			list = (T[]) new Comparable[list.length * 2];

			for (int i = 0; i < temp.length; i++) {
				list[i] = temp[i];
			}
		}

		for (int i = size; i > index; i--) {
			list[i] = list[i - 1];
		}

		list[index] = t;
		size++;
		observableList.add(index, t);
	}

	public int size() {
		return size;
	}

	public boolean isEmpty() {
		for (T t : list) {
			if (t != null)
				return false;
		}
		return true;
	}

	public boolean contains(Object o) {
		for (T t : list) {
			if (o != null && t.equals(o)) {
				return true;
			}
		}
		return false;
	}

	public boolean remove(Object o) {
		int index = 0;
		for (T t : list) {
			if ((o == null && t == null) || (o != null && o.equals(t))) {
				list[index] = null;
				for (int i = index; i < size - 1; i++) {
					list[i] = list[i + 1];
				}
				list[size - 1] = null;
				observableList.remove(o);
				size--;
				return true;
			}
			index++;
		}
		return false;
	}

	@SuppressWarnings("unchecked")
	public void resize(int newCapacity) {
		T[] newArr = (T[]) new Comparable[newCapacity];
		for (int i = 0; i < size; i++) {
			newArr[i] = list[i];
		}
		list = newArr;
	}


	public ObservableList<T> asObsrvableList() {
		return observableList;
	}

	@Override
	public Iterator<T> iterator() {
		return new Iterator<T>() {
			int index = 0;

			@Override
			public boolean hasNext() {
				return index < size;
			}

			@Override
			public T next() {
				return list[index++];
			}
		};
	}

	public T[] getList() {
		return list;
	}

	public void setList(T[] list) {
		this.list = list;
	}

}
