public class IPhone implements MusicPlayer, Telephone, InternetBrowser {

    @Override
    public void play() {
        System.out.println("Reproduzindo música...");
    }

    @Override
    public void pause() {
        System.out.println("Música pausada.");
    }

    @Override
    public void stop() {
        System.out.println("Música parada.");
    }

    @Override
    public void nextTrack() {
        System.out.println("Próxima música.");
    }

    @Override
    public void previousTrack() {
        System.out.println("Música anterior.");
    }

    @Override
    public void call(String number) {
        System.out.println("Ligando para " + number + "...");
    }

    @Override
    public void answer() {
        System.out.println("Atendendo chamada...");
    }

    @Override
    public void hangUp() {
        System.out.println("Desligando chamada.");
    }

    @Override
    public void voiceMail() {
        System.out.println("Acessando correio de voz.");
    }

    @Override
    public void openUrl(String url) {
        System.out.println("Abrindo URL: " + url);
    }

    @Override
    public void refresh() {
        System.out.println("Atualizando página.");
    }

    @Override
    public void back() {
        System.out.println("Voltando à página anterior.");
    }

    @Override
    public void forward() {
        System.out.println("Avançando para a próxima página.");
    }
}