package pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Masukkan Nama   : ");
        String namaPemilik = s.nextLine();
        System.out.print("Masukkan Alamat : ");
        String alamatPemilik = s.nextLine();

        Pemilik pemilik = new Pemilik(namaPemilik, alamatPemilik);

        Mobil[] daftarMobil = new Mobil[5]; 
        int totalObjekMobil = 0;

        int pilihan;
        do{
            System.out.println("\n--- MENU MANAJEMEN MOBIL ---");
            System.out.println("1. Beli Mobil");
            System.out.println("2. Jual Mobil");
            System.out.println("3. Tampilkan Data Pemilik & Mobil");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = s.nextInt();
            s.nextLine();

            switch(pilihan){
                case 1:
                    if(pemilik.getJumlahMobil() >= 5){
                        System.out.println("Kapasitas maksimal 5 mobil sudah penuh!");
                        break;
                    }
                    System.out.println("\nBeli Mobil:");
                    System.out.print("Merk           : ");
                    String merek = s.nextLine();
                    
                    System.out.print("No             : ");
                    String noPlat = s.nextLine();
                    
                    System.out.print("Tahun Keluaran : ");
                    int tahun = s.nextInt();
                    s.nextLine();

                    Mobil mobilBaru = new Mobil(merek, noPlat, tahun);
                    if(totalObjekMobil < daftarMobil.length){
                        daftarMobil[totalObjekMobil] = mobilBaru;
                        totalObjekMobil++;
                    }

                    pemilik.beliMobil(mobilBaru.getNoPlat());
                    System.out.println("Berhasil membeli mobil dengan plat: " + noPlat);
                    break;
                case 2:
                    if(pemilik.getJumlahMobil() == 0){
                        System.out.println("Belum ada mobil yang dimiliki untuk dijual.");
                        break;
                    }
                    System.out.print("\nMasukkan No Plat mobil yang ingin dijual: ");
                    String platJual = s.nextLine();

                    int jumlahSebelum = pemilik.getJumlahMobil();
                    pemilik.jualMobil(platJual);

                    if(pemilik.getJumlahMobil() < jumlahSebelum){
                        System.out.println("Mobil dengan plat " + platJual + " berhasil dijual!");
                    }
                    break;
                case 3:
                    System.out.println("\nPemilik Mobil: " + pemilik.getNama() + " Alamat: " + pemilik.getAlamat());
                    System.out.println("Data Mobil:");

                    String[] platMilikPemilik = pemilik.getNoPlatMobil();

                    if(pemilik.getJumlahMobil() == 0){
                        System.out.println("==================================");
                        System.out.println("Tidak ada data mobil.");
                    }
                    else{
                        for(int i = 0; i < pemilik.getJumlahMobil(); i++){
                            for(int j = 0; j < totalObjekMobil; j++){
                                if(daftarMobil[j] != null && daftarMobil[j].getNoPlat().equalsIgnoreCase(platMilikPemilik[i])){
                                    System.out.println("====================================");
                                    System.out.println("Merk           : " + daftarMobil[j].getMerek());
                                    System.out.println("No             : " + daftarMobil[j].getNoPlat());
                                    System.out.println("Tahun Keluaran : " + daftarMobil[j].getTahunKeluaran());
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }while(pilihan != 0);
    }
}