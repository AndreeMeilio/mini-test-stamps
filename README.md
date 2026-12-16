
# Mini Test PT Stampindo Lancar Jaya

Mini Test PT Stampindo Lancar Jaya yang dikembangkan menggunakan **Java**.

Proyek ini terdiri dari dua modul utama, yaitu **Small Program** dan **Weather Forecast**.

## Modul Program

### 1. Small Program

Modul pertama merupakan program sederhana yang bertujuan untuk menampilkan angka dari 1 hingga 100 dengan beberapa ketentuan atau persyaratan tertentu.

**Lokasi file program:**

```text
src/main/java/com/andreemeilioc/SmallProgram.java
```

**Hasil program:**

![Hasil Small Program](hasil-small-program.png)

### 2. Weather Forecast

Modul kedua merupakan program untuk mendapatkan data prakiraan cuaca di Jakarta selama 5 hari ke depan dengan memanfaatkan API dari [OpenWeatherMap](https://api.openweathermap.org).

**Lokasi file program:**

```text
src/main/java/com/andreemeilioc/WeatherForecast.java
```

**Hasil program:**

![Hasil Weather Forecast](hasil-weather-forecast.png)

## Cara Menjalankan Program

### Software Requirements

Pastikan software berikut telah terpasang:

- **JDK 21**
- Git

### Langkah-Langkah

1. Clone repository:

   ```bash
   git clone https://github.com/AndreeMeilio/mini-test-stamps.git mini-test-stamps
   ```

2. Masuk ke direktori proyek:

   ```bash
   cd mini-test-stamps
   ```

3. Salin file konfigurasi environment:

   ```bash
   cp .env-example .env
   ```

4. Sesuaikan nilai `API_KEY` pada file `.env` dengan API Key OpenWeatherMap milik Anda sendiri.

### Menjalankan Small Program

Jalankan perintah berikut:

```bash
./gradlew run -PmainClass=com.andreemeilioc.SmallProgram
```

### Menjalankan Weather Forecast

Jalankan perintah berikut:

```bash
./gradlew run -PmainClass=com.andreemeilioc.WeatherForecast
```

## Dependency Tambahan

Berikut merupakan dependency tambahan yang digunakan dalam proyek ini (dapat dilihat pada file `build.gradle.kts`):

| Dependency | Versi | Kegunaan |
|---|---|---|
| `io.github.cdimascio:dotenv-java` | 3.2.0 | Membaca konfigurasi environment dari file `.env`. |
| `com.fasterxml.jackson.core:jackson-databind` | 2.23.0 | Membaca dan memproses respons JSON dari API. |

## Catatan dan Pertimbangan Teknis

Pada API Weather Forecast, saya menyadari bahwa penggunaan modul **Daily Forecast - 16 Days** sebenarnya akan lebih sesuai untuk memenuhi kebutuhan mini test kedua, yaitu mendapatkan prakiraan cuaca dalam rentang 5 hari ke depan. 

Modul tersebut memungkinkan pengambilan data prakiraan cuaca harian dengan mengatur parameter `cnt = 5`. Namun, modul tersebut tidak tersedia untuk tipe akun gratis OpenWeatherMap. 

Oleh karena itu, saya memutuskan untuk menggunakan modul **3-Hourly Forecast - 5 Days** sebagai alternatif. Karena endpoint tersebut menghasilkan data prakiraan cuaca dalam interval 3 jam dan saya menggunakan struktur data `HashMap` untuk mengelompokkan data berdasarkan tanggal. 

Dengan pendekatan ini, data yang ditampilkan dapat disusun berdasarkan hari, bukan berdasarkan interval per jam. Pendekatan tersebut memungkinkan program tetap memenuhi kebutuhan mini test, yaitu menampilkan prakiraan cuaca Jakarta untuk 5 hari ke depan, meskipun menggunakan endpoint dengan interval data 3 jam.
