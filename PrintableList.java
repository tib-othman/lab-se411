package se411lab3;

import java.util.*;

public class PrintableList<T> {
	
	private List<T> list;
	
	public PrintableList(T[] items) {
		list = Arrays.asList(items);
	}
	public List<T> getlist () {
		return list;
		
	}
	public void printitem() {
		for(T item : list) {
			System.out.println(item);
		}
	}

}
