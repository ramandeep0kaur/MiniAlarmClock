import java.util.Scanner;

public class MiniAlarmClock {
    static String[] alarms = new String[10];  // max 10 alarms
    static int alarmCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to Mini Alarm Clock\n");

        while (true) {
            showMenu();
            choice = getIntInput(sc);

            switch (choice) {
                case 1:
                    setAlarm(sc);
                    break;
                case 2:
                    showAlarms();
                    break;
                case 3:
                    deleteAlarm(sc);
                    break;
                case 4:
                    simulateClock();
                    break;
                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1-5.");
            }
        }
    }

    static void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Set Alarm");
        System.out.println("2. Show Alarms");
        System.out.println("3. Delete Alarm");
        System.out.println("4. Start Clock Simulation");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    static int getIntInput(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void setAlarm(Scanner sc) {
        if (alarmCount >= alarms.length) {
            System.out.println("Alarm limit reached (max " + alarms.length + ")");
            return;
        }
        sc.nextLine();  // clear buffer
        System.out.print("Enter alarm time in HH:MM (24-hour) format: ");
        String time = sc.nextLine();

        if (!isValidTime(time)) {
            System.out.println("Invalid time format! Please try again.");
            return;
        }

        if (isAlarmDuplicate(time)) {
            System.out.println("Alarm at this time already exists.");
            return;
        }

        alarms[alarmCount++] = time;
        System.out.println("Alarm set for " + time);
    }

    static void showAlarms() {
        if (alarmCount == 0) {
            System.out.println("No alarms set.");
            return;
        }
        System.out.println("\nCurrent Alarms:");
        for (int i = 0; i < alarmCount; i++) {
            System.out.println((i + 1) + ". " + alarms[i]);
        }
    }

    static void deleteAlarm(Scanner sc) {
        if (alarmCount == 0) {
            System.out.println("No alarms to delete.");
            return;
        }
        showAlarms();
        System.out.print("Enter alarm number to delete: ");
        int delNum = getIntInput(sc);

        if (delNum < 1 || delNum > alarmCount) {
            System.out.println("Invalid alarm number.");
            return;
        }

        // Shift alarms left to delete selected alarm
        for (int i = delNum - 1; i < alarmCount - 1; i++) {
            alarms[i] = alarms[i + 1];
        }
        alarms[alarmCount - 1] = null;
        alarmCount--;
        System.out.println("Alarm deleted.");
    }

    static void simulateClock() {
        System.out.println("\nStarting clock simulation...");

        for (int hour = 0; hour < 24; hour++) {
            for (int min = 0; min < 60; min++) {
                String currentTime = String.format("%02d:%02d", hour, min);
                System.out.println("Time: " + currentTime);

                for (int i = 0; i < alarmCount; i++) {
                    if (alarms[i].equals(currentTime)) {
                        System.out.println(">>> ALARM! Time is " + currentTime + " <<<");
                    }
                }
            }
        }

        System.out.println("Clock simulation ended.");
    }

    static boolean isValidTime(String time) {
        if (time == null) return false;
        if (!time.matches("\\d{2}:\\d{2}")) return false;

        String[] parts = time.split(":");
        int h, m;
        try {
            h = Integer.parseInt(parts[0]);
            m = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return false;
        }

        return (h >= 0 && h < 24) && (m >= 0 && m < 60);
    }

    static boolean isAlarmDuplicate(String time) {
        for (int i = 0; i < alarmCount; i++) {
            if (alarms[i].equals(time)) {
                return true;
            }
        }
        return false;
    }
}
