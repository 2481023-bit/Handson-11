#  Pembedahan Prinsip SOLID (ISP & DIP)

Halo Tim!

Selamat datang di *repo* latihan SOLID untuk **Interface Segregation Principle (ISP)** dan **Dependency Inversion Principle (DIP)**. Tujuan utama kita di sini adalah belajar bagaimana mendesain kode agar lebih fleksibel, mudah diuji, dan *maintainable*.

Fokusnya sederhana: **membuat High-level modules tidak pusing dengan detail-detail remeh di Low-level modules!**

---

## 🛠 Latihan 4: Interface Segregation Principle (ISP)

### Masalah Inti: "Fat Interface" 

ISP intinya adalah **"Jangan paksakan klien menggunakan *interface* yang tidak mereka butuhkan."**

Di folder `bad/`, kita membuat `Document.java` yang merupakan *fat interface*. Lihatlah betapa menyedihkannya `PdfDocument` yang dipaksa mengimplementasikan `resize()` dan `calculate()`. Itu adalah *method* yang tidak relevan, dan hanya berujung pada `UnsupportedOperationException` (atau *method* kosong yang menjebak).

### Solusi Keren: Segregasi!

Di folder `good/`, kita memecah `Document` menjadi *interface* spesifik (`Readable`, `Editable`, `Calculable`, dll.).

* **`PdfDocument`** (good) hanya mengimplementasikan `Readable` dan `Printable`. Sempurna.
* **`ImageDocument`** (good) hanya mengimplementasikan `Readable` dan `Resizable`. *Clean!*

---

##  Latihan 5: Dependency Inversion Principle (DIP)

### Masalah Inti: "Control Freak" dan Keterikatan Kuat (Tight Coupling) 🔗

DIP adalah tentang **membalikkan arah ketergantungan**. Modul penting kita (`PaymentService`) tidak seharusnya *tergantung* pada implementasi konkret yang tidak penting (`StripePaymentGateway` atau `DatabaseLogger`).

Di folder `bad/`, `PaymentService.java` adalah *Control Freak*. Ia membuat semua objek *low-level* sendiri dengan **`new ...()`** di dalam *constructor*. Akibatnya:
1.  **Susah diuji (Untestable):** Anda tidak bisa menguji `PaymentService` tanpa benar-benar menghubungi *Payment Gateway* asli.
2.  **Tidak Fleksibel:** Ganti *Stripe* ke *PayPal*? Anda harus mengutak-atik kode inti `PaymentService`!

### Solusi Keren: Dependency Injection (DI) 💉

Di folder `good/`, kita menerapkan DIP dengan **Dependency Injection (DI)**.

1.  **Abstraksi Dulu:** Kita buat *interface* (`PaymentGateway`, `FraudDetector`, dll.)
2.  **Inversi:** `PaymentService` (High-level) kini *bergantung* pada *interface-interface* tersebut, bukan pada kelas konkret.
3.  **Injeksi:** Kelas *client* (di `DIPPractice.java`) yang bertanggung jawab menciptakan `new StripePaymentGateway()` dan **menginjeksikannya** melalui *constructor* `PaymentService`.

**Hasilnya?** Anda bisa *swap* `StripePaymentGateway` dengan `PayPalPaymentGateway` (jika sudah ada kodenya 😉) di `DIPPractice.java` **tanpa menyentuh `PaymentService.java` sama sekali**. Inilah *Loose Coupling* yang kita cari!

---

##  Cara Mencoba

1.  Pastikan semua *package name* di file Anda sudah benar (misalnya, `latihan4_isp.bad` vs `latihan4_isp.good`).
2.  Jalankan **`ISPPractice.java`** untuk melihat *UnsupportedOperationException* di `bad` vs *clean code* di `good`.
3.  Jalankan **`DIPPractice.java`** untuk melihat *bad service* yang kaku vs *good service* yang fleksibel (bisa *swap* implementasi).

Selamat *coding*! Jangan ragu untuk eksplorasi lebih lanjut.