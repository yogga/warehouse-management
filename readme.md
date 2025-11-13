##  Cara Menjalankan :

1. **Clone dan masuk ke direktori**
```bash
git clone <your-repo>
cd warehouse-management
```

2. **Build project**
```bash
mvn clean install
```

3. **Run application**
```bash
mvn spring-boot:run
```

4. **Akses**
- API: http://localhost:8080
- H2 Console: http://localhost:8080/h2-console

---

## API Endpoints :

### Items
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/items | Get all items |
| GET | /api/items/{id} | Get item by ID |
| POST | /api/items | Create item |
| PUT | /api/items/{id} | Update item |
| DELETE | /api/items/{id} | Delete item |

### Variants
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/variants | Get all variants |
| GET | /api/variants/{id} | Get variant by ID |
| GET | /api/items/{itemId}/variants | Get variants by item |
| POST | /api/items/{itemId}/variants | Create variant |
| PUT | /api/variants/{id} | Update variant |
| DELETE | /api/variants/{id} | Delete variant |
| POST | /api/variants/{id}/sell | Process sale |
| POST | /api/variants/{id}/restock | Restock |

---

##  Test API dengan cURL :

```bash
# Get all items
curl http://localhost:8080/api/items

# Create item
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"name":"Hoodie","description":"Warm hoodie"}'

# Create variant
curl -X POST http://localhost:8080/api/items/1/variants \
  -H "Content-Type: application/json" \
  -d '{"name":"Hoodie-XL-Black","sku":"HOD-XL-BLK","price":250000,"stockQuantity":30}'

# Process sale
curl -X POST http://localhost:8080/api/variants/1/sell \
  -H "Content-Type: application/json" \
  -d '{"quantity":5}'

# Restock
curl -X POST http://localhost:8080/api/variants/1/restock \
  -H "Content-Type: application/json" \
  -d '{"quantity":20}'
```

---

##  Design Decisions :

1. **Layered Architecture**: Controller → Service → Repository
2. **Stock at Variant Level**: Setiap variant punya stock sendiri
3. **Pessimistic Locking**: Untuk prevent race condition saat sale
4. **DTO Pattern**: Memisahkan data transfer objects dari entity models untuk security dan API contract management. DTOs mencakup:
   - **ItemRequestDto & ItemResponseDto**: Untuk operasi Item
   - **VariantRequestDto & VariantResponseDto**: Untuk operasi Variant
   - **SaleRequestDto**: Untuk proses penjualan