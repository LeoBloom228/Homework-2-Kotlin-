import kotlin.random.Random

fun main() {
    do {
        val (maxNumber, maxAttempts) = chooseDifficulty()
        playGame(maxNumber, maxAttempts)
    } while (askToRepeat())
    println("Спасибо за игру!")
}

// Reads an integer from the console; asks again until the input is valid
fun readInt(prompt: String, min: Int, max: Int): Int {
    while (true) {
        print(prompt)
        val number = readlnOrNull()?.trim()?.toIntOrNull()   // String? -> Int?
        if (number != null && number in min..max) {
            return number
        }
        println("Введите целое число от $min до $max.")
    }
}

// Returns Pair(max number, number of attempts)
fun chooseDifficulty(): Pair<Int, Int> {
    println()
    println("Выберите уровень сложности:")
    println("1 - Лёгкий (от 0 до 10, 3 попытки)")
    println("2 - Средний (от 0 до 100, 7 попыток)")
    println("3 - Сложный (от 0 до 100, 5 попыток)")
    println("4 - Свои настройки")
    return when (readInt("Ваш выбор: ", 1, 4)) {
        1 -> Pair(10, 3)
        2 -> Pair(100, 7)
        3 -> Pair(100, 5)
        else -> {
            val max = readInt("Максимальное число (от 1 до 1000000): ", 1, 1_000_000)
            val attempts = readInt("Количество попыток (от 1 до 100): ", 1, 100)
            Pair(max, attempts)
        }
    }
}

fun playGame(maxNumber: Int, maxAttempts: Int) {
    val secret = Random.nextInt(0, maxNumber + 1)   // upper bound is exclusive
    println("Я загадал число от 0 до $maxNumber. У вас $maxAttempts попыток.")

    for (attempt in 1..maxAttempts) {
        val guess = readInt("Попытка $attempt из $maxAttempts: ", 0, maxNumber)
        when {
            guess == secret -> {
                println("Победа! Вы угадали число $secret с попытки номер $attempt.")
                return
            }
            guess < secret -> println("Загаданное число больше.")
            else -> println("Загаданное число меньше.")
        }
    }
    println("Вы проиграли. Было загадано число $secret.")
}

fun askToRepeat(): Boolean {
    return readInt("Повторить игру еще раз? 1 - да/0 - нет: ", 0, 1) == 1
}