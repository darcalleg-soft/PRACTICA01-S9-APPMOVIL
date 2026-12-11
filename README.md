# Práctica S9 · Toolbar, NavigationView y Fragments

Aplicaciones Móviles · Unidad 2 · Tema 8. Una sola Activity con `MaterialToolbar`, `DrawerLayout`,
`NavigationView` (cabecera + 7 opciones) y un `NavHostFragment` que intercambia los fragments.

- Android Views + XML + Kotlin · minSdk 24 · compileSdk/targetSdk 37 · AGP 9.5 (Kotlin integrado)
- Dependencias: appcompat 1.8.0, material 1.14.0, drawerlayout 1.2.0, navigation-fragment/ui 2.10.2, circleimageview 3.1.0

## Estructura

| Ruta | Contenido |
|---|---|
| `app/src/main/java/com/practica01s9appmovil` | `MainActivity.kt` y los fragments Home, Clientes, Productos, Noticias, Revistas, Videos, TikTok y Detalle |
| `res/layout` | `activity_main.xml`, `nav_header.xml`, un `fragment_*.xml` por fragment |
| `res/menu` | `drawer_menu.xml` (7 destinos) y `toolbar_menu.xml` (acción "Información") |
| `res/navigation` | `nav_graph.xml`: destinos, acción `action_clientes_to_detalle` e Inicio como `startDestination` |
| `res/drawable` | `header_uteq`, `me` y los iconos `ic_home`, `ic_person`, `ic_inventory`, `ic_noticias`, `ic_revistas`, `ic_videos`, `ic_tiktok` |
| `res/values` | `themes.xml` (Material 3 NoActionBar), `colors.xml` (verdes UTEQ), `strings.xml` |

## Verificación (capturas en `capturas/`)

| Prueba | Resultado | Qué lo produce |
|---|---|---|
| Abrir la app | Inicio visible (`01_inicio.png`) | `app:startDestination="@id/homeFragment"` en `nav_graph.xml` |
| Abrir menú ☰ | Cabecera, iconos e Inicio resaltado (`02_menu.png`) | `app:headerLayout` / `app:menu` en `NavigationView`; `checkableBehavior="single"` |
| 7 opciones | Cambian fragment, título y selección (`03_clientes.png`) | ids del menú = ids del graph + `NavigationUI.setupWithNavController(navView, navController)` |
| Clientes → Detalle | Flecha ← y Toolbar visible (`04_detalle.png`) | `findNavController().navigate(R.id.action_clientes_to_detalle)`; Detalle fuera de `AppBarConfiguration` |
| Atrás en Detalle | Vuelve a Clientes (`05_atras_clientes.png`) | `app:defaultNavHost="true"` |
| Atrás con menú abierto | Solo cierra el panel (`06_atras_cierra_menu.png`) | `OnBackPressedCallback` + `SimpleDrawerListener` en `MainActivity` |
| Rotar pantalla | Se conserva Detalle (`07_rotacion_detalle.png`) | El `NavHostFragment` restaura su pila; no se reinstala el fragment inicial |
| Volver a Inicio | Regresa sin duplicar Inicio (`08_volver_inicio.png`) | `popBackStack(R.id.homeFragment, false)` en `DetalleFragment` |

Los insets edge-to-edge se aplican al `main_content` con `ViewCompat.setOnApplyWindowInsetsListener`.

> Personalización: cambia tu nombre en `strings.xml` (`nombre_usuario`) y reemplaza `res/drawable/me.xml`
> por tu foto (`me.png` o `me.jpg`, borrando el `.xml`); igual con `header_uteq` si tienes la imagen institucional.
