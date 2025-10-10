# 🧾 Generación automática de documentación Java con PDF y GitHub Actions

Este proyecto demuestra cómo generar **documentación Java (Javadoc)** automáticamente y subirla al repositorio junto con una **versión en PDF**, usando **Maven** y **GitHub Actions**.  
Además, la documentación HTML se publica automáticamente mediante **GitHub Pages**.

---

# a) Herramientas utilizadas y comandos ejecutados

**Herramientas:**
- **Java 17** (Temurin)
- **Maven 3.8+**
- **Maven Javadoc Plugin**
- **GitHub Actions** (para automatización CI/CD)
- **wkhtmltopdf** (para convertir HTML a PDF)
- **GitHub Pages** (para publicar la documentación HTML)

**Comandos ejecutados durante el proceso:**
```bash
# Generar la documentación Java
mvn -B clean javadoc:javadoc

# Crear carpetas de salida
mkdir -p docs/html
mkdir -p docs/pdf

# Copiar la documentación HTML generada
cp -r target/site/apidocs/* docs/html/

# Convertir cada HTML a PDF
find docs/html -name "*.html" | while read file; do
  filename=$(basename "$file" .html)
  wkhtmltopdf --enable-local-file-access "$file" "docs/pdf/${filename}.pdf"
done
```

# b) Ejemplo de código documentado

[Enlace a Saludar.java](src/main/java/com/example/Saludar.java)

#Fragmento de código del ejemplo
```java
    /**
     * Muestra un saludo personalizado por consola.
     *
     * @param nombre El nombre de la persona a saludar. 
     */
    public static void saludo(String nombre) {
        System.out.println("Hola " + nombre);
    }
```

# c) Formatos generados (HTML + otro) y enlaces a cada uno

- HTML: [Documentación HTML](docs/html/index.html)  
- PDF: [Documentación PDF](docs/pdf/index.pdf)

# d) Explicación breve del workflow

Este workflow se ejecuta automáticamente con cada **push** a la rama `master`. Su función es generar la documentación Javadoc, convertirla a PDF y subir ambos formatos al repositorio.  

Pasos principales:  
1. **Checkout** del repositorio con credenciales activas.  
2. **Configurar Java 17** para Maven.  
3. **Generar Javadoc HTML** y copiarlo a `docs/html`.  
4. **Instalar wkhtmltopdf**.  
5. **Convertir HTML a PDF** en `docs/pdf`.  
6. **Commit y push** de los cambios a `master`.  

De esta forma, la documentación siempre se mantiene actualizada automáticamente.

# f) Evidencia de configuración SSH para GitHub

```bash
ssh -T git@github.com
Hi Aranaaa00! You've successfully authenticated, but GitHub does not provide shell access.
```
# g) Cómo clonar el repositorio

```bash
git clone https://github.com/Aranaaa00/2526_DAW_u1_action1_1
```

#Cuestionario

# a) Herramientas de generación de documentación
- **Javadoc** con Maven para convertir todo lo documentado en html
- **wkhtmltopdf** para generar PDF a partir del HTML  

# b) Documentación de componentes.
```java
/**
* Muestra un saludo personalizado por consola.
*
* @param nombre El nombre de la persona a saludar. 
*/
public static void saludo(String nombre) {
    System.out.println("Hola " + nombre);
}
```
- El estilo de documentación que he usado ha sido JavaDoc

# c) Multiformato
- Convierte todos los archivos HTML en /docs/html a PDF y los guarda en /docs/pdf
``` bash
find docs/html -name "*.html" | while read file; do
  filename=$(basename "$file" .html)
  wkhtmltopdf --enable-local-file-access "$file" "docs/pdf/${filename}.pdf"
done
```

# d) Colaboración en GitHub

GitHub facilita mantener la documentación actualizada cuando colaboran varias personas mediante pull requests y revisiones. Esto permite revisar los cambios antes de integrarlos.  
Además, los checks de CI ejecutan automáticamente el workflow de documentación en cada push, y la protección de ramas asegura que solo los cambios revisados y aprobados se fusionen en `master`.

# e) Control de versiones.
- Archivos java y yml del proyecto
- Actualización del yml
- Actualización archivo yml

Los mensajes de commit actuales no son muy descriptivos, ya que no explican claramente los cambios realizados.  

# f) Accesibilidad y seguridad

- Repositorio privado para el acceso.  
- Uso de roles y equipos en GitHub para gestionar permisos.  
- Autenticación mediante SSH y tokens en el workflow para push seguro.  
- Protección de ramas para que solo cambios revisados puedan fusionarse en `master`.

# g) Instalación/uso documentados.

[Ver sección de instalación y uso](#d-explicación-breve-del-workflow)   
[Ver sección de herramientas y comandos](#a-herramientas-utilizadas-y-comandos-ejecutados)

# h) Integración continua

El workflow es CI porque automatiza la generación y actualización de la documentación cada vez que hay cambios en el repositorio.  
Se ejecuta automáticamente con el comando git push a la rama master, asi siempre estara actualizado los HTML y PDF sin tener que hacerlo a mano.