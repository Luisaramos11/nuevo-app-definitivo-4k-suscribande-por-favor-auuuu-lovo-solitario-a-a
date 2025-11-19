# 🚀 Guía de Pruebas con Postman

## 📋 Archivos Incluidos

1. **Backend_API_Tests.postman_collection.json** - Colección de pruebas
2. **Backend_Development.postman_environment.json** - Variables de entorno

## 🔧 Configuración Inicial

### 1. Importar en Postman
1. Abre Postman
2. Click en **Import** 
3. Selecciona ambos archivos JSON
4. La colección aparecerá en tu workspace

### 2. Configurar Variables de Entorno
1. En la esquina superior derecha, selecciona **Backend Development**
2. Verifica que las variables estén configuradas:
   - `base_url`: http://localhost:8080
   - `admin_username`: admin
   - `admin_password`: admin123

## 🧪 Cómo Realizar las Pruebas

### 🔐 Paso 1: Autenticación
1. Ve a **Auth > Login Admin**
2. Click en **Send**
3. Si es exitoso, verás una respuesta con `token`
4. **IMPORTANTE**: Copia el valor del `token` 
5. Ve a las variables de entorno (👁️ ojo en la esquina)
6. Pega el token en la variable `jwt_token`

### ✅ Paso 2: Pruebas Básicas
1. **Test > Hello World** - Verificar que el backend funcione
2. **Test > Login Debug** - Verificar recepción de credenciales
3. **Auth > Login Admin** - Probar login real

### 🔒 Paso 3: Endpoints Protegidos
Una vez que tengas el JWT token, puedes probar:
- **Categories > Get All Categories**
- **Products > Get All Products** 
- **Users > Get All Users**
- **Stats > Get Stats**

## 🐛 Solución de Problemas

### Error: "Could not send request"
- ✅ Verifica que el backend esté ejecutándose en puerto 8080
- ✅ Ejecuta: `java -jar target/backend-1.0.0.jar`

### Error: "getaddrinfo ENOTFOUND"
- ✅ Cambia `localhost` por `127.0.0.1` en la variable `base_url`

### Error: "Credenciales inválidas"
- ✅ Verifica que las credenciales sean:
  - Username: `admin`
  - Password: `admin123`

### Error: "401 Unauthorized"
- ✅ Asegúrate de haber copiado el JWT token correctamente
- ✅ El token debe ir en el header `Authorization: Bearer {token}`

## 📊 Endpoints Disponibles

### 🔐 Autenticación
- `POST /api/auth/login` - Iniciar sesión

### 🧪 Pruebas
- `GET /api/test/hello` - Verificar conectividad
- `POST /api/test/login-debug` - Debug de credenciales

### 📦 Recursos (Requieren JWT)
- `GET /api/categories` - Listar categorías
- `POST /api/categories` - Crear categoría
- `GET /api/products` - Listar productos  
- `POST /api/products` - Crear producto
- `GET /api/users` - Listar usuarios
- `POST /api/users` - Crear usuario
- `GET /api/stats` - Obtener estadísticas

## 🔄 Scripts Automáticos

### Auto-extraer Token JWT
Para hacer la colección más eficiente, agrega este script en la pestaña **Tests** del login:

```javascript
pm.test("Login successful", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.token).to.be.a('string');
    pm.environment.set("jwt_token", jsonData.token);
});
```

## 💡 Consejos
- 🔄 El token JWT expira en 24 horas
- 🔒 Usa diferentes usuarios para probar diferentes roles
- 📝 Guarda las respuestas exitosas como ejemplos
- 🚫 No compartas tokens JWT en repositorios públicos

## 📞 Contacto
Si tienes problemas, revisa los logs del backend y verifica que:
1. MySQL esté ejecutándose (XAMPP)
2. La base de datos `app_mobile_db` exista
3. El backend se haya iniciado sin errores
