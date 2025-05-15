// Kelas induk kendaraan
class Vehicle {
    public void startEngine() {
        System.out.println("Mesin Nyala");
    }
}

// Kelas mobil, mewarisi Vehicle
class Car extends Vehicle {
    public void startEngine() {
        System.out.println("Mesin Mobil Nyala");
    }
}

// Kelas motor, mewarisi Vehicle
class Motorcycle extends Vehicle {
    public void startEngine() {
        System.out.println("Mesin Motor Nyala");
    }
}

// Kelas lisensi, tanpa tanggal otomatis
class License {
    private String nomorLisensi;
    private int tahunDibuat;    // tahun lisensi dibuat
    private int berlakuSampai;  // tahun lisensi berlaku sampai

    public License(String nomorLisensi, int tahunDibuat) {
        this.nomorLisensi = nomorLisensi;
        this.tahunDibuat = tahunDibuat;
        this.berlakuSampai = tahunDibuat + 5;  // berlaku selama 5 tahun
    }

    public String getNomorLisensi() {
        return nomorLisensi;
    }

    public int getTahunDibuat() {
        return tahunDibuat;
    }

    public int getBerlakuSampai() {
        return berlakuSampai;
    }
}

// Kelas pengemudi
class Driver {
    private String nama;
    private Vehicle kendaraan;
    private License lisensi;

    public Driver(String nama, Vehicle kendaraan, String nomorLisensi, int tahunDibuat) {
        this.nama = nama;
        this.kendaraan = kendaraan;
        this.lisensi = new License(nomorLisensi, tahunDibuat);
    }

    public void tampilkanInfo() {
        System.out.println("Nama Pengemudi   : " + nama);
        System.out.println("Jenis Kendaraan  : " + kendaraan.getClass().getSimpleName());

        System.out.print("Status Mesin     : ");
        kendaraan.startEngine();

        System.out.println("Nomor Lisensi    : " + lisensi.getNomorLisensi());
        System.out.println("Tahun Dibuat     : " + lisensi.getTahunDibuat());
        System.out.println("Berlaku Hingga   : " + lisensi.getBerlakuSampai());

        if (kendaraan instanceof Car) {
            System.out.println("Kendaraan ini adalah mobil.");
        } else if (kendaraan instanceof Motorcycle) {
            System.out.println("Kendaraan ini adalah motor.");
        }

        System.out.println();
    }
}

// Kelas utama program
public class Main {
    public static void main(String[] args) {
        Vehicle mobil = new Car();
        Vehicle motor = new Motorcycle();

        // Tahun pembuatan lisensi dimasukkan manual saat pembuatan driver
        Driver pengemudi1 = new Driver("Andi", mobil, "ABC123", 2023);
        Driver pengemudi2 = new Driver("Budi", motor, "XYZ789", 2024);

        pengemudi1.tampilkanInfo();
        pengemudi2.tampilkanInfo();
    }
}
