#!/bin/bash

# ============================================================================
# EJEMPLOS DE CURL PARA TESTING DE LA API REST
# BASE URL: http://localhost:8080
# ============================================================================

echo "================= EJEMPLOS DE CURL PARA TESTING ================="

# ============================================================================
# PRODUCTOS - GET
# ============================================================================
echo ""
echo "=== PRODUCTOS - GET ==="
echo ""

echo "1. Obtener todos los productos:"
echo "curl http://localhost:8080/api/v1/productos"
echo ""

echo "2. Obtener solo productos activos:"
echo "curl http://localhost:8080/api/v1/productos/activos"
echo ""

echo "3. Obtener producto por ID:"
echo "curl http://localhost:8080/api/v1/productos/1"
echo ""

echo "4. Obtener producto por SKU:"
echo "curl http://localhost:8080/api/v1/productos/sku/RTX4090-001"
echo ""

echo "5. Obtener productos por categoría:"
echo "curl http://localhost:8080/api/v1/productos/categoria/Tarjetas%20Gráficas"
echo ""

echo "6. Buscar productos por nombre:"
echo "curl http://localhost:8080/api/v1/productos/buscar?nombre=RTX"
echo ""

# ============================================================================
# PRODUCTOS - CREATE (POST)
# ============================================================================
echo ""
echo "=== PRODUCTOS - CREATE (POST) ==="
echo ""

echo "7. Crear nuevo producto:"
echo 'curl -X POST http://localhost:8080/api/v1/productos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "RTX 4090",
    "descripcion": "Tarjeta gráfica de alta gama NVIDIA",
    "precio": 1999.99,
    "stock": 5,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090-001"
}'"'"
echo ""

echo "8. Crear otro producto:"
echo 'curl -X POST http://localhost:8080/api/v1/productos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "i9-13900K",
    "descripcion": "Procesador Intel de 13ª generación",
    "precio": 699.99,
    "stock": 12,
    "categoria": "Procesadores",
    "sku": "I9-13900K-001"
}'"'"
echo ""

# ============================================================================
# PRODUCTOS - UPDATE (PUT)
# ============================================================================
echo ""
echo "=== PRODUCTOS - UPDATE (PUT) ==="
echo ""

echo "9. Actualizar producto completo:"
echo 'curl -X PUT http://localhost:8080/api/v1/productos/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "RTX 4090 Ti",
    "descripcion": "Tarjeta gráfica mejorada",
    "precio": 2499.99,
    "stock": 3,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090TI-001",
    "activo": true,
    "rating": 4.9
}'"'"
echo ""

# ============================================================================
# PRODUCTOS - PARTIAL UPDATE (PATCH)
# ============================================================================
echo ""
echo "=== PRODUCTOS - PARTIAL UPDATE (PATCH) ==="
echo ""

echo "10. Actualizar solo el precio:"
echo 'curl -X PATCH http://localhost:8080/api/v1/productos/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "precio": 1899.99
}'"'"
echo ""

echo "11. Actualizar solo el stock:"
echo 'curl -X PATCH http://localhost:8080/api/v1/productos/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "stock": 10
}'"'"
echo ""

# ============================================================================
# PRODUCTOS - DELETE
# ============================================================================
echo ""
echo "=== PRODUCTOS - DELETE ==="
echo ""

echo "12. Eliminar producto (hard delete):"
echo "curl -X DELETE http://localhost:8080/api/v1/productos/1"
echo ""

echo "13. Desactivar producto (soft delete):"
echo "curl -X DELETE http://localhost:8080/api/v1/productos/2/desactivar"
echo ""

# ============================================================================
# CATEGORÍAS - GET
# ============================================================================
echo ""
echo "=== CATEGORÍAS - GET ==="
echo ""

echo "14. Obtener todas las categorías:"
echo "curl http://localhost:8080/api/v1/categorias"
echo ""

echo "15. Obtener categoría por ID:"
echo "curl http://localhost:8080/api/v1/categorias/1"
echo ""

echo "16. Obtener categoría por nombre:"
echo "curl http://localhost:8080/api/v1/categorias/nombre/Tarjetas%20Gráficas"
echo ""

# ============================================================================
# CATEGORÍAS - CREATE (POST)
# ============================================================================
echo ""
echo "=== CATEGORÍAS - CREATE (POST) ==="
echo ""

echo "17. Crear nueva categoría:"
echo 'curl -X POST http://localhost:8080/api/v1/categorias \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "Tarjetas Gráficas",
    "descripcion": "GPUs para gaming de alta gama"
}'"'"
echo ""

echo "18. Crear otra categoría:"
echo 'curl -X POST http://localhost:8080/api/v1/categorias \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "Procesadores",
    "descripcion": "CPUs Intel y AMD"
}'"'"
echo ""

# ============================================================================
# CATEGORÍAS - UPDATE (PUT)
# ============================================================================
echo ""
echo "=== CATEGORÍAS - UPDATE (PUT) ==="
echo ""

echo "19. Actualizar categoría completa:"
echo 'curl -X PUT http://localhost:8080/api/v1/categorias/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "Tarjetas Gráficas",
    "descripcion": "GPUs NVIDIA y AMD para gaming",
    "activo": true
}'"'"
echo ""

# ============================================================================
# CATEGORÍAS - PARTIAL UPDATE (PATCH)
# ============================================================================
echo ""
echo "=== CATEGORÍAS - PARTIAL UPDATE (PATCH) ==="
echo ""

echo "20. Actualizar solo descripción de categoría:"
echo 'curl -X PATCH http://localhost:8080/api/v1/categorias/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "descripcion": "GPUs NVIDIA RTX y AMD para gaming profesional"
}'"'"
echo ""

# ============================================================================
# CATEGORÍAS - DELETE
# ============================================================================
echo ""
echo "=== CATEGORÍAS - DELETE ==="
echo ""

echo "21. Eliminar categoría:"
echo "curl -X DELETE http://localhost:8080/api/v1/categorias/1"
echo ""

echo "22. Desactivar categoría:"
echo "curl -X DELETE http://localhost:8080/api/v1/categorias/2/desactivar"
echo ""

# ============================================================================
# PEDIDOS - GET
# ============================================================================
echo ""
echo "=== PEDIDOS - GET ==="
echo ""

echo "23. Obtener todos los pedidos:"
echo "curl http://localhost:8080/api/v1/pedidos"
echo ""

echo "24. Obtener pedido por ID:"
echo "curl http://localhost:8080/api/v1/pedidos/1"
echo ""

echo "25. Obtener pedido por número:"
echo "curl http://localhost:8080/api/v1/pedidos/numero/PED-ABC12345"
echo ""

echo "26. Obtener pedidos de un cliente:"
echo "curl http://localhost:8080/api/v1/pedidos/cliente/cliente@example.com"
echo ""

echo "27. Obtener pedidos por estado:"
echo "curl http://localhost:8080/api/v1/pedidos/estado/PENDIENTE"
echo ""

# ============================================================================
# PEDIDOS - CREATE (POST)
# ============================================================================
echo ""
echo "=== PEDIDOS - CREATE (POST) ==="
echo ""

echo "28. Crear nuevo pedido:"
echo 'curl -X POST http://localhost:8080/api/v1/pedidos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "emailCliente": "cliente@example.com",
    "montoTotal": 3899.98,
    "notas": "Entrega urgente"
}'"'"
echo ""

# ============================================================================
# PEDIDOS - UPDATE (PUT)
# ============================================================================
echo ""
echo "=== PEDIDOS - UPDATE (PUT) ==="
echo ""

echo "29. Actualizar pedido completo:"
echo 'curl -X PUT http://localhost:8080/api/v1/pedidos/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "emailCliente": "nuevo@example.com",
    "montoTotal": 4500.00,
    "estado": "PROCESANDO",
    "notas": "Cambio de dirección"
}'"'"
echo ""

# ============================================================================
# PEDIDOS - PARTIAL UPDATE (PATCH)
# ============================================================================
echo ""
echo "=== PEDIDOS - PARTIAL UPDATE (PATCH) ==="
echo ""

echo "30. Cambiar solo el estado del pedido:"
echo 'curl -X PATCH http://localhost:8080/api/v1/pedidos/1 \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "estado": "ENVIADO",
    "notas": "Enviado por DHL"
}'"'"
echo ""

# ============================================================================
# PEDIDOS - DELETE
# ============================================================================
echo ""
echo "=== PEDIDOS - DELETE ==="
echo ""

echo "31. Eliminar pedido:"
echo "curl -X DELETE http://localhost:8080/api/v1/pedidos/1"
echo ""

echo "32. Cancelar pedido:"
echo "curl -X DELETE http://localhost:8080/api/v1/pedidos/2/cancelar"
echo ""

# ============================================================================
# ERRORES ESPERADOS
# ============================================================================
echo ""
echo "=== ERRORES ESPERADOS PARA TESTING ==="
echo ""

echo "33. Error 400 - Producto sin nombre:"
echo 'curl -X POST http://localhost:8080/api/v1/productos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "precio": 1999.99,
    "stock": 5,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090-001"
}'"'"
echo ""

echo "34. Error 400 - Precio negativo:"
echo 'curl -X POST http://localhost:8080/api/v1/productos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "RTX 4090",
    "precio": -100,
    "stock": 5,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090-001"
}'"'"
echo ""

echo "35. Error 404 - Producto no encontrado:"
echo "curl http://localhost:8080/api/v1/productos/999"
echo ""

echo "36. Error 400 - SKU duplicado:"
echo 'curl -X POST http://localhost:8080/api/v1/productos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "nombre": "Producto 2",
    "precio": 999.99,
    "stock": 5,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090-001"
}'"'"
echo ""

echo "37. Error 400 - Email inválido en pedido:"
echo 'curl -X POST http://localhost:8080/api/v1/pedidos \'
echo '  -H "Content-Type: application/json" \'
echo '  -d '"'"'{
    "emailCliente": "email-invalido",
    "montoTotal": 1999.99
}'"'"
echo ""

echo ""
echo "================= FIN DE EJEMPLOS ================="
