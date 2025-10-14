# Respuestas Técnicas

### 1. ¿Cómo funciona el mapa OSMDroid en el proyecto?
El `MapFragment` inicializa el mapa con:
```kotlin
map.setTileSource(TileSourceFactory.MAPNIK)
map.controller.setCenter(GeoPoint(-33.48, -70.65))
map.controller.setZoom(13.0)
```
Esto configura la fuente de mapas y centra la vista. Los marcadores se agregan con `addMarker`.

### 2. ¿Cómo se integran los marcadores personalizados?
Se usan drawables como `ic_marker_supermarket.xml` y se asignan así:
```kotlin
marker.icon = resources.getDrawable(R.drawable.ic_marker_supermarket, null)
```
Esto permite íconos diferentes para cada punto.

### 3. ¿Cómo se guarda una compra en Room?
Room se configura con `@Entity` para Compra y DetalleCompra. El DAO define:
```kotlin
@Insert
suspend fun insertCompra(compra: Compra)
```
Esto permite persistir datos localmente.
