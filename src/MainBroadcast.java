//BASE
abstract class Kru {
    protected String idKru;
    protected String nama;

    public Kru(String idKru, String nama) {
        this.idKru = idKru;
        this.nama = nama;
    }


    public abstract void displayTaskInfo();

    public void displayIDInfo() {
        System.out.print("ID: " + idKru + " | Nama: " + nama);
        
    }
}

//DERIVED
class Presenter extends Kru {
    private String programAcara;

    public Presenter(String idKru, String nama, String programAcara) {
        super(idKru, nama);
        this.programAcara = programAcara;
    }

    @Override
    public void displayTaskInfo() {
        System.out.print("[Presenter] ");
        displayIDInfo();
        System.out.println(" | Job: Menyampaikan acara " + programAcara);
    }
}

class Campers extends Kru {
    private String jenisKamera;
    public Campers(String idKru, String nama, String jenisKamera) {
        super(idKru, nama);
        this.jenisKamera = jenisKamera;
    }
    @Override
    public void displayTaskInfo() {
        System.out.print("[Campers]   ");
        displayIDInfo();
        System.out.println(" | Job: Mengoperasikan kamera " + jenisKamera);
    }
}

class Editor extends Kru {
    private String softwareEdit;

    public Editor(String idKru, String nama, String softwareEdit) {
        super(idKru, nama);
        this.softwareEdit = softwareEdit;
    }
    @Override
    public void displayTaskInfo() {
        System.out.print("[Editor]    ");
        displayIDInfo();
        System.out.println(" | Job: Editing video menggunakan " + softwareEdit);
    }
}

class Liputan {
    private String judulLiputan;
    private String lokasi;
    private Kru[] daftarKru;

    public Liputan(String judul, String lok, Kru[] Kru) {
        this.judulLiputan = judul;
        this.lokasi = lok;
        this.daftarKru = Kru;
    }
    public void printLog() {
        System.out.println("==============================================");
        System.out.println("LOG LIPUTAN - " + judulLiputan);
        System.out.println("Lokasi: " + lokasi);
        System.out.println("==============================================");
        
        for (Kru c : daftarKru) {
            c.displayTaskInfo();
        }
        System.out.println("==============================================");
    }
}


//MAIN
public class MainBroadcast {
    public static void main(String[] args) {
        Kru[] timHariIni = {
            new Presenter("P04", "Lubna Nuurillah", "Islamic Competition RDK 1447H"),
            new Campers("C05", "Christoper Nolan", "Kamera IMAX"),
            new Editor("E04", "Valeks", "Adobe Premiere Pro")
        };

        Liputan liputanToday = new Liputan("Islamic Competition RDK 1447H", "Manarul Ilmi", timHariIni);
        liputanToday.printLog();
    }
}