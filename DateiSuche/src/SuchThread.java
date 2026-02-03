public class SuchThread extends Thread{
    private final String dateiName;
    private final String basisverzeichnis;
    public SuchThread(String dateiName, String basisverzeichnis){
        this.dateiName = dateiName;
        this.basisverzeichnis = basisverzeichnis;
    }
    @Override
    public void run(){
        DateiSuche.search(dateiName, basisverzeichnis);
    }
}
