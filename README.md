# 🔐 Guess the Code Game (Java Console)

**RU:**  
Это ещё один мой учебный проект на Java — консольная игра "Угадай код" (вариант игры **Быки и коровы**).  
Она показывает работу с **перечислениями (enum), файлами, историей игр, валидацией ввода и случайной генерацией кода**.  

**EN:**  
This is another learning project in Java — the console game "Guess the Code" (similar to **Bulls and Cows**).  
It demonstrates usage of **enums, file operations, game history logging, input validation, and random code generation**.  

---

## ⚡ Функционал / Features

**RU:**
- Выбор уровня сложности:  
  - 🟢 Easy — 2 цифры  
  - 🟡 Medium — 4 цифры  
  - 🔴 Hard — 6 цифр  
- Установка лимита попыток (по умолчанию `50`)  
- Подсказки в стиле "Быки и коровы"  
- Сохранение истории игр в файл `records.txt`  
- Просмотр истории (уровень, лимит, попытки, победы, поражения)  

**EN:**
- Difficulty levels:  
  - 🟢 Easy — 2 digits  
  - 🟡 Medium — 4 digits  
  - 🔴 Hard — 6 digits  
- Set attempt limit (default `50`)  
- Hints using "Bulls and Cows" mechanics  
- Game history saved to `records.txt`  
- View past games (level, limit, attempts, wins, losses)  

---

## 🛠️ Технологии / Technologies
- Java 24  
- `enum` (Difficulty levels)  
- `Scanner` для пользовательского ввода  
- `FileWriter` и `BufferedReader` для записи/чтения истории игр  
- `Collections.shuffle` для генерации случайного кода  

---

## 🚀 Как запустить / How to run
1. Склонировать проект:
   ```bash
   git clone https://github.com/your-username/guess-code-game.git
    ```
2. Скомпилировать:
    ```bash
    javac src/mini_games/GuessCodeGame/*.java -d out
    ```
3. Запустить:
     ```bash
    java -cp out mini_games.GuessCodeGame.GuessCode
    ```

---

# 🔮 Возможные улучшения   /   Possible improvements

**RU:**

- Добавить выбор длины кода вручную

- Сохранять рекорды с именами игроков

- Сделать визуализацию (GUI через JavaFX)

- Добавить мультиплеер (игрок против игрока)

**EN:**

- Allow custom code length selection

- Save highscores with player names

- Add GUI (JavaFX) visualization

- Add multiplayer (player vs. player)
---


## 👤 Author
- Serhii Karpuk
