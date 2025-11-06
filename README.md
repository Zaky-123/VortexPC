# PC Builder Tycoon - Core Engine v1.0

**Tim**: Kelas: D4 IT D Anggota: Zaky Madilau Barus (3124600103) & Nabilah Nuraini Rohadatul 'Aisy (3124600116)

## Deskripsi Singkat Arsitektur

Arsitektur ini berpusat pada kelas abstrak `base.Component` yang memungkinkan semua komponen (seperti `CPU`, `SSD`, `Mouse`) diperlakukan secara polimorfik. 

Kami menerapkan **Builder Pattern** (`PCBuilder`) untuk memisahkan logika perakitan PC dari `Main.java`, membuat kode `Main` lebih bersih dan fokus. Kami juga telah merefaktor *code smell* **Feature Envy** dengan memindahkan logika laporan (`generateReport`) ke dalam kelas `PC` yang sesuai, mengikuti prinsip *Tell, Don't Ask* dan meningkatkan enkapsulasi.

## Personal Reflection 
1.Momen “Aha!” Terbesar: Apa satu momen selama praktikum hari ini (baik saat mendesain, merefaktor, menyerang, atau bertahan) yang paling membuat Anda “klik” dan memahami sebuah konsep dengan lebih baik? Jelaskan momen itu.
==> Momen “Aha!” Terbesar yaitu saat melakukan refactoring code dimana ternyata struktur code yang biasa saya pakai masih memilki banyak masalah dan setelah saya perhatikan lebih lanjut refactoring dengan memindahkan suatu methode dari suatu kelas itu bukan hanya soal memindahkan tapi juga mengubah kepemilikan data.

2.Kelemahan Terbesar Saya/Tim: Saat menjadi Blue Team, serangan mana dari Red Team yang paling “menyakitkan” atau paling tidak Anda antisipasi? Mengapa kelemahan itu bisa ada dalam desain awal Anda?
==> Kelemahan Terbesar Saya/Tim adalah pada saat menyusun uml dan struktur package dari file file yang saya buat dan juga mengenai logika pengecekan dari tiap inputan yang harus dimasukkan semisal ngga boleh kosong dan lain-lain

3.Skill Baru Paling Berharga: Dari semua aktivitas hari ini (desain UML, refactoring manual, audit kode, defense argumen), skill mana yang menurut Anda akan paling berguna saat Anda magang atau bekerja nanti? Mengapa?
==>Skill Baru Paling Berharga yaitu bagaiman cara menyusun struktur file saya baik dalam uml dan folder, setelah itu ada bagaimana cara membuat logika pengecekan yang baik untuk inputan serta cara melakukan refactoring.

