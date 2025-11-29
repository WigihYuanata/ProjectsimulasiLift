package projectsimulasilift;
import java.util.Scanner;
import java.util.ArrayList;

public class ProjectSimulasiLift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int p = 1; 
        int arah = 0; 
        ArrayList<Integer> daftarTujuan = new ArrayList<>();

        System.out.println("===== SIMULASI CARA KERJA LIFT DENGAN LOOP TRADISIONAL =====");
        System.out.println("------------------------------------------------------------");

        while (true) {
            
            
            if (daftarTujuan.isEmpty()) {
                System.out.println("Lift Saat Ini Berada Di Lantai :" + p + ". (Arah : Diam)");
                System.out.print("Masukan Lantai Tujuan (1-10, 0 untuk keluar) :");
                int tujuanAwal = input.nextInt();

                if (tujuanAwal == 0) {
                    System.out.println("Simulasi Dihentikan");
                    break;
                }
                if (tujuanAwal == p) {
                    System.out.println("Anda Sudah Berada Di Lantai " + p);
                    continue;
                }
                daftarTujuan.add(tujuanAwal);
            }

            
            if (arah == 0 && !daftarTujuan.isEmpty()) {
                boolean adaTujuanAtas = false;
                boolean adaTujuanBawah = false;

                
                for (int t : daftarTujuan) {
                    if (t > p) {
                        adaTujuanAtas = true;
                    }
                    if (t < p) {
                        adaTujuanBawah = true;
                    }
                }
                
                if (adaTujuanAtas) { 
                    arah = 1;
                } else if (adaTujuanBawah) { 
                    arah = -1;
                } else {
                    arah = 0;
                }
                System.out.println("Arah Ditetapkan:" + (arah == 1 ? "Naik" : "Turun"));
            }

            
            int tujuanBerikutnya = -1;
            
            if (arah == 1) { 
                int tujuanTerdekat = Integer.MAX_VALUE; 
                
                for (int t : daftarTujuan) {
                    
                    if (t > p && t < tujuanTerdekat) {
                        tujuanTerdekat = t;
                    }
                }
                
                if (tujuanTerdekat != Integer.MAX_VALUE) {
                    tujuanBerikutnya = tujuanTerdekat;
                }
                
            } else if (arah == -1) { 
                int tujuanTerdekat = Integer.MIN_VALUE; 
                
                for (int t : daftarTujuan) {
                    
                    if (t < p && t > tujuanTerdekat) {
                        tujuanTerdekat = t;
                    }
                }
                
                if (tujuanTerdekat != Integer.MIN_VALUE) {
                    tujuanBerikutnya = tujuanTerdekat;
                }
            }

            
            if (tujuanBerikutnya == -1) {
                arah = 0;
                System.out.println("Tidak ada lagi permintaan searah, mencari permintaan berlawanan...");
                continue;
            }

            System.out.println("Lift Bergerak Ke Lantai " + tujuanBerikutnya);

            
            while (p != tujuanBerikutnya) {
                p += arah;
                System.out.println("Lift Berada Di Lantai " + p);

                System.out.print("Ada Penumpang Baru di Lantai Ini (y/n) :");
                String jawab = input.next();

                if (jawab.equalsIgnoreCase("y")) {
                    System.out.print("Masukan Tujuan Lantai Penumpang Baru :");
                    int tujuanBaru = input.nextInt();

                    if (tujuanBaru != p) {
                        boolean searahNaik = (arah == 1 && tujuanBaru > p);
                        boolean searahTurun = (arah == -1 && tujuanBaru < p);

                        if (searahNaik || searahTurun) {
                            
                            if (!daftarTujuan.contains(tujuanBaru)) {
                                daftarTujuan.add(tujuanBaru);
                                System.out.println("Permintaan searah diterima dan ditambahkan ke dalam antrian.");
                            } else {
                                System.out.println("Tujuan Ini Sudah Ada Dalam Antrian.");
                            }
                        } else {
                            
                            if (!daftarTujuan.contains(tujuanBaru)) {
                                daftarTujuan.add(tujuanBaru);
                                System.out.println("Permintaan berlawanan arah dicatat untuk antrian berikutnya");
                            } else {
                                System.out.println("Tujuan ini sudah ada dalam antrian.");
                            }
                        }
                    } else {
                        System.out.println("Penumpang sudah berada di lantai ini.");
                    }
                }
            } 

            
            System.out.println(">>> Tiba di lantai " + p + ".Pintu Terbuka.");
            
            daftarTujuan.remove((Integer) p); 

            if (daftarTujuan.isEmpty()) {
                arah = 0;
            }
            System.out.println("--------------------------------------------");
        } 
        
        input.close();
    } 
} 