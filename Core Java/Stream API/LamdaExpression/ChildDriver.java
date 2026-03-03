package LamdaExpression;

interface Parent {
	public void bike();
}

//class Child implements Parent {
//
//	public void bike() {
//		
//	}
//	//Child p=()-> {System.out.println("New Bike");};
//
//}

public class ChildDriver {

	public static void main(String[] args) {
		//Parent p = new Child();
		Parent p = () -> { System.out.println("New Bike"); };
		p.bike();
	}
}