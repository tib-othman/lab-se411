package se411lab3;

public class app {
	public static void main(String[] args) {
		String[] names = {"aya", "tib" , "maryam"};
		PrintableList<String> stringList = new PrintableList<>(names);
		stringList.printitem();
		
		Integer[] number = {1, 2 , 3};
		PrintableList<Integer> numList = new PrintableList<>(number);
		numList.printitem();
		
		NumberBox<Integer> intbox = new NumberBox<>();
		intbox.setitem(10);
		System.out.println("int item " + intbox.getitem());
		System.out.println("int sum " + intbox.addnum(12, 15));
		
		NumberBox<Double> doublebox = new NumberBox<>();
		doublebox.setitem(10.3);
		System.out.println("double item " + doublebox.getitem());
		System.out.println("double sum " + doublebox.addnum(12.3, 15.3));
		
		java.util.List<String> namess = java.util.Arrays.asList("aya", "tib" , "maryam");
	}
	public static void printlist (java.util.List<?> list) {
		for (Object item : list) {
			System.out.println(item);
		}
	}
	
	}
