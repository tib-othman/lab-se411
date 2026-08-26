package se411lab3;

public class NumberBox <T extends Number> {
	private T item;
	public void setitem (T item) {
		this.item = item;
	}
	public T getitem() {
		return item;
	}
	public double addnum(T a ,T b) {
		return a.doubleValue()+ b.doubleValue();
	}

}
