package pemlanModul2Bab4;

public class dataKeuangan {
    private String nama;
    private String nomorPelanggan;
    private String pin;
    private double saldo;
    private boolean statusAkun = true;
    private int counterAkun = 0;

    public dataKeuangan(String nama, String nomorPelanggan, String pin, double saldo){
        this.nama = nama;
        this.nomorPelanggan = nomorPelanggan;
        this.pin = pin;
        this.saldo = saldo;
    }

    public String getNama(){
        return nama;
    }
    public String getNomorPelanggan(){
        return nomorPelanggan;
    }
    public double getSaldo(){
        return saldo;
    }
    public boolean getStatus(){
        return statusAkun;
    }
    public String getPin(){
        return pin;
    }
    public int getCounterAkun(){
        return counterAkun;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
    public void setStatus(boolean statusAkun){
        this.statusAkun = statusAkun;
    }
    public void setCounterAkun(int counterAkun){
        this.counterAkun = counterAkun;
    }
    public boolean autentikasiAkun(String pin){
        if(statusAkun == false){
            System.out.println("Maaf akun telah di blokir");
            return false;
        }
        else{
            if(pin.equals(getPin())){
                return true;
            }
            else{
                System.out.println("Pin salah, ulangi lagi");
                counterAkun += 1;
                if(counterAkun == 3){
                statusAkun = false;
                return false;
                }
                return false;
            }
        }
    }
    public void Transaksi(String pin, double jumlahBeli){
    if(autentikasiAkun(pin)){
        if(saldo - jumlahBeli >= 10000){
            saldo = saldo - jumlahBeli;
            
                double cashback;
                if(nomorPelanggan.substring(0,2).equals("38")){
                if(jumlahBeli > 1000000){
                saldo = saldo + (jumlahBeli * 0.05);
                }
            }else if(nomorPelanggan.substring(0,2).equals("56")){
                if(jumlahBeli > 1000000){
                saldo = saldo + (jumlahBeli * 0.07);
                }
                cashback = (jumlahBeli * 0.02);
                saldo = saldo + cashback;
            }
            else if(nomorPelanggan.substring(0,2).equals("74")){
                if(jumlahBeli > 1000000){
                saldo = saldo + (jumlahBeli * 0.1);
                }
                cashback = (jumlahBeli * 0.05);
                saldo = saldo + cashback;
        }
        System.out.println("Transaksi Berhasil, Saldo anda tersisa : "+saldo);
        }
        else{
            System.out.println("Maaf saldo anda tidak cukup");
        }
    }
    }
    public void TopUp(String pin, double jumlahTopUp){
        if(autentikasiAkun(pin)){
            saldo = saldo + jumlahTopUp;
            System.out.println("Top Up berhasil!, saldo anda : "+saldo);
        }
    }
}
