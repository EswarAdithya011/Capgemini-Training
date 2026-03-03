package Day5;

public class Overloading {

	public static void main(String[] args) {
		demo((byte)10);
	}

	public static void demo(byte a) {
		System.out.println("Byte Method Called");
	}

	public static void demo(short a) {
		System.out.println("short Method Called");
	}

	public static void demo(int a) {
		System.out.println("int Method Called");
	}

	public static void demo(long a) {
		System.out.println("long Method Called");
	}

	public static void demo(float a) {
		System.out.println("float Method Called");
	}

	public static void demo(double a) {
		System.out.println("double Method Called");
	}
}