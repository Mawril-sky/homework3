//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// Задание 1
        int a = 2052458658;
        byte b = 127;
        short c = 30258;
        long d = 6456812648965489L;
        float e = 1.456f;
        double f = 4.5654;
        System.out.println("Значение переменной a c типом int равно " +a);
        System.out.println("Значение переменной b c типом byte равно " +b);
        System.out.println("Значение переменной c c типом short равно " + c);
        System.out.println("Значение переменной d c типом long равно " + d);
        System.out.println("Значение переменной e c типом float равно " + e);
        System.out.println("Значение переменной f c типом double равно " + f);

//Задание 2
        byte g = 67;
        double h = 27.12;
        long q = 987678965549L;
        float w = 2.786f;
        short t = 569;
        short y = 27897;
        short u = -159;

// Задание 3
        byte class1 = 23;
        byte class2 = 27;
        byte class3 = 30;
        int allchild = class1 + class2 + class3;
        short paper = 480;
        int childPaper = paper / allchild;
        System.out.println("На каждого ученика рассчитано " + childPaper + " листов бумаги.");

//Задание 4
        byte boatle2Min = 16;
        int boatle1Min = boatle2Min / 2;
        byte min20 = 20;
        byte day = 1;
        byte threeDays = 3;
        byte mounth = 30;
        int dayMin = 60 * 24;
        int threeDaysMin = dayMin * threeDays;
        int mounthMin = mounth * dayMin;
        System.out.println("За " + min20 + " минут машина произвела " +boatle1Min*min20 + " штук бутылок.");
        System.out.println("За " + day + " день машина произвела " +boatle1Min*dayMin + " штук бутылок.");
        System.out.println("За " + threeDays + " дня машина произвела " +boatle1Min*threeDaysMin + " штук бутылок.");
        System.out.println("За " + mounth + " месяц машина произвела " +boatle1Min*mounthMin + " штук бутылок.");
//Задание 5
        byte need = 120;
        byte white = 2;
        byte brown = 4;
        int oneClass = white+brown;
        int resultClass = need/oneClass;
        int whiteClass = resultClass*white;
        int brownClass = resultClass*brown;
        System.out.println("В школе, где " +resultClass+ " классов, нужно " + whiteClass + " банок белой краски и " +brownClass+ " банок коричневой краски.");

//Задача 6
        byte banan = 5;
        short milk = 200;
        byte iceCream = 2;
        byte egg = 4;

        int bananCal = 80 * banan;
        short milkCal = (short)((milk / 100)  * 105);
        short iceCreamCal = (short)((iceCream * 100));
        short eggCal = (short) ((egg * 70));
        short allCal = (short)(bananCal + milkCal + iceCreamCal + eggCal);
        double grPerKg = 1000;
        double weightKg = allCal / grPerKg;
        System.out.println("Вес завтрака " + allCal + " граммах, вес завтрака в кг составляет " + weightKg);
//Задача 7
        short kg = 7;
        double oneDay250 = 0.250;
        double oneDay500 = 0.500;
        short for250 = (short) (kg / oneDay250);
        short for500 = (short) (kg / oneDay500);
        System.out.println("Если каждый день сбрасывать по "+ oneDay250 + " грамм, то понадобиться " + for250 + " дней.");
        System.out.println("Если каждый день сбрасывать по "+ oneDay500 + " грамм, то понадобиться " + for500 + " дней.");

//Задание 8

        int m = 67760;
        int z = 83690;
        int k = 76230;

// До повышения сумма в год
        int my = m * 12;
        int zy = z * 12;
        int ky = k * 12;


// Увеличение зарплаты на 10%
        m = (int) ((int) m + (float)(m * 0.1));
        z =(int) ((int) z + (float)(z * 0.1));
        k = (int) ((int) k + (float)(k * 0.1));

// Зарплата после повышения на 10% в год

        int mya = m * 12;
        int zya = z * 12;
        int kya = k * 12;


        System.out.println(mya);
        System.out.println ("Маша теперь получает " + m + " рублей. Годовой доход вырос на " + (mya - my) + " рублей.");
        System.out.println ("Денис теперь получает " + z + " рублей. Годовой доход вырос на " + (zya - zy) + " рублей.");
        System.out.println ("Кристина теперь получает " + k + " рублей. Годовой доход вырос на " + (kya - ky) + " рублей.");
        }
    }
