//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("задание 1");
        int firstFriday = 3;
        int totalMessages = 0;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
                totalMessages++;
            }
        }
        if (totalMessages >= 4 && totalMessages <= 5) {
            System.out.println("Количество напоминаний в месяце: " + totalMessages);
        } else {
            System.out.println("Количество напоминаний: " + totalMessages + ". Проверьте правильность первого дня пятницы.");
        }

        System.out.printf("задание 2");
        int distance = 0;
        int totalDistance = 42195;
        int step = 500;
        do {
            distance += step;
            if (distance <= totalDistance) {
                int remaining = totalDistance - distance;
                System.out.println("Держитесь! Осталось " + remaining + " метров.");
            }
        } while (distance < totalDistance);

        System.out.printf("задание 3");
        System.out.println("Первая версия (while):");
        calculateWhile();
        System.out.println("\nВторая версия (for):");
        calculateFor();
    }

    private static void calculateWhile() {
        int budget = 1000;
        int days = 0;
        int currentDay = 1;

        while (budget > 0) {
            if (currentDay % 5 == 0) {
                days++;
                currentDay++;
                continue;
            }
            budget -= 100;
            days++;
            currentDay++;
        }
        System.out.println("Количество дней: " + days);
    }

    private static void calculateFor() {
        int budget = 1000;
        int days = 0;
        int currentDay = 1;

        for (int i = 1; i <= 30; i++) {
            if (currentDay % 5 == 0) {
                days++;
                currentDay++;
                continue;
            }

            if (budget > 0) {
                budget -= 100;
                days++;
                currentDay++;
            } else {
                break;
            }
        }
        System.out.println("Количество дней: " + days);

        System.out.printf("задание 4");
        int month = 0;
        double total = 0;
        while (true) {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total += total * 0.07;
            }
            System.out.printf("Месяц %d: сумма накоплений = %.2f ₽\n", month, total);
            if (total >= 12000000) {
                System.out.println("Цель достигнута за " + month + " месяцев!");
                break;
            }

                System.out.printf("задание 5");
            double charge = 20.0;
            int minute = 0;
            int overheats = 0;

            while (charge < 100 && overheats <= 3) {
                minute++;
                if (minute % 10 == 0) {
                    overheats++;
                    System.out.println("Перегрев! Зарядка прерывается на 2 минуты. Всего перегревов: " + overheats);
                    minute += 2;
                    if (overheats == 3) {
                        System.out.println("Зарядка прекращена из-за перегрева.");
                        break;
                    }
                    continue;
                }
                charge += 2;
                if (charge > 100) {
                    charge = 100;
                }
            }
            System.out.println("Время зарядки составило " + minute + " минут.");
            System.out.println("Текущий заряд: " + charge + "%");
            }
        }
    }


