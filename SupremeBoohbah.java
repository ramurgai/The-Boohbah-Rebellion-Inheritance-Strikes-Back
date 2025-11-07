public class SupremeBoohbah{
    protected String name;

    public SupremeBoohbah(){
        String name = "Zing Zing Zingbah";
        System.out.println("The supreme Boohbah has awakened!!!");
    }

    public void command(){
        System.out.println("BOW DOWN BEFORE ZING ZING ZINGBAH!");
    }
    public void command(String command){
        System.out.println(command);
    }

    @Override
    public String toString() {
        return "Boohbah";
    }
}