class PeopleRecord{
	//left and right nodes
    PeopleRecord left;
    PeopleRecord right;

    //instance fields
    private String g_name;
    private String f_name;
    private String company;
    private String address;
    private String city;
    private String county;
    private String state;
    private String zip;
    private String phone1;
    private String phone2;
    private String email;
    private String web;
    private String birthday;

    //constructor: takes string line from txt file
    public PeopleRecord(String line) { 
    	String[] parts = line.split(";"); //split string and convert into an array 
    	this.g_name = parts[0];
    	this.f_name = parts[1];
    	this.company = parts[2];
    	this.address = parts[3];
    	this.city = parts[4];
    	this.county = parts[5];
    	this.state = parts[6];
    	this.zip = parts[7];
    	this.phone1 = parts[8];
    	this.phone2 = parts[9];
    	this.email = parts[10];
    	this.web = parts[11];
    	this.birthday = parts[12];

    	this.left = null;
        this.right = null; 
    }

    //getters
    public String get_given_name(){
    	return this.g_name;
    }
    public String get_family_name(){
    	return this.f_name;
    }

    public int compareTo(PeopleRecord person2) {
        int res = this.f_name.compareToIgnoreCase(person2.f_name); //comparing first names alphabetically
        if (res != 0){
        	return res;//if f_name > person2.f_name --> +n // if f_name < person2.f_name --> -n
        } 

        res = this.g_name.compareToIgnoreCase(person2.g_name); //comparing last names
        if (res != 0) {
        	return res;} //if g_name > person2.g_name --> +n // if g_name < person2.g_name --> -n

    }



}