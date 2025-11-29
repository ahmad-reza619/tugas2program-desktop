package resto;

import java.util.ArrayList;
import java.util.Scanner;

public class restoapp {
	public static ArrayList<MenuItem> menu = new ArrayList<MenuItem>();
	public static Scanner in = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Selamat datang di aplikasi restoran");
		
		menu.add(new MenuItem("Nasi goreng", 10_000, "makanan"));
		menu.add(new MenuItem("Air putih", 2_000, "minuman"));
		menu.add(new MenuItem("Bakso", 15_000, "makanan"));
		menu.add(new MenuItem("Es teh", 5_000, "minuman"));
		
		mainMenu();
	}
	
	public static void mainMenu() {
		
		while (true) {
			System.out.println("Silahkan pilih mode");
			
			System.out.println("1. Mode Pelanggan");
			System.out.println("2. Mode Manajemen");
			System.out.println("3. Keluar");
			
			String pilih = in.nextLine();
			
			switch (pilih) {
				case "1": 
					modePelanggan();
					break;
				case "2":
					modeManajemen();
					break;
				case "3":
					System.exit(0);
					return;
				default:
					System.out.println("Pilihan anda tidak valid! Silahkan ulangi input");
					break;
			}
		}
	}
	
	public static void modePelanggan() {
		
		ArrayList<MenuItem> pesanan = new ArrayList<MenuItem>();
		ArrayList<Integer> jumlah = new ArrayList<Integer>();
		
		while (true) {
			tampilkanMenu();
			
			System.out.println("Silahkan pilih nama makanan / minuman yang ingin anda pesan(ketik selesai apabila sudah selesai memesan)");
			
			String namaMenu = in.nextLine();
			
			if (namaMenu.equalsIgnoreCase("selesai")) {
				break;
			}
			
			MenuItem pilihan = cariMenu(namaMenu);
			
			if (namaMenu == null) {
				System.out.println("Menu tidak ditemukan! coba lagi");
				continue;
			}
			
			System.out.println("Selanjutnya silahkan input berapa jumlahnya");
			
			int jumlahItem = Integer.parseInt(in.nextLine());
			
			pesanan.add(pilihan);
			jumlah.add(jumlahItem);
			
		}
		
		cetakStruk(pesanan, jumlah);
		
	}
	
	public static void cetakStruk(ArrayList<MenuItem> pesanan, ArrayList<Integer> jumlah) {
		double subtotal = 0;
		
		for (int i = 0; i < pesanan.size(); i++) {
			MenuItem item = pesanan.get(i);
			int jml = jumlah.get(i);
			
			subtotal += item.harga * jml; 
		}
		
		double pajak = subtotal * 0.1;
		double layanan = 20_000;
		double diskon = 0;
		boolean getFreeDrink = false;
		
		if (subtotal >= 100_000) {
			diskon = subtotal * 0.1;
		}
		if (subtotal >= 50_000) {
			getFreeDrink = true;
		}
		
		double total = subtotal + pajak + layanan - diskon;
		MenuItem minumGratis = cariMinumanGratis();
		
		System.out.println("Struk Pesanan");
		System.out.println("-------------");
		for (int i = 0; i < pesanan.size(); i++) {
			MenuItem item = pesanan.get(i);
			int jml = jumlah.get(i);
			
			System.out.printf("%d. %s x%d Rp.%.0f (%s) \n", i + 1, item.nama, jml, item.harga, item.kategori);
		}
		System.out.println("------------");
		System.out.printf("Pajak: %.0f\n", pajak);
		System.out.printf("Fee Layanan: %.0f\n", layanan);
		if (diskon > 0) {
			System.out.printf("Diskon: %.0f\n", diskon);
		}
		if (getFreeDrink && minumGratis != null) {
			System.out.printf("Dapat minuman gratis!: %s\n", minumGratis.nama);
		}
		System.out.printf("Total: %.0f\n", total);
		System.out.println("Terimakasih sudah berbelanja!");
		System.out.println("------------");
	}
	
	public static void modeManajemen() {
		
		while (true) {
			System.out.println("1. Tambah menu");
			System.out.println("2. Ubah harga");
			System.out.println("3. Hapus menu");
			System.out.println("4. Kembali");
			
			switch (in.nextLine()) {
				case "1":
					tambahMenu();
					break;
				case "2":
					ubahHarga();
					break;
				case "3":
					hapusMenu();
					break;
				case "4":
					return;
				default:
					System.out.println("Pilihan tidak valid!");
					break;
			}
		}
		
	}
	
	public static void tambahMenu() {
		
		System.out.println("Silahkan input nama menu baru");
		
		String nama = in.nextLine();
		
		System.out.println("Selanjutnya Silahkan input harga");
		
		int harga = Integer.parseInt(in.nextLine());
		
		System.out.println("Apakah menu ini makanan / minuman?");
		
		String tipe = in.nextLine();
		
		menu.add(new MenuItem(nama, harga, tipe));
	}
	
	public static void ubahHarga() {
		tampilkanMenu();
		
		System.out.println("Menu mana yang ingin diubah harganya");
		
		String namaMenu = in.nextLine();
		
		MenuItem item = cariMenu(namaMenu);
		
		System.out.println("Silahkan input harga baru untuk menu");
		
		int hargaBaru = Integer.parseInt(in.nextLine());
		
		System.out.println("Mohon konfirmasi apakah anda benar benar ingin mengubah harga menu? (Ya / Tidak)");
		
		String konfirm = in.nextLine();
		if (konfirm.equalsIgnoreCase("Ya")) {
			item.harga = hargaBaru;
		}
	}
	
	public static void hapusMenu() {
		tampilkanMenu();
		
		System.out.println("Menu mana yang ingin dihapus?");
		
		String namaMenu = in.nextLine();
		
		MenuItem item = cariMenu(namaMenu);
		
		System.out.println("Mohon konfirmasi apakah anda benar benar ingin menghapus menu? (Ya / Tidak)");
		
		String konfirm = in.nextLine();
		if (konfirm.equalsIgnoreCase("Ya")) {
			menu.remove(item);
		}
	}
	
	public static void tampilkanMenu() {
		for (int i = 0; i < menu.size(); i++) {
			MenuItem item = menu.get(i);
			
			System.out.printf("- %s Rp.%.0f (%s) \n", item.nama, item.harga, item.kategori);
		}
	}
	
	public static MenuItem cariMenu(String nama) {
		for (int i = 0; i < menu.size(); i++) {
			MenuItem item = menu.get(i);
			
			if (nama.equalsIgnoreCase(item.nama)) {
				return item;
			}
			
		}
		
		return null;
	}
	
	public static MenuItem cariMinumanGratis() {
		MenuItem minumanGratis = menu.get(0);
		for (int i = 0; i < menu.size(); i++) {
			MenuItem item = menu.get(i);
			
			if (item.kategori == "minuman" && item.harga < minumanGratis.harga) {
				minumanGratis = item;
			}
			
		}
		
		return minumanGratis;
	}
}
