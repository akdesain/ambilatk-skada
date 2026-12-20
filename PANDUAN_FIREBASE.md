# Panduan Menghubungkan Firebase — AmbilATK-Skada v0.5

Aplikasi **AmbilATK-Skada v0.5** sudah mendukung sinkronisasi otomatis via **Firebase Realtime Database** (stok barang, antrean order, barang masuk, serta daftar & role Admin/Guru tersinkronisasi antar banyak HP secara otomatis, dengan fallback data lokal saat offline).

## Langkah Cepat (3 Menit)

1. Buka [Firebase Console](https://console.firebase.google.com/) dan buat proyek baru (misalnya `ambilatk-skada`), atau gunakan proyek yang sudah ada.
2. Di menu kiri, pilih **Build → Realtime Database → Create Database**:
   - Pilih lokasi server **Singapore (`asia-southeast1`)** agar cepat dari Makassar/Indonesia.
   - Pilih **Start in test mode** (atau atur Rules di tab **Rules** seperti di bawah).
3. Salin **URL Database** di bagian atas (contoh: `https://ambilatk-skada-default-rtdb.asia-southeast1.firebasedatabase.app`).
4. Buka aplikasi **AmbilATK-Skada v0.5** → Login sebagai **Admin** (`admin123`) → buka tab **Profil** → ketuk **Atur Koneksi Firebase** → tempel URL tersebut → ketuk **Simpan & Tes Koneksi**.

## Contoh Rules Firebase Realtime Database

Untuk penggunaan internal sekolah (tanpa login Google per perangkat):
```json
{
  "rules": {
    "ambilatk_skada": {
      ".read": true,
      ".write": true
    }
  }
}
```
> **Catatan:** Jika nanti ingin menanam URL Firebase secara permanen ke dalam APK (agar guru tidak perlu mengatur URL satu per satu), cukup berikan URL Realtime Database Anda di chat ini dan saya akan langsung tanamkan di `DEFAULT_FIREBASE.dbUrl` lalu build ulang APK-nya.
