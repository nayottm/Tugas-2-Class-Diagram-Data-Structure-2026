# Object Oriented Programming based on Everyday Case

### Deskripsi
ITS TV merupakan media yang secara konsisten menjalankan program liputan untuk mendokumentasikan berbagai acara sesuai dengan request dari UKP.

Berdasarkan latar belakang tersebut, program ini mensimulasikan manajemen data kru secara sistematis, di mana setiap peran direpresentasikan sebagai objek dengan atribut dan fungsi yang mencerminkan beban kerja nyata di industri penyiaran.

## Class Diagram
Class Diagram menggunakan mermaid.ai
<img src="Mermaid.ai Diagram.png">

Base Class: Kru (Abstract Class)

Derived Class: 

- Presenter
- Campers
- Editor

Management Class: Liputan(Aggregation)

## Code Pemrograman Java
```` 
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
````

## Output Program
<img src="Screenshot 2026-03-26 135822.png">

## Prinsip Object Oriented Programming yang diterapkan

Program ini mengimplementasikan empat pilar utama Pemrograman Berorientasi Objek (OOP) untuk mensimulasikan manajemen tim produksi di ITS TV secara terstruktur:

### Abstraction
- Diterapkan pada abstract class Kru.
### Inheritance
- Class Presenter, Campers, dan Editor mewarisi class kru
### Encapsulation
- Atribut dasar dalam class Kru menggunakan modifier protected agar aman namun tetap bisa diakses oleh kelas turunannya.
- Atribut spesifik: `programAcara, jenisKamera, softwareEdit`

### Polymorphism
- Diterapkan saat memanggil method displayTaskInfo() di dalam perulangan array pada class Liputan.

## Keunikan
Memiliki Integrasi Agregasi (Class Liputan)

Hal ini mensimulasikan pembuatan laporan log tim bedasarkan data kru yang bertugas
