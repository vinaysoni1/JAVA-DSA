package bank;

class Acount{
    public String name;
    protected String email;
    private String pass;

    // getter and setter
    public String getPassword(){
        return this.pass;

    }
    // setter
    public void setPassword(String pass){
        this.pass=pass;
    }

}
public class bank {
    public static void main(String[] args) {
        Acount acount1 = new Acount();
        acount1.name = "Global College";
        acount1.email = "Vinaysoni9174@gamil.com";
        acount1.setPassword("abcd");
        System.out.println(acount1.getPassword());
    }
    
}
