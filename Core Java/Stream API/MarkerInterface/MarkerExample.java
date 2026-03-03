package MarkerInterface;

	 interface Deletable {
	    // No methods
	}

	 class FileData implements Deletable {
	  //  private String fileName;
	}

	public class MarkerExample {
	    public static void delete(Deletable obj) {
	    	//Object o=new FileData();
	        if (obj instanceof Deletable) {
	            System.out.println("Object deleted!");
	        } else {
	            System.out.println("Object cannot be deleted.");
	        }
	    }

	    public static void main(String[] args) {
	        FileData file = new FileData();
	        delete(file); // Output: Object deleted!
	    }
	}