Project 1. Battleship (20 points)
Create a console Battleship game against the computer.
Starting data and assumptions
•
Two 10×10 char[][] boards; ~ = water, S = ship, X = hit, o = miss.
•
For this simplified version, each side has three single-cell ships. Player places ships manually, computer randomly.
•
Hide unhit computer ships from the player.
Required functionality
1. Display both boards, hiding computer ship locations.
2. Accept player shots as row and column numbers 0–9; computer responds with a random unused shot.
3. Reject invalid coordinates and repeated shots without losing a turn.
4. Report hit/miss and track remaining ships.
5. End when one side has lost all ships; display the winner and valid shot count.
6. Optional challenge: multi-cell ships with overlap checks.
Example interaction
Your shot: row 2, column 4 Hit! Computer shot: row 6, column 1 Miss.
Test cases to demonstrate
•
Reject duplicate ship placement.
•
Reject repeated shots.
•
Computer must not repeat a shot.
•
End correctly after all three ships are hit.
Marking

перевод на русский

Проект 1. Морской бой (20 баллов)
Создайте консольную игру в морской бой против компьютера.
Исходные данные и предположения
•
Два игровых поля размером 10×10 символов; ~ = вода, S = корабль, X = попадание, o = промах.

•
В этой упрощенной версии у каждой стороны по три одноклеточных корабля. Игрок размещает корабли вручную, компьютер — случайным образом.

•
Скрыть от игрока не попавшие корабли компьютера.
Требуемая функциональность
1. Отобразить оба игровых поля, скрывая местоположение кораблей компьютера.

2. Принимать выстрелы игрока как номера строк и столбцов от 0 до 9; компьютер отвечает случайным неиспользованным выстрелом.

3. Отклонять неверные координаты и повторные выстрелы без потери хода.

4. Сообщать о попаданиях/промахах и отслеживать оставшиеся корабли.

5. Завершить игру, когда одна из сторон потеряет все корабли; отобразить победителя и количество действительных выстрелов.

6. Дополнительное задание: многоклеточные корабли с проверкой на перекрытие.

Пример взаимодействия
Ваш выстрел: строка 2, столбец 4. Попадание! Выстрел компьютера: строка 6, столбец 1. Промах.
Тестовые случаи для демонстрации:
•
Отклонить повторное размещение кораблей.

•
Отклонить повторные выстрелы.

•
Компьютер не должен повторять выстрел.

•
Завершить правильно после попадания во все три корабля.
Маркировка