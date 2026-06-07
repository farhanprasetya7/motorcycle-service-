# Aplikasi Servis Motor 🏍️

REST API manajemen bengkel motor berbasis Spring Boot.

## Cara Menjalankan

```bash
./mvnw spring-boot:run
```

Aplikasi berjalan di: `http://localhost:8080`

Data tersimpan di folder `./data/` (tidak hilang saat restart).

## H2 Console (Database Browser)

URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/servismotor`
- Username: `sa`
- Password: *(kosong)*

---

## API Endpoints

### Dashboard
| Method | URL | Keterangan |
|--------|-----|------------|
| GET | `/api/dashboard/stats` | Statistik ringkasan |

### Pelanggan
| Method | URL | Keterangan |
|--------|-----|------------|
| GET | `/api/pelanggan` | Semua pelanggan |
| GET | `/api/pelanggan?nama=budi` | Cari by nama |
| GET | `/api/pelanggan/{id}` | Detail pelanggan |
| POST | `/api/pelanggan` | Tambah pelanggan |
| PUT | `/api/pelanggan/{id}` | Update pelanggan |
| DELETE | `/api/pelanggan/{id}` | Hapus pelanggan |

**Body POST/PUT:**
```json
{
  "nama": "Budi Santoso",
  "noTelepon": "081234567890",
  "alamat": "Jl. Merdeka No. 1, Bandung"
}
```

### Motor
| Method | URL | Keterangan |
|--------|-----|------------|
| GET | `/api/motor` | Semua motor |
| GET | `/api/motor?pelangganId=1` | Motor milik pelanggan |
| GET | `/api/motor/{id}` | Detail motor |
| POST | `/api/motor` | Tambah motor |
| PUT | `/api/motor/{id}` | Update motor |
| DELETE | `/api/motor/{id}` | Hapus motor |

**Body POST/PUT:**
```json
{
  "merk": "Honda",
  "tipe": "Beat",
  "nomorPlat": "D 1234 ABC",
  "tahunPembuatan": 2020,
  "nomorRangka": "MH1JFP115LK123456",
  "nomorMesin": "JFP1E1234567",
  "pelangganId": 1
}
```

### Mekanik
| Method | URL | Keterangan |
|--------|-----|------------|
| GET | `/api/mekanik` | Semua mekanik |
| GET | `/api/mekanik?aktif=true` | Mekanik aktif saja |
| GET | `/api/mekanik/{id}` | Detail mekanik |
| POST | `/api/mekanik` | Tambah mekanik |
| PUT | `/api/mekanik/{id}` | Update mekanik |
| PATCH | `/api/mekanik/{id}/toggle-status` | Aktif/non-aktifkan |
| DELETE | `/api/mekanik/{id}` | Hapus mekanik |

**Body POST/PUT:**
```json
{
  "nama": "Agus Wijaya",
  "noTelepon": "081111222233",
  "spesialisasi": "Mesin & Transmisi"
}
```

### Servis Order
| Method | URL | Keterangan |
|--------|-----|------------|
| GET | `/api/servis-order` | Semua order |
| GET | `/api/servis-order?status=MENUNGGU` | Filter by status |
| GET | `/api/servis-order?motorId=1` | Order by motor |
| GET | `/api/servis-order/{id}` | Detail order |
| POST | `/api/servis-order` | Buat order baru |
| PATCH | `/api/servis-order/{id}/status` | Update status |
| DELETE | `/api/servis-order/{id}` | Hapus order |

**Status yang valid:** `MENUNGGU`, `DIKERJAKAN`, `SELESAI`, `DIBATALKAN`

**Body POST (buat order):**
```json
{
  "motorId": 1,
  "mekanikId": 1,
  "keluhan": "Mesin brebet saat panas",
  "detailServis": [
    {
      "tipeItem": "JASA",
      "namaItem": "Ganti Oli Mesin",
      "jumlah": 1,
      "hargaSatuan": 50000
    },
    {
      "tipeItem": "SPAREPART",
      "namaItem": "Filter Udara",
      "jumlah": 1,
      "hargaSatuan": 85000
    }
  ]
}
```

**Body PATCH (update status):**
```json
{
  "status": "DIKERJAKAN",
  "diagnosa": "Karburator kotor, perlu dibersihkan"
}
```

---

## Format Respons

Semua endpoint mengembalikan format:
```json
{
  "success": true,
  "message": "Pesan keterangan",
  "data": { ... }
}
```

---

## Teknologi

- Java 17 + Spring Boot 3
- H2 Database (file-based, data persisten)
- Spring Data JPA / Hibernate
- Maven
