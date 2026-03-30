package pemlanModul2Bab4;
import java.util.Scanner;

public class mainData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        dataKeuangan m1 = new dataKeuangan("faiz", "3827178887", "6564", 2000000);
        dataKeuangan m2 = new dataKeuangan("alok", "5627178888", "6565", 2000000);
        dataKeuangan m3 = new dataKeuangan("faiz", "7427178889", "6566", 2000000);


        System.out.println("====== SISTEM TRANSAKSI FILKOMMART ======");
        System.out.println("1. Transaksi");
        System.out.println("2. Top Up");
        System.out.println("3. Keluar");
        int input = sc.nextInt();
        sc.nextLine();
        System.out.println("Masukkan nomor pelanggan : ");
        String nomorPelanggan = sc.nextLine();
        dataKeuangan pelangganAktif = null;
        if(nomorPelanggan.equals(m1.getNomorPelanggan())){
            pelangganAktif = m1;
        }else if(nomorPelanggan.equals(m2.getNomorPelanggan())){
            pelangganAktif = m2;
        }else if(nomorPelanggan.equals(m3.getNomorPelanggan())){
            pelangganAktif = m3;
        }else{
            pelangganAktif = null;
        }
        String pin = "";
        switch (input) {
            case 1:
            System.out.println("Masukkan PIN: ");
            pin = sc.nextLine();
            while(!pelangganAktif.autentikasiAkun(pin)){
                if(!pelangganAktif.getStatus()){
                    System.out.println("Maaf akun telah di blokir");
                    break;
                }
                System.out.println("Masukkan PIN lagi: ");
                pin = sc.nextLine();
            }
            if(pelangganAktif.getStatus()){
                System.out.println("Masukkan jumlah beli: ");
                double jumlahBeli = sc.nextDouble();
                pelangganAktif.Transaksi(pin, jumlahBeli);
            }
                break;

            case 2:
            System.out.println("Masukkan PIN: ");
            pin = sc.nextLine();
            while(!pelangganAktif.autentikasiAkun(pin)){
                if(!pelangganAktif.getStatus()){
                    System.out.println("Maaf akun telah di blokir");
                    break;
                }
                System.out.println("Masukkan PIN lagi: ");
                pin = sc.nextLine();
            }
            if(pelangganAktif.getStatus()){
                System.out.println("Masukkan jumlah Top Up ");
                double jumlahTopUp = sc.nextDouble();
                pelangganAktif.TopUp(pin, jumlahTopUp);
            }
                break;
        
            default:
                break;
        }
    }
}
