public class Octopus{
	
	private String type;
	
	public Octopus() {
		this.type="Eight";
	}
	
	public void setType(String species) {
		this.type=species;
	}
	
	public String getType() {
		return this.type;
	}
	
	public void swim() {
		System.out.print("SqeezeSqeezeSqeeze");
	}
}