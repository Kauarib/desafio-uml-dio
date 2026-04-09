public class App {
    public static void main(String[] args) throws Exception {
        IPhone iphone = new IPhone();

        // Testando funcionalidades do reprodutor musical
        System.out.println("=== Reprodutor Musical ===");
        iphone.play();
        iphone.pause();
        iphone.nextTrack();
        iphone.stop();

        // Testando funcionalidades do aparelho telefônico
        System.out.println("\n=== Aparelho Telefônico ===");
        iphone.call("123-456-7890");
        iphone.answer();
        iphone.voiceMail();
        iphone.hangUp();

        // Testando funcionalidades do navegador de internet
        System.out.println("\n=== Navegador na Internet ===");
        iphone.openUrl("https://www.example.com");
        iphone.refresh();
        iphone.back();
        iphone.forward();
    }
}
