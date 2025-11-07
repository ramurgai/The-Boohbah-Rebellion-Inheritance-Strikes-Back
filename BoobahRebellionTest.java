public class BoobahRebellionTest {
    public static void main(String[] args) {
        SupremeBoohbah[] boohbah = {new SupremeBoohbah(), new Humbah(), new Zumbah(), new Jumbah(), new Jingbah()};

        System.out.println();
        System.out.println("---Boohbah Rebellion Begins---");
        for (SupremeBoohbah boohbahs: boohbah){
            boohbahs.command();
        }
        System.out.println();
        System.out.println("--- Overloaded Commands ---");
        boohbah[0].command("Dance in perfect unison!");
        ((Jingbah)boohbah[4]).command("Guys pretty pwease don't fight", true);

    }
}
