# GroceryJetPackCompApp 🛒 - Estudo de Jetpack Compose

Este projeto é uma aplicação Android simples desenvolvida para fins de aprendizagem, focada na construção de interfaces modernas utilizando **Jetpack Compose**. A aplicação apresenta uma lista de compras (frutas e vegetais) organizada por categorias.

## 🎯 Objetivos de Estudo

O objetivo principal deste projeto foi praticar os seguintes conceitos:
- **LazyColumn**: Renderização eficiente de listas de grandes dimensões.
- **Sticky Headers**: Implementação de cabeçalhos que ficam fixos no topo durante o scroll.
- **Composables Personalizados**: Criação de componentes reutilizáveis (`MyCustomHeader`, `MyCustomItem`).
- **Gestão de Recursos**: Utilização de imagens (`painterResource`) e strings.
- **Layouts**: Uso de `Column`, `Spacer`, `Card` e `Modifier` para estilização.

## 🛠️ Tecnologias Utilizadas

- **Kotlin**: Linguagem de programação.
- **Jetpack Compose**: Toolkit moderno para construção de UI nativa.
- **Material 3**: Design system da Google para Android.

## 📂 Estrutura do Código

### 1. Modelo de Dados (`Item.kt`)
Define a estrutura de cada produto na lista:

```kotlin
data class Item(
    val title: String,
    val description: String,
    val image: Int // ID do recurso da imagem
)
```

### 2. UI Principal (`MainActivity.kt`)
- **`LazyColumnWithStickyHeader`**: O componente principal que agrupa os dados num `Map` e utiliza a função `stickyHeader` da API experimental do Compose.
- **`MyCustomHeader`**: Estiliza os títulos das categorias (Frutas/Vegetais) com um fundo colorido.
- **`MyCustomItem`**: Define o aspeto de cada produto utilizando um `Card` que contém uma `Image` e `Text`.

## 🚀 Como Executar

1. Clona este repositório.
2. Abre o projeto no **Android Studio (Koala ou superior)**.
3. Sincroniza o Gradle.
4. Executa num Emulador ou Dispositivo Físico com API 24+.

## 💡 Notas de Implementação

- **API Experimental**: Foi utilizada a anotação `@OptIn(ExperimentalFoundationApi::class)` para permitir o uso do `stickyHeader`.
- **Escalamento de Imagem**: Usou-se `ContentScale.Crop` para garantir que as imagens dos produtos preenchem o espaço do card de forma harmoniosa.

---
**Nota de Estudo:** Este projeto serve como base para entender como o Compose lida com listas complexas e organização de componentes.
