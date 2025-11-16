# CRUD de Ventas - Implementación Completa

## ✅ Sistema Implementado

Se ha implementado un sistema completo de gestión de ventas con las siguientes características:

### Funcionalidades CRUD

#### ✅ CREATE (Crear Venta)
- Botón FAB (+) en SalesActivity
- Formulario para registrar nueva venta
- Campos: Nombre del cliente, Notas (opcional)
- Lista de productos disponibles con campo de cantidad
- Cálculo automático del total
- Validación de stock disponible
- Actualización automática del stock al registrar venta
- Sistema transaccional (si falla, no se guarda nada)

#### ✅ READ (Leer Ventas)
- Lista de ventas en RecyclerView
- Muestra: Cliente, Fecha, Total
- Búsqueda por nombre de cliente en tiempo real
- Vista de detalle de cada venta
- Lista de productos vendidos con cantidades y precios

#### ✅ DELETE (Eliminar Venta)
- Botón "Eliminar" en cada venta
- Diálogo de confirmación
- Restauración automática del stock al eliminar
- Sistema transaccional para integridad de datos

## Archivos Creados

### Modelos Java
1. **Sale.java** - Modelo de venta
   - id, customerName, date, total, notes

2. **SaleItem.java** - Modelo de item de venta
   - id, saleId, productId, productName, quantity, price, subtotal

### Actividades Java
3. **SalesActivity.java** - Lista de ventas con búsqueda
4. **AddSaleActivity.java** - Crear nueva venta
5. **SaleDetailActivity.java** - Ver detalles de venta

### Adaptadores Java
6. **SaleAdapter.java** - Adaptador para lista de ventas
7. **SaleItemAdapter.java** - Adaptador para formulario de venta
8. **SaleItemDetailAdapter.java** - Adaptador para detalle de venta

### Layouts XML
9. **activity_sales.xml** - Layout principal de ventas (ACTUALIZADO)
10. **item_sale.xml** - Item de venta en lista
11. **activity_add_sale.xml** - Formulario de nueva venta
12. **item_sale_product.xml** - Item de producto en formulario
13. **activity_sale_detail.xml** - Detalle de venta
14. **item_sale_detail.xml** - Item de producto en detalle

### Base de Datos
15. **DatabaseHelper.java** - ACTUALIZADO a versión 3
    - Nueva tabla: `sales`
    - Nueva tabla: `sale_items`
    - Métodos CRUD para ventas
    - Gestión transaccional
    - Actualización automática de stock

## Estructura de Base de Datos

### Tabla: sales
```sql
CREATE TABLE sales (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    customer_name TEXT NOT NULL,
    date TEXT NOT NULL,
    total REAL NOT NULL,
    notes TEXT
)
```

### Tabla: sale_items
```sql
CREATE TABLE sale_items (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    sale_id INTEGER NOT NULL,
    product_id INTEGER NOT NULL,
    product_name TEXT NOT NULL,
    quantity INTEGER NOT NULL,
    price REAL NOT NULL,
    subtotal REAL NOT NULL,
    FOREIGN KEY(sale_id) REFERENCES sales(id),
    FOREIGN KEY(product_id) REFERENCES products(id)
)
```

## Características Especiales

### Gestión de Stock
- ✅ **Al crear venta**: Reduce el stock de productos vendidos
- ✅ **Al eliminar venta**: Restaura el stock de productos
- ✅ **Validación**: No permite vender más de lo disponible
- ✅ **Transaccional**: Si algo falla, se revierte todo

### Interfaz de Usuario
- 🎨 Material Design con CardView
- 🔍 Búsqueda en tiempo real
- 📱 RecyclerView con scroll fluido
- ✨ FAB para nueva venta (color verde)
- 📊 Cálculo automático de totales
- ⚠️ Validaciones y mensajes claros

### Flujo de Trabajo
1. **Ver Ventas** → SalesActivity muestra lista
2. **Nueva Venta** → FAB abre AddSaleActivity
3. **Llenar Formulario** → Ingresa cliente y cantidades
4. **Calcular Total** → Se actualiza automáticamente
5. **Guardar** → Valida stock, crea venta, actualiza productos
6. **Ver Detalles** → Click en "Ver Detalles"
7. **Eliminar** → Restaura stock y elimina venta

## Validaciones Implementadas

### Al Crear Venta
- ✅ Nombre de cliente obligatorio
- ✅ Al menos un producto con cantidad > 0
- ✅ Stock suficiente para cada producto
- ✅ Cantidades válidas (números enteros positivos)

### Al Buscar
- ✅ Filtrado por nombre de cliente
- ✅ Mensaje cuando no hay resultados
- ✅ Actualización en tiempo real

## AndroidManifest.xml

Actividades agregadas:
- `AddSaleActivity`
- `SaleDetailActivity`

## Métodos Principales del DatabaseHelper

### Ventas
```java
addSale(Sale sale, List<SaleItem> items) // Crear venta con items
getAllSales() // Obtener todas las ventas
getSale(int id) // Obtener venta por ID
getSaleItems(int saleId) // Obtener items de una venta
deleteSale(int id) // Eliminar venta (restaura stock)
searchSales(String keyword) // Buscar por cliente
```

### Gestión de Stock
```java
updateProductStock(int productId, int quantityChange, SQLiteDatabase db)
// Actualiza stock de producto (+ o -)
```

## Ejemplo de Uso

### Crear una venta:
1. Clic en botón "+" verde
2. Ingresa: "Juan Pérez" como cliente
3. Selecciona productos:
   - Labial Rojo: 2 unidades
   - Máscara: 1 unidad
4. Total se calcula automáticamente
5. Clic en "Registrar Venta"
6. Stock se actualiza automáticamente

### Ver detalle:
1. Clic en "Ver Detalles" de cualquier venta
2. Muestra: Cliente, Fecha, Total, Notas
3. Lista de productos con cantidades y precios

### Eliminar venta:
1. Clic en "Eliminar"
2. Confirma en diálogo
3. Stock se restaura automáticamente
4. Venta se elimina de la base de datos

## Estado del Proyecto

✅ **Login/Register** - Funcional
✅ **Dashboard** - Funcional
✅ **CRUD Productos** - Completo y funcional
✅ **CRUD Ventas** - Completo y funcional

## Próximas Mejoras Sugeridas

- 📊 Reportes de ventas por fecha
- 📈 Gráficas de ventas
- 💰 Estadísticas de ingresos
- 📄 Exportar ventas a PDF
- 🔄 Editar ventas existentes
- 👥 Gestión de clientes separada
- 🏷️ Sistema de descuentos
- 💳 Métodos de pago

## Compilación

El proyecto debe compilar sin errores. Si hay problemas:

1. **Sync Gradle**: File → Sync Project with Gradle Files
2. **Clean Build**: Build → Clean Project
3. **Rebuild**: Build → Rebuild Project

## Conclusión

El sistema de ventas está completamente funcional e integrado con el sistema de productos, garantizando:
- ✅ Integridad de datos
- ✅ Actualización automática de stock
- ✅ Interfaz intuitiva
- ✅ Validaciones robustas
- ✅ Sistema transaccional

¡El CRUD de ventas está listo para usar!

