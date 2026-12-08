# PRD — Modul Praktikum 03: Pengelolaan Status Layar (StateFlow), Pencarian Otomatis & UI Katalog Modern

## 1. Informasi Proyek & Identitas Mahasiswa
- **Nama Proyek:** `LatihanP3_ChafidzShafrijal`
- **Mata Kuliah:** Pemrograman Mobile Advanced (RKK-0604) / T=2, P=1
- **Program Studi / Semester:** Rekayasa Perangkat Lunak (S1) / Semester 6
- **Dosen Pengampu:** Rosidin, S. Kom., M. Kom.
- **Nama Mahasiswa:** Felita Azzahra Ramadhani
- **NIM:** 42240184
- **Kelas:** RPL 5A 2024
- **Package Name:** `com.latihan.mobilelanjut`
- **Application ID:** `com.latihan.mobilelanjut.chafidzshafrijal`
- **Repository GitHub Private:** `https://github.com/shafrijalrockabilly/LatihanP3_ChafidzShafrijal.git`
- **Kolaborator Dosen:** `oci-cmd` (konfirmasi ulang ke dosen bila ada akun lain)

## 2. Arsitektur & Aturan Teknis Wajib
1. **Unidirectional Data Flow & Encapsulation:** `MutableStateFlow` dan `MutableSharedFlow` wajib `private` di dalam `CatalogViewModel`, diekspos sebagai `StateFlow` dan `SharedFlow` read-only.
2. **Content State Terpisah (`CatalogContentState`):**
   - `Loading` (menampilkan `CircularProgressIndicator`)
   - `Empty` (menampilkan pesan saat daftar produk hasil filter kosong)
   - `Success(val items: List<ProductUi>)` (menampilkan daftar produk via `LazyColumn`)
3. **Pencarian dengan Jeda Ketik 0,4 Detik (`debounce(400)`):**
   - Menggunakan `debounce(400)`, `distinctUntilChanged()`, dan `flatMapLatest` di `CatalogViewModel`.
   - Saat aliran dipicu, emit `CatalogContentState.Loading`, beri jeda `delay(300)`, lalu filter produk dan emit `Empty` atau `Success`.
4. **One-Shot Event (`Snackbar`):**
   - Saat tombol `+ Beli` ditekan, `cartCount` bertambah `1` dan `CatalogMessage.ShowSnackbar` dipancarkan lewat `SharedFlow` untuk ditampilkan sekali lewat `SnackbarHost`.

## 3. Kustomisasi Wajib Tugas Pengembangan Mandiri
1. **Identitas di Layar:** Tampilkan `Felita Azzahra Ramadhani • NIM 42240184` dan `Kelas RPL 5A 2024 • Katalog Belanja Reaktif` di kartu header.
2. **Palet Warna Tema Sendiri:** Gunakan warna utama **Biru Indigo (`0xFF3730A3`)** dengan permukaan lembut `0xFFEEF2FF` dan latar belakang `0xFFF8FAFC` (bukan hijau bawaan modul).
3. **Katalog Produk Kustom (Minimal 5 Item):** Sediakan minimal 5 produk bertema **Perlengkapan Ngopi & Kuliner** (`Kopi Gula Aren Signature`, `Matcha Latte Dingin`, `Butter Croissant Panggang`, `Almond Pain au Chocolat`, `Tumbler Insulated 500ml`) dengan kategori `Kopi & Minuman`, `Pastry`, dan `Aksesoris`.
4. **Fitur Tambahan di `CatalogViewModel` & `CatalogScreen`:**
   - **Filter Kategori** (`Semua`, `Kopi & Minuman`, `Pastry`, `Aksesoris`) menggunakan `FilterChip`.
   - **Reset Keranjang** (`onResetCart()`) untuk mengembalikan `cartCount` ke `0` dan memunculkan `Snackbar` konfirmasi.

## 4. Ketentuan Git & Commit Bertahap
Pastikan `.gitignore` mengabaikan `build/`, `.gradle/`, dan `.idea/`. Buat **minimal 3 commit bertahap** sebelum push ke `origin main`:
1. `chore(p3): buat proyek awal & identitas mahasiswa` — `app/build.gradle.kts`, `.gitignore`, berkas konfigurasi proyek awal, dan `prd.md`.
2. `feat(p3): buat logika utama & tampilan layar` — `CatalogViewModel.kt`, `CatalogScreen.kt`, `MainActivity.kt`, dan `strings.xml`.
3. `style(p3): kustomisasi tema warna & pengembangan mandiri` — penyempurnaan tema Indigo (`0xFF3730A3`), filter kategori, tombol reset keranjang, dan katalog 5 produk.
