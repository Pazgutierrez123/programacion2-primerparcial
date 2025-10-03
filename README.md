
# ClinicaPlus
Aplicación Android (Java) con Room/SQLite, CRUD, ViewBinding, RecyclerView, BottomNavigation y Navigation Graph.

## Tablas
- pacientes (CRUD completo)
- medicos
- especialidades
- medico_especialidad (N:M)
- citas (CRUD completo)

## Requisitos de build
- Android Gradle Plugin 8.13.0
- Gradle 8.13
- JDK 17
- compileSdk 35 / targetSdk 35

## Cómo ejecutar
1. Abrir en Android Studio (Narwhal o superior).
2. Asegúrate de tener **Gradle Wrapper** en 8.13 y JDK 17.
3. Click en **Run** para emulador o dispositivo físico.

## Funcionalidades
- BottomNavigation: Inicio, Pacientes, Citas
- Toolbar integrada con Navigation
- CRUD Pacientes y Citas (crear, listar, editar, eliminar)
- ViewBinding en Activities, Fragments y Adapters
- Icono de app personalizado

## Estructura
`com.example.clinicaplus`
- `data/entities`: Entidades Room
- `data/dao`: DAOs
- `data/db`: Database
- `ui/*`: Fragments, Activity, Adapters

## GitHub
Subir a un repo llamado **programacion2-primerparcial**.
```bash
git init
git add .
git commit -m "ClinicaPlus - primer parcial"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/programacion2-primerparcial.git
git push -u origin main
```
