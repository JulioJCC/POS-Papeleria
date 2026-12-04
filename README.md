# Punto de Venta Desktop Papelería
El sistema resuelve las dificultades del control manual permitiendo administrar productos, servicios, inventario, categorías, descuentos y ventas mediante una interfaz gráfica organizada, garantizando la persistencia local de los datos en archivos .JSON

## Para compilar
Dependencias e instrucciones:

### Dependencias
Necesitarás la instalación de las siguientes dependencias.
- **Java 8+** https://www.java.com/es/download/
- **Java JDK 27** https://www.oracle.com/java/technologies/downloads/
- **Visual Studio Code** https://code.visualstudio.com/download
- **Java Platform Extension for Visual Studio Code** *(Descargable dentro de Visual Studio Code)*

Para ejecutarlo correctamente necesitaras del sistema operativo Windows 10/11.

### Instrucciones
- Busca e instala la extensión de Java en VS Code en caso de que no la tengas.
- Abre la carpeta contenedora del código mediante File -> Open Folder... o presionando Ctrl + k y Ctrl + o.
- Presiona el botón "Run Java" localizado en la esquina superior derecha.

## Alcance y funcionalidades principales
- **Administración comercial:** Gestiona, es decir registra, consulta, modifica y desactiva tanto productos como servicios (junto los insumos asociados a los servicios). Clasifica por categorías y configura descuentos aplicables por producto, categoría o total de venta.
- **Gestión de inventario:** Consulta las existencias de productos e insumos disponibles y actualiza el inventario cada vez que una venta es concretada.
- **Punto de venta y cobro:** Registra ventas con cálculo automático de subtotales, descuentos y totales. Selecciona entre tres métodos de pago (Efectivo, tarjeta o transferencia) y procede a la generación del ticket.
- **Reportes:** Consulta los ingresos recaudados, número de ventas realizadas y sus registros junto a su ticket en orden cronológico (El ticket de cada venta enlista los productos y/o servicios vendidos).
- **Persistencia local:** Guarda y carga automáticamente en el sistema los datos en formato .JSON que fueron creados durante su ejecución.

## Colaboradores
- Chan Celmo Julio Jesús
- Gutiérrez Sosa Brandon Alexander
- Mendoza Vázquez José Antonio
- Pool Tamay Luis Fernando
