fun main(){
    //1
    println("1 задание")
    val game = "Gta 5"
    val number = 4
    val pi1 = 3.14
    val bykva = 'L'
    println("Моя любимая игра: $game")
    println("Моя любимая цифра: $number")
    println("Значение числа пи: $pi1")
    println("Моя любимая буква алфавита: $bykva")
    //2
    println("2 задание")
    val a = 5
    val b = 6
    println("Исправлены ошибки с помощью подсказок IDE: $a and $b")
    //3
    println("3 задание")
    val pi = 3.14
    val radius = 5
    println("Площадь круга: ${pi * radius * radius}")
    //4
    println("4 задание")
    print("Введите имя: ")
    val name = readln()
    print("Введите год рождения: ")
    val age = readln().toInt()
    println("$name, вам ${2025 - age} лет")
    //5
    println("5 задание")
    print("Введите первое число: ")
    val a1 = readln().toInt()
    print("Введите второе число: ")
    val b1 = readln().toInt()
    println("$a1 + $b1 = ${a1 + b1}")
    println("$a1 - $b1 = ${a1 - b1}")
    println("$a1 * $b1 = ${a1 * b1}")
    //6
    println("6 задание")
    print("Введите трёхзначное число: ")
    val c = readln().toInt()
    val c1 = c / 100
    val c2 = c / 10 % 10
    val c3 = c % 10
    println("$c1 + $c2 + $c3 = ${c1 + c2 + c3}")
    //7
    println("7 задание")
    print("Введите символ разделитель: ")
    val razd = readln()
    print("Введите строку: ")
    val d1 = readln()
    print("Введите строку: ")
    val d2 = readln()
    print("Введите строку: ")
    val d3 = readln()
    println("$d1$razd$d2$razd$d3")
    //8
    println("8 задание")
    print("Введите число: ")
    val chislo = readln().toInt()
    println(chislo)
    println(chislo + 1)
    println(chislo + 2)
    //9
    println("9 задание")
    print("Введите трёхзначное число: ")
    val o = readln().toInt()
    val o1 = o / 100
    val o2 = o / 10 % 10
    val o3 = o % 10
    println("$o3$o2$o1")
    //10
    println("10 задание")
    print("Введите натуральное целое число: ")
    val t = readln().toInt()
    val t1 = t /100%10
    println("Число сотен: $t1")
}