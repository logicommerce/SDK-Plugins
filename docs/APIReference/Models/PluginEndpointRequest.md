# PluginEndpointRequest

## Descripción

Para la petición en el proceso de un endpoint defindio en **[ApiPluginsService](../Services/ApiPluginsService.md)**

Se recibe parametros relacionados con la petición.

## Métodos

- **String** getHttpMethod()
- **String** getEndpointPath()
- **String** getBody()
- **Map<String, List<String>>** getHeaders()
- **Map<String, List<String>>** getQueryParams()
- **[ApiPluginsAuthenticationType](../Enums/README.md#ApiPluginsAuthenticationType)** getAuthenticationType(): tipo de la definición de autenticación de api-plugins que ha autenticado la petición. Lo informa LogiCommerce, por lo que quien llama no puede falsearlo. Sirve para limitar un endpoint a un tipo de llamante, por ejemplo `JWT` para la tienda y `HEADER` para un tercero. *Disponible desde la versión 2.9.1.*
- **List<MultipartPart>** getParts(): partes de un cuerpo *multipart/form-data*, en el orden en que llegan. Cada parte es un **MultipartPart** (el mismo que usa *[Connection](../Resources/Connection.md)* para enviar ficheros): su nombre (*name()*), y o bien su texto (*value()*), o bien el nombre del fichero (*fileName()*), su tipo (*contentType()*) y sus bytes tal como se enviaron (*content()*); *isFile()* dice cuál de los dos es. Los ficheros se leen de sus partes, porque sus bytes no sobreviven a la conversión a texto de *getBody()*. Con un cuerpo multipart, *getBody()* trae el cuerpo entero como texto solo si ocupa hasta 1 MB; si es mayor, devuelve *null*. Si el cuerpo no se puede partir (está mal formado o a una parte le falta el nombre), la lista está vacía y *getBody()* trae el cuerpo entero como texto, como en versiones anteriores. Con cualquier otro tipo de cuerpo, la lista está vacía. *Disponible desde la versión 2.10.0.*
