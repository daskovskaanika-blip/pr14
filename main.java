package main;

import java.time.LocalDateTime;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LocalDateTime[] dates = new LocalDateTime[50];
        String[] notes = new String[50];

        int count = 0;

        while (true) {
            System.out.println("\n1 - додати запис");
            System.out.println("2 - видалити запис");
            System.out.println("3 - переглянути всі записи");
            System.out.println("0 - вихід");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    if (count >= 50) {
                        System.out.println("щоденник заповнений!");
                        break;
                    }

                    try {
                        System.out.println("введіть дату (рік місяць день):");
                        int y = scanner.nextInt();
                        int m = scanner.nextInt();
                        int d = scanner.nextInt();
                        scanner.nextLine();


                        LocalDateTime newEntryDate = LocalDateTime.of(y, m, d, 0, 0);

                        System.out.println("Введіть текст запису:");
                        String text = scanner.nextLine();

                        dates[count] = newEntryDate;
                        notes[count] = text;
                        count++;

                        System.out.println("запис додано!");

                    } catch (Exception e) {
                        System.out.println("некоректне введення!");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("введіть дату для видалення (рік місяць день):");
                        int y = scanner.nextInt();
                        int m = scanner.nextInt();
                        int d = scanner.nextInt();
                        scanner.nextLine();


                        LocalDateTime targetForDelete = LocalDateTime.of(y, m, d, 0, 0);

                        boolean found = false;

                        for (int i = 0; i < count; i++) {

                            if (dates[i].isEqual(targetForDelete)) {
                                for (int j = i; j < count - 1; j++) {
                                    dates[j] = dates[j + 1];
                                    notes[j] = notes[j + 1];
                                }
                                count--;
                                found = true;
                                System.out.println("запис видалено!");
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("запис не знайдено!");
                        }

                    } catch (Exception e) {
                        System.out.println("некоректне введення!");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("записів немає.");
                    } else {
                        for (int i = 0; i < count; i++) {

                            System.out.println(dates[i].toLocalDate() + " -> " + notes[i]);
                        }
                    }
                    break;

                default:
                    System.out.println("невірний вибір!");
            }
        }
        scanner.close();
    }
}