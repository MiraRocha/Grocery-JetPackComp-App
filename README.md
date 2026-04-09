# GroceryJetPackCompApp 🛒 - Estudo de Jetpack Compose

Este projeto é uma aplicação Android simples desenvolvida para fins de aprendizagem, focada na construção de interfaces modernas utilizando **Jetpack Compose**. A aplicação apresenta uma lista de compras (frutas e vegetais) organizada por categorias.

## 🎯 Objetivos de Estudo

O objetivo principal deste projeto foi praticar os seguintes conceitos:
- **LazyColumn**: Renderização eficiente de listas de grandes dimensões.
- **Sticky Headers**: Implementação de cabeçalhos que ficam fixos no topo durante o scroll.
- **Composables Personalizados**: Criação de componentes reutilizáveis (`MyCustomHeader`, `MyCustomItem`).
- **Gestão de Recursos**: Utilização de imagens (`painterResource`) e recursos locais.
- **Safe Areas & Edge-to-Edge**: Uso de `Scaffold`, `innerPadding` e `statusBarsPadding()` para evitar que o conteúdo fique por baixo da câmara ou barra de estado.
- **Layouts**: Uso de `Column`, `Spacer`, `Card` e `Modifier` para estilização.

## 🛠️ Tecnologias Utilizadas

- **Kotlin**: Linguagem de programação.
- **Jetpack Compose**: Toolkit moderno para construção de UI nativa.
- **Material 3**: Design system da Google para Android.

## 📂 Estrutura do Código

### 1. Modelo de Dados (`Item.kt`)
Define a estrutura de cada produto:
```kotlin
data class Item(val title: String, val description: String, val image: Int)
```

### 2. UI Principal (`MainActivity.kt`)
- **`enableEdgeToEdge()`**: Permite que a app use todo o ecrã.
- **`Scaffold`**: Contentor que fornece os `padding values` corretos para evitar sobreposições com elementos do sistema.
- **`statusBarsPadding()`**: Garante que o conteúdo respeita a área da câmara frontal.

## 🚀 Como Executar
1. Abre o projeto no **Android Studio**.
2. Sincroniza o Gradle.
3. Executa num Emulador ou Dispositivo Físico.

## 💡 Notas de Implementação
- **Sticky Headers**: Exigem a anotação `@OptIn(ExperimentalFoundationApi::class)`.
- **Imagens**: Usou-se `ContentScale.Crop` para que as fotos dos produtos fiquem bem enquadradas nos cartões.

---
**Nota de Estudo:** Lidar com a câmara (notch) e barras de sistema é essencial para criar apps profissionais. O uso de `Insets` no Compose facilita muito este processo.

<img width="448" height="936" alt="Captura de ecrã 2026-04-09 101255" src="https://github.com/user-attachments/assets/150c39f0-dbb0-446f-be98-120333a567bd" />
<img width="430" height="928" alt="Captura de ecrã 2026-04-09 101307" src="https://github.com/user-attachments/assets/7bf5435f-dd1b-4dc3-b70b-696003ff45ab" />
