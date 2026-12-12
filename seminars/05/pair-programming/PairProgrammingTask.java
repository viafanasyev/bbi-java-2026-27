public class PairProgrammingTask {
    public static void main(String[] args) {
        char[][] board = {
            {'К', 'О', 'Т', 'А', 'К'},
            {'Л', 'Е', 'С', 'Р', 'О'},
            {'О', 'К', 'Н', 'О', 'Д'},
            {'Н', 'О', 'Ч', 'Ь', 'Е'},
            {'С', 'О', 'Н', 'Я', 'Р'},
        };

        String target = "КОД";
        // Найти ВСЕ вхождения слова target в board
        // Вывести а-ля "Слово находится по горизонтали, слева направо, первая буква в ячейке (x, y)"
        findWord(board, target);
    }

    public static void findWord(char[][] board, String target) {
        // 1. Найти по горизонтали (отдельный метод)
        // 2. Найти по вертикали (отдельный метод)
        // 3. Найти по диагонали (отдельный метод)
    }
}
