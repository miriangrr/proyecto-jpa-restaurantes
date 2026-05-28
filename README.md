 # reservas_restaurantes

Mirian González - DAW

 ### 1. Función
gestiona restaurantes, mesas, clientes y reservas. tiene consultas en jpql para sacar recaudacion, clientes frecuentes y reservas por ciudad.

 ### 2. base de datos
* restaurantes (1 a muchas mesas)
* mesas (1 a muchas reservas)
* clientes (1 a muchas reservas)
* reservas (guarda los datos y el estado como string)

###  3. requisitos
* java 21
* hibernate 7.3.1.final
* mysql
* maven y lombok
 
###  4. pasos para configurar y ejecutar
1.
   crear la base de datos en mysql:
```sql   
create database restaurantes_db;
```

2.
cambiar usuario y contraseña si hace falta en src/main/resources/meta-inf/persistence.xml:
```
<property name="jakarta.persistence.jdbc.user" value="tu_usuario"/>
<property name="jakarta.persistence.jdbc.password" value="tu_contraseña"/>
```

3.
clonar o abrir el proyecto en tu ide, asegurarte de que mysql esté activo y ejecutar la clase Main.java.
maven se encargará de descargar las dependencias, meter los datos de prueba automáticamente y sacar las consultas por consola.
