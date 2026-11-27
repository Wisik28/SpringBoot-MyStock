UNTUK BACKEND
src/main/
├── java/commystock/mystock/
│   ├── MystockApplication.java
│   │
│   ├── config/                         # Konfigurasi global
│   │   ├── SecurityConfig.java         # Aturan RBAC (CASHIER, WAREHOUSE, MANAGER)
│   │   ├── JwtAuthenticationFilter.java
│   │   └── CorsConfig.java             # Izinkan akses dari Next.js
│   │
│   ├── common/                         # Utilitas lintas fitur
│   │   ├── exception/
│   │   │   ├── GlobalExceptionHandler.java  # @RestControllerAdvice (409, 403, 404)
│   │   │   └── InsufficientStockException.java
│   │   └── dto/
│   │       └── ApiResponse.java
│   │
│   ├── auth/                           # UC1: Login & Autentikasi JWT
│   │   ├── AuthController.java
│   │   ├── AuthService.java
│   │   ├── JwtService.java
│   │   └── dto/ (LoginRequest, AuthResponse)
│   │
│   ├── user/                           # UC9: Kelola Akun User & Role
│   │   ├── UserController.java
│   │   ├── UserService.java
│   │   ├── UserRepository.java
│   │   ├── entity/ (User.java, Role.java)
│   │   └── dto/ (CreateUserRequest, UserResponse)
│   │
│   ├── product/                        # UC5: Kelola Master Produk & Kategori
│   │   ├── ProductController.java
│   │   ├── CategoryController.java
│   │   ├── ProductService.java
│   │   ├── ProductRepository.java
│   │   ├── CategoryRepository.java
│   │   ├── entity/ (Product.java, Category.java)
│   │   └── dto/ (ProductRequest, ProductResponse)
│   │
│   ├── inventory/                      # UC6 & UC7: Stok Masuk, Opname, Log Mutasi
│   │   ├── InventoryController.java
│   │   ├── InventoryService.java
│   │   ├── StockMovementRepository.java
│   │   ├── entity/ (StockMovement.java, MovementType.java)
│   │   └── dto/ (StockInRequest, OpnameRequest, MovementResponse)
│   │
│   ├── transaction/                    # UC2, UC3, UC4: Checkout POS, Riwayat, Void
│   │   ├── TransactionController.java
│   │   ├── TransactionService.java     # Logika @Transactional & locking stok
│   │   ├── TransactionRepository.java
│   │   ├── entity/ (Transaction.java, TransactionItem.java, PaymentMethod.java)
│   │   └── dto/ (CheckoutRequest, TransactionResponse)
│   │
│   └── report/                         # UC8: Lihat & Ekspor Laporan Penjualan
│       ├── ReportController.java
│       ├── ReportService.java          # Query agregasi & generator CSV
│       └── dto/ (SalesSummaryResponse)
│
└── resources/
    ├── application.yml                 # Koneksi Supabase PostgreSQL & JWT secret
    └── db/migration/
        └── V1__init_schema.sql         # Migrasi Flyway sesuai ERD.


UNTUK FRONTEND
src/
├── middleware.ts                       # Proteksi rute & redirect berdasarkan role JWT
│
├── app/
│   ├── layout.tsx
│   ├── page.tsx                        # Redirect otomatis ke /pos, /inventory, atau /dashboard
│   │
│   ├── (auth)/
│   │   └── login/
│   │       └── page.tsx                # UC1: Halaman Login
│   │
│   └── (dashboard)/
│       ├── layout.tsx                  # Sidebar dinamis sesuai role user
│       │
│       ├── pos/
│       │   └── page.tsx                # UC2: Layar Kasir, Keranjang, & Cetak Struk
│       │
│       ├── transactions/
│       │   └── page.tsx                # UC3 & UC4: Riwayat Transaksi & Tombol Void (Manager)
│       │
│       ├── inventory/
│       │   ├── page.tsx                # UC5: Tabel Master Produk & Kategori
│       │   ├── stock-in/
│       │   │   └── page.tsx            # UC6: Form Stok Masuk & Stock Opname
│       │   └── movements/
│       │       └── page.tsx            # UC7: Tabel Log Pergerakan Stok (Read-only)
│       │
│       ├── dashboard/
│       │   └── page.tsx                # UC8: Grafik Omzet, Profit, & Ekspor CSV
│       │
│       └── users/
│           └── page.tsx                # UC9: Manajemen Akun Kasir & Gudang
│
├── components/
│   ├── ui/                             # Komponen dasar (Button, Table, Modal, Badge)
│   ├── layout/                         # Sidebar, Navbar, RoleGuard
│   ├── pos/                            # ProductSearch, CartPanel, ReceiptPrint
│   └── inventory/                      # ProductFormModal, LowStockBadge
│
├── lib/
│   ├── api.ts                          # Axios/Fetch instance dengan interceptor JWT
│   └── auth.ts                         # Helper decode JWT & cek role
│
└── types/                              # Interface TypeScript yang sesuai dengan DTO Spring Boot
    ├── auth.ts
    ├── product.ts
    ├── inventory.ts
    └── transaction.ts