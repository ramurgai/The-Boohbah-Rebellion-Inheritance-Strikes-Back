public class Jingbah extends SupremeBoohbah{
    public Jingbah() {
        String name = "Jingbah";
        System.out.println(name + " is weak and tries to find peace.");
    }
    @Override
    public void command() {
        System.out.println("Jingbah naively tries to defuse the situation");
    }

    public void command(String message, boolean whisper){

        if (whisper){
            System.out.println("Jingbah softly says " + message);
        }
        else{
            System.out.println("Jingbah loudly says " + message);
        }
    }
}
