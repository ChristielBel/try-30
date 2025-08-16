# 🗺️ Try30 — Activity Roadmap

Try30 — это компактное Android-приложение на Jetpack Compose, где пользователь выбирает хобби/активности из “карты”, запускает задание и отмечает его выполненным. 

## 📱 О приложении
В приложении есть лента карточек с заданиями (изображение, название, описание и сложность), экран текущего задания и отметка выполнения. Навигация реализована через Navigation Compose, состояние — во ViewModel с StateFlow.

## ✨ Особенности
- 🎨 Современный UI на Material 3: аккуратные карточки, градиент оверлей, бейджи сложности
- 🧭 Navigation Compose: два экрана — список и детали текущего задания
- 🧠 ViewModel + StateFlow: единый источник истины для списка и текущей активности
- 📚 Difficulty Chip: наглядная сложность (Easy/Medium/Hard) с цветовой индикацией
- ✅ Completed state: выполненные задания визуально отличаются (бейдж/полупрозрачность)
- 🚀 Производительность: LazyColumn, стабильные key, без лишних скроллов и recomposition
- 🌙 Поддержка темной и светлой темы

## 📸 Скриншоты

<p align="center">
  <img src="https://github.com/user-attachments/assets/391ee50f-9fca-4103-80a0-55ad6bb3be6c" alt="screenshot" width="300"/>
  &nbsp;&nbsp;&nbsp;&nbsp;
  <img src="https://github.com/user-attachments/assets/90226b63-bdd9-4879-a248-b13b8c295f95" alt="screenshot" width="300"/>
</p>
<p align="center">
  <img src="https://github.com/user-attachments/assets/223e433a-9565-4f3a-8447-a2b8da1d7c89" alt="screenshot" width="300"/>
  &nbsp;&nbsp;&nbsp;&nbsp;
  <img src="https://github.com/user-attachments/assets/885174cc-886e-4b1d-ac13-9e481b3ce100" alt="screenshot" width="300"/>
</p>
