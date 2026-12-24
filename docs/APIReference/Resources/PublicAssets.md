# PublicAssets

Ficheros públicos del plugin que carga el navegador, como los scripts, las hojas de estilo, las letras, las animaciones
y las imágenes de una página.
Los sirve el CDN de la plataforma, en una dirección pública y absoluta que no cambia nunca. *Disponible desde la versión
2.10.0.*

Un fichero se nombra por su contenido: la huella SHA-256 de sus bytes en hexadecimal en minúsculas, un punto y su
extensión. La extensión fija el tipo con que se sirve:

| Extensión | Tipo |
|---|---|
| `js` | `text/javascript` |
| `json` | `application/json` |
| `css` | `text/css` |
| `woff2` | `font/woff2` |
| `riv` | `application/octet-stream` |
| `webp` | `image/webp` |
| `avif` | `image/avif` |
| `png` | `image/png` |
| `jpg` | `image/jpeg` |

Como un nombre tiene siempre el mismo contenido, un fichero no cambia nunca y se sirve con caché inmutable. Para saber si
ya se ha subido un fichero basta con buscarlo por su nombre.

Los ficheros están separados por comercio y por plugin: un plugin no puede leer ni escribir los de otro plugin ni los de
otro comercio.

```java

@Resource
private PublicAssets publicAssets;

```

## Constantes

- **String** NAME_PATTERN: patrón de un nombre válido, `^[0-9a-f]{64}\.(js|json|css|woff2|riv|webp|avif|png|jpg)$`.
- **int** MAX_FILE_SIZE: tamaño máximo de un fichero en bytes (5 MB).

## Métodos disponibles

- List<PublicAsset> find(Collection<String> names): Devuelve los ficheros que existen entre los nombres indicados, cada
  uno con su dirección. Un nombre que no cumple *NAME_PATTERN* no se encuentra nunca.

- PublicAsset store(String name, byte[] content): Guarda un fichero y lo devuelve con su dirección. Guardar un fichero
  que ya existe lo deja como estaba, porque su nombre fija su contenido. Lanza *IllegalArgumentException* si el nombre no
  cumple *NAME_PATTERN*, si el contenido pasa de *MAX_FILE_SIZE* o si su huella SHA-256 no es la de su nombre.

Los dos métodos lanzan *[PluginResourceException](PluginResourceException.md)* si el almacén no está disponible.

**PublicAsset** es un *record* con:

- **String** name(): el nombre del fichero.
- **String** url(): su dirección pública y absoluta, que no cambia nunca.
- **long** size(): su tamaño en bytes.

## Ejemplo: subir solo los ficheros que faltan

```java

Map<String, byte[]> files = ...;
Set<String> stored = publicAssets.find(files.keySet())
	.stream()
	.map(PublicAsset::name)
	.collect(Collectors.toSet());
for (Map.Entry<String, byte[]> file : files.entrySet()) {
	if (!stored.contains(file.getKey())) {
		publicAssets.store(file.getKey(), file.getValue());
	}
}

```
