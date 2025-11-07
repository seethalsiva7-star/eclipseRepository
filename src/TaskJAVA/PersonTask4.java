package TaskJAVA;
class Person {
   
    private String name;
    private int age;
    private String country;

  
    public String getName() {
        return name;
    }

   
    public void setName(String name) {
        this.name = name;
    }

    
    public int getAge() {
        return age;
    }

   
    public void setAge(int age) {
        this.age = age;
    }

   
    public String getCountry() {
        return country;
    }

   
    public void setCountry(String country) {
        this.country = country;
    }
}


public class PersonTask4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person person = new Person();

        // Set values using setter methods
        person.setName("Seethal");
        person.setAge(22);
        person.setCountry("India");

       
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());

	}

}
