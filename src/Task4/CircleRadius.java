package Task4;

public class CircleRadius {
	
	 
	    double radius;

	    // Constructor to initialize radius
	    CircleRadius(double r) {
	        radius = r;
	    }

	    // Method to calculate area
	    double area() {
	        return 3.14159 * radius * radius;
	    }

	    // Method to display radius and area
	    void display() {
	        System.out.println("Radius: " + radius + ", Area: " + area());
	    }
	

	
	    public static void main(String[] args) {
	        // Creating three Circle objects
	    	CircleRadius c1 = new CircleRadius(2.0);
	    	CircleRadius c2 = new CircleRadius(12);
	    	CircleRadius c3 = new CircleRadius(24);

	        // Display radius and area of each circle
	        System.out.println("Circle 1:");
	        c1.display();

	        System.out.println("Circle 2:");
	        c2.display();

	        System.out.println("Circle 3:");
	        c3.display();
	    }
	}


