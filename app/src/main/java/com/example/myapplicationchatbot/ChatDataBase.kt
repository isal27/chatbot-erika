package com.example.myapplicationchatbot.data

object ChatDatabase {
    val qaPairs = listOf(
        Pair(
            listOf("Jadwal kuliah saya hari ini apa saja", "Jadwal hari ini", "Jadwal saya","saya kuliah apa hari ini?", "apa jadwal saya"),
            "Silakan cek menu Jadwal & Presensi."
        ),
        Pair(
            listOf("Kapan saya kuliah machine learning", "Machine Learning", "jadwal kuliah senin","Mata kuliah hari senin"),
            "Jadwal kuliah Machine Learning adalah setiap Senin pukul 19:31 – 22:01 di ruang D301."
        ),
        Pair(
            listOf("Jam berapa Jam berapa kelas Pemrograman Mobile dimulai?", "Pemrograman Mobile", "jadwal kuliah senin", "Mata kuliah hari senin"),
            "Kuliah Pemrograman Mobile dimulai Senin pukul 10:40 – 13:10 di Lab 407 dan Lab Mac."
        ),
        Pair(
            listOf("Hari apa kuliah Metodologi Penelitian?", "Metodologi Penelitian", "Jadwal Kuliah selasa", "Mata kuliah hari selasa"),
            "Mata kuliah Metodologi Penelitian dijadwalkan Selasa pukul 08:00 – 10:30 di ruang D301."
        ),
        Pair(
            listOf("Dimana kelas Big Data diadakan?", "Big data", "jadwal kuliah selasa", "Mata kuliah hari selasa"),
            "Kelas Big Data dilaksanakan di Lab 406 setiap Selasa pukul 17:00 – 19:30."
        ),
        Pair(
            listOf("Siapa dosen Sistem Pakar?", "dosen sistem pakar", "siapa dosen sistem pakar"),
            "Dosen pengampu Sistem Pakar adalah Bapak Berlin Pangibulan Sitorus dan Ibu Intan Puasana."
        ),
        Pair(
            listOf("Siapa pengajar Teknologi Antar Jaringan?", "dosen Teknologi Antar Jaringan", "siapa dosen Teknologi Antar Jaringan"),
            "Mata kuliah Teknologi Antar Jaringan diajarkan oleh Yudi Irawan Chandra S.Kom., MMSI."
        ),
        Pair(
            listOf("Saya sudah berapa kali absen di kelas Interaksi Manusia dan Komputer?", "berapa absen saya di kelas IMK", "absen saya"),
            "Silahkan cek di menu Presensi."
        ),
        Pair(
            listOf("Ada berapa total absen saya minggu ini?", "total absen saya", "absen saya"),
            "Mohon tunggu, saya sedang memeriksa data absensi Anda. Silakan cek juga di menu Jadwal & Presensi."
        ),
        Pair(
            listOf("Saya kelas apa untuk Machine Learning?", "machine learning masuk apa"),
            "Anda terdaftar di Kelas Reguler Sore A untuk mata kuliah Machine Learning."
        ),
        Pair(
            listOf("Kapan kelas Sistem Pakar dilaksanakan?", "jam berapa matkul sistem pakar", "mata kuliah hari rabu", "sistem pakar"),
            "Kelas Sistem Pakar berlangsung pada Rabu pukul 10:40 – 13:10 di ruang D302."
        ),
        Pair(
            listOf("Apakah saya punya kuliah hari Kamis?", "matkul kamis", "jadwal kuliah hari kamis"),
            "Anda memiliki kuliah Interaksi Manusia dan Komputer pada Kamis pukul 08:00 – 10:30 di Lab 404."
        ),
        Pair(
            listOf("Dimana saya bisa cek presensi kuliah saya?", "cek absen saya"),
            "Anda bisa melihat detail presensi di menu Jadwal & Presensi pada aplikasi CIVITAS."
        ),
        Pair(
            listOf("Bagaimana cara mengetahui siapa dosen saya?", "siapa saja dosen pengajar", "nama dosen"),
            "Informasi dosen pengampu tersedia di menu Jadwal & Presensi, di kolom “Pengajar” pada masing-masing mata kuliah."
        ),
        Pair(
            listOf("Apakah saya sudah melebihi batas absen?", "absen saya"),
            "Silakan cek menu Jadwal & Presensi atau hubungi bagian akademik untuk informasi batas maksimal kehadiran."
        ),
        Pair(
            listOf("Apa itu beasiswa berprestasi di USNI?" "beasiswa"),
            "Beasiswa Berprestasi adalah program bantuan pembiayaan kuliah untuk lulusan SMA/SMK/sederajat yang memiliki prestasi."
        ),
        Pair(
            listOf("Siapa saja yang bisa mendaftar beasiswa berprestasi di USNI?", "mendaftar beasiswa"),
            "Seluruh lulusan SMA, SMK, atau sederajat yang memenuhi persyaratan dapat mendaftar beasiswa berprestasi."
        ),
        Pair(
            listOf("Apa saja syarat pendaftaran beasiswa berprestasi?", "syarat beasiswa", "syarat pendaftaran beasiswa"),
            "Syaratnya antara lain: melampirkan nilai rapor semester 1–5, fotokopi KK dan KTP, serta mengisi formulir beasiswa."
        ),
        Pair(
            listOf("Sertifikat apa yang dibutuhkan untuk beasiswa berprestasi?", "sertifikat untuk beasiswa"),
            "Sertifikat prestasi non-akademik (jika ada) dapat dilampirkan sebagai nilai tambah dalam seleksi."
        ),
        Pair(
            listOf("Apakah ada formulir khusus untuk beasiswa berprestasi?", "formulir untuk beasiswa"),
            "Ya, Anda harus mengisi formulir pengajuan program Beasiswa Berprestasi saat mendaftar."
        ),
        Pair(
            listOf("Berapa besar potongan biaya kuliah dari beasiswa ini?", "potongan beasiswa", "potongan kuliah dari beasiswa"),
            "Beasiswa ini memberikan pembebasan biaya kuliah sebesar 50% hingga 100%."
        ),
        Pair(
            listOf("Beasiswa berprestasi berlaku sampai kapan?", "masa berlaku beasiswa"),
            "Beasiswa berlaku selama masa studi hingga mahasiswa dinyatakan lulus."
        ),
        Pair(
            listOf("Apakah beasiswa ini berlaku untuk kuliah online?", "apa beasiswa berlaku untuk kuliah online", "apa beasiswa bisa untuk kelas online"),
            "Ya, program ini berlaku untuk kuliah Reguler, Hybrid, maupun Online."
        ),
        Pair(
            listOf("Apakah semua jurusan bisa ikut program beasiswa ini?", "apa semua jurusan bisa untuk beasiswa", "jurusan apa saja yang bisa ikut program beasiswa"),
            "Ya, beasiswa berlaku untuk seluruh program studi dan sistem perkuliahan di USNI."
        ),
        Pair(
            listOf("Apakah ada seleksi untuk menerima beasiswa berprestasi?", "seleksi beasiswa"),
            "Ya, Anda harus mengikuti proses seleksi berupa tes dan wawancara untuk dinyatakan lolos."
        ),
        Pair(
            listOf("Apakah nilai rapor semester 1–5 wajib dilampirkan untuk pendaftaran beasiswa?", "syarat beasiswa", "apa rapor dilampirkan untuk beasiswa"),
            "Ya, nilai rapor semester 1 sampai 5 wajib dilampirkan sebagai syarat utama pendaftaran."
        ),
        Pair(
            listOf("Bagaimana tahapan seleksi beasiswa berprestasi di USNI?", "tahapan seleksi beasiswa"),
            "Tahapan seleksi meliputi pemeriksaan berkas, tes tertulis, dan wawancara kelayakan."
        ),
        Pair(
            listOf("Berapa uang pangkal kuliah S1 Reguler di USNI?", "uang pangkal S1"),
            "Uang pangkal untuk Program S1 Reguler adalah Rp 7.500.000."
        ),
        Pair(
            listOf("Uang pangkal kuliah untuk kelas hybrid berapa?", "Uang pangkal kelas hybrid"),
            "Uang pangkal Program S1 Hybrid adalah Rp 5.000.000."
        ),
        Pair(
            listOf("Berapa biaya kuliah per bulan untuk kelas online?", "biaya kuliah perbulan"),
            "Biaya pendidikan per bulan Program S1 Online adalah Rp 999.000."
        ),
        Pair(
            listOf("Apakah ada biaya konversi per SKS di USNI?", "biaya konversi per sks"),
            "Ya, ada. Biaya konversi untuk Reguler Rp 50.000/SKS, Hybrid Rp 40.000/SKS, Online Rp 30.000/SKS."
        ),
        Pair(
            listOf("Saya ingin tahu biaya daftar ulang untuk S2 Reguler"),
            "Biaya daftar ulang per semester Program S2 Reguler adalah Rp 250.000."
        ),
        Pair(
            listOf("Berapa biaya bulanan untuk Program S2 Online?"),
            "Biaya pendidikan per bulan Program S2 Online adalah Rp 3.000.000."
        ),
        Pair(
            listOf("Apakah ada uang pendaftaran untuk Program S1?"),
            "Ya, uang pendaftaran untuk Program S1 Reguler adalah Rp 200.000."
        ),
        Pair(
            listOf("Program S2 Hybrid apakah membayar uang pangkal?"),
            "Ya, uang pangkal untuk Program S2 Hybrid adalah Rp 5.000.000."
        ),
        Pair(
            listOf("Program partnership bayar berapa per bulan?"),
            "Biaya per bulan untuk Program S1 Corporate Partnership adalah Rp 999.000."
        ),
        Pair(
            listOf("Apakah program corporate juga membayar daftar ulang?"),
            "Ya, Program Hybrid membayar daftar ulang Rp 1.430.000/semester, dan Online Rp 715.000."
        ),
        Pair(
            listOf("Apakah biaya kuliah sama untuk semua jenis perkuliahan?"),
            "Tidak. Biaya berbeda tergantung jenis perkuliahan: Reguler, Hybrid, Online, atau Partnership."
        ),
        Pair(
            listOf("Apakah semua program ada biaya konversi SKS?"),
            "Ya, baik Reguler, Hybrid, maupun Online ada biaya konversi per SKS."
        ),
        Pair(
            listOf("Apa saja jenis program perkuliahan di USNI?"),
            "USNI menyediakan Program Reguler, Hybrid, Online, dan Corporate/Partnership."
        ),
        Pair(
            listOf("Apakah ada perbedaan biaya antara program reguler dan partnership?"),
            "Ya, terdapat perbedaan biaya pada komponen uang pangkal, daftar ulang, dan bulanan."
        ),
        Pair(
            listOf("Apakah semua biaya sudah termasuk dengan daftar ulang dan SKS?"),
            "Belum tentu. Beberapa komponen seperti daftar ulang dan konversi SKS dibayar terpisah."
        ),
        Pair(
            listOf("Kapan batas akhir pengumpulan judul skripsi?"),
            "Batas akhir pengumpulan judul Tugas Akhir/Skripsi diumumkan oleh fakultas secara resmi."
        ),
        Pair(
            listOf("Batas akhir pendaftaran sidang proposal skripsi kapan?"),
            "Batas akhir pendaftaran sidang proposal adalah tanggal 15 April 2025."
        ),
        Pair(
            listOf("Kapan jadwal pendaftaran sidang skripsi utama?"),
            "Pendaftaran sidang Tugas Akhir/Skripsi dibuka pada 21–30 April 2025."
        ),
        Pair(
            listOf("Tanggal berapa batas akhir daftar sidang skripsi?"),
            "Batas akhir pendaftaran sidang skripsi adalah tanggal 31 Juli 2025."
        ),
        Pair(
            listOf("Sidang skripsi semester genap diadakan kapan?"),
            "Sidang skripsi dilaksanakan pada tanggal 1–8 Agustus 2025."
        ),
        Pair(
            listOf("Kapan terakhir penyerahan revisi hasil sidang dan hard cover?"),
            "Batas akhir penyerahan revisi dan hard cover adalah 22 Agustus 2025."
        ),
        Pair(
            listOf("Yudisium Fakultas Teknik kapan?"),
            "Jadwal yudisium Fakultas Teknik akan diinformasikan oleh pihak fakultas secara resmi."
        ),
        Pair(
            listOf("Apa yang harus saya lakukan jika belum komunikasi dengan dosen pembimbing?"),
            "Silakan segera menghubungi dosen pembimbing tugas akhir Anda sesuai ketentuan fakultas."
        ),
        Pair(
            listOf("Apakah saya wajib mengikuti sidang proposal sebelum sidang skripsi?"),
            "Ya, mahasiswa wajib mengikuti sidang proposal sebelum dapat mendaftar sidang skripsi utama."
        ),
        Pair(
            listOf("Apakah revisi harus diserahkan dalam bentuk hard cover?"),
            "Ya, penyerahan revisi hasil sidang wajib disertai hard cover sesuai ketentuan fakultas."
        ),
        Pair(
            listOf("Kapan batas akhir pembayaran SPP/UKT?"),
            "Batas akhir pembayaran SPP/UKT adalah tanggal 10 setiap bulan."
        ),
        Pair(
            listOf("Apa yang terjadi jika saya telat membayar SPP?"),
            "Jika pembayaran melewati tanggal 10, kamu akan dikenakan denda sebesar 10% dari total biaya."
        ),
        Pair(
            listOf("Apa saja komponen biaya kuliah di USNI?"),
            "Komponen biaya kuliah terdiri dari: Uang Pangkal, Daftar Ulang, Uang Kuliah, dan Biaya SKS."
        ),
        Pair(
            listOf("Apakah semua angkatan memiliki biaya yang sama?"),
            "Tidak. Besar nominal biaya kuliah berbeda-beda tergantung angkatan masing-masing."
        ),
        Pair(
            listOf("Berapa denda keterlambatan pembayaran kuliah di USNI?"),
            "Denda keterlambatan adalah 10% dari total biaya kuliah per bulan yang belum dibayar."
        ),
        Pair(
            listOf("Apakah uang pangkal dibayar setiap semester?"),
            "Tidak. Uang Pangkal hanya dibayarkan satu kali saat awal masuk kuliah."
        ),
        Pair(
            listOf("Kapan saya harus melakukan daftar ulang?"),
            "Daftar ulang biasanya dilakukan setiap awal semester, sesuai dengan jadwal akademik."
        ),
        Pair(
            listOf("Apa itu Biaya SKS?"),
            "Biaya SKS adalah biaya yang dibebankan berdasarkan jumlah Satuan Kredit Semester (SKS) yang diambil."
        ),
        Pair(
            listOf("Di mana saya bisa cek jumlah tagihan biaya kuliah saya?"),
            "Kamu bisa cek tagihan biaya kuliah melalui dashboard SIAKAD mahasiswa USNI."
        ),
        Pair(
            listOf("Bagaimana cara menghitung total biaya kuliah saya?"),
            "Total biaya = Uang Pangkal (sekali) + Daftar Ulang (per semester) + Uang Kuliah (bulanan) + Biaya SKS."
        ),
        Pair(
            listOf("Bagaimana cara bayar uang kuliah lewat SIAKAD?"),
            "Kamu bisa login ke https://mahasiswa.usni.ac.id, lalu masuk ke menu Biaya Kuliah."
        ),
        Pair(
            listOf("Saya mahasiswa angkatan 2016, apakah bisa bayar lewat SIAKAD?"),
            "Ya, mahasiswa mulai angkatan 2016 sudah bisa melakukan pembayaran melalui dashboard SIAKAD USNI."
        ),
        Pair(
            listOf("Dimana saya bisa lihat tagihan kuliah saya?"),
            "Silakan login ke dashboard SIAKAD, lalu klik menu Biaya Kuliah untuk melihat rincian tagihan."
        ),
        Pair(
            listOf("Bagaimana saya bisa dapat kode virtual account untuk pembayaran?"),
            "Centang opsi BNI eCollection Virtual Account, lalu klik Bayar Sekarang untuk mendapatkan kode VA."
        ),
        Pair(
            listOf("Apa yang harus saya lakukan setelah klik Bayar Sekarang?"),
            "Setelah itu, centang “Saya telah memeriksa perincian pembayaran saya”, lalu klik Proses Pembayaran."
        ),
        Pair(
            listOf("Apakah saya bisa bayar lewat ATM?"),
            "Ya, kamu bisa membayar menggunakan ATM, Mobile Banking, atau Internet Banking sesuai kenyamanan kamu."
        ),
        Pair(
            listOf("Bagaimana saya tahu status pembayaran saya sudah masuk?"),
            "Setelah pembayaran berhasil, status akan otomatis berubah di sistem SIAKAD."
        ),
        Pair(
            listOf("Bagaimana cara cek histori pembayaran saya?"),
            "Klik menu Riwayat Pembayaran di sisi kiri dashboard SIAKAD untuk melihat semua transaksi yang telah dilakukan."
        ),
        Pair(
            listOf("Apakah pembayaran bisa dilakukan kapan saja?"),
            "Pembayaran bisa dilakukan kapan saja selama belum melewati tenggat waktu yang ditentukan oleh kampus."
        ),
        Pair(
            listOf("Saya belum dapat kode VA, harus bagaimana?"),
            "Pastikan kamu sudah mencentang BNI eCollection sebelum klik Bayar Sekarang. Jika tetap tidak muncul, hubungi admin."
        )
    )

    private fun normalize(text: String): String {
        return text.lowercase()
            .replace(Regex("[^a-z0-9\\s]"), "") // hapus simbol
            .replace(Regex("\\s+"), " ") // hapus spasi berlebih
            .trim()
    }

    fun getAnswer(userInput: String): String {
        val normalizedInput = normalize(userInput)

        for ((questions, answer) in qaPairs) {
            for (q in questions) {
                if (normalizedInput.contains(normalize(q))) {
                    return answer
                }
            }
        }

        return "Maaf, saya belum bisa menjawab pertanyaan itu. Silakan hubungi admin."
    }

}
