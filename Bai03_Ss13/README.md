# Bai03_Ss13 - Flash Sale Concurrency

## Nhanh gon
- Bai tap 4 duoc trien khai bang Hibernate Session + transaction.
- Chien luoc chong overselling: Pessimistic Write Lock khi tru kho.
- Neu tranh chap lock: tra ve thong bao than thien.
## API test nhanh
- `POST /api/flash-sale/checkout`
- Body:
```json
{
  "productId": 1,
  "buyerName": "Nguyen Van A",
  "quantity": 1
}
```

## Chay test don gian
```powershell
.\gradlew.bat test --tests "com.example.bai03_ss13.model.PrescriptionAssociationTest"
```

