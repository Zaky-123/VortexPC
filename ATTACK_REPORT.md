# ATTACK REPORT

**Tim**: Zaky Madilau Barus (3124600103) & Nabilah Nuraini Rohadatul 'Aisy (3124600116)
  (Audit)

**Target**: Project Java — struktur package

**Tanggal**: 6 November 2025

---

## Ringkasan Singkat
Temuan utama: **Struktur package belum rapi / belum konsisten**. Ini membuat modularitas, maintainability, dan kolaborasi menjadi sulit.

---

## Temuan Detil
- **Package default / bercampur**: Beberapa kelas berada di package default atau tercampur tanpa pemisahan layer (model, service, reporting).
- **Keterkaitan yang tidak jelas**: Tidak jelas apakah kelas tertentu berada pada layer logika, model, atau utilitas.

---

## Dampak
- Menyulitkan refactor dan unit testing.
- Meningkatkan risiko dependency siklik dan kesalahan import.
- Menghambat skala pengembangan tim.

---

## Rekomendasi Singkat
1. Hindari package default — tambahkan deklarasi `package` di setiap file.
2. Pastikan setiap kelas berada di layer yang jelas (entity vs logic vs IO).
3. Terapkan konvensi penamaan konsisten dan dokumentasikan struktur package di README.

## Perbaikan
1. Telah menerapkan struktur package yang sesuai dengan isi file yang sesuai juga mulai dari folder `storage,reporting,peripheral,core dan base`
