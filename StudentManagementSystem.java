import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ids = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();
        LinkedList<String> attendance = new LinkedList<>();
        while (true) {
            System.out.println("\n====================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================\n");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Remove Student");
            System.out.println("6. Add Student Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Remove Attendance");
            System.out.println("9. Display Student Statistics");
            System.out.println("10. Sort Student Names");
            System.out.println("11. Exit\n");
            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("\nEnter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Student Marks: ");
                    int mark = sc.nextInt();
                    sc.nextLine();
                    if (mark < 0 || mark > 100) {
                        System.out.println("\nInvalid Marks! Please enter marks between 0 and 100.");
                    } else {
                        ids.add(id);
                        names.add(name);
                        marks.add(mark);
                        System.out.println("\nStudent Added Successfully!");
                    }
                    break;
                case 2:
                    if (names.isEmpty()) {
                        System.out.println("\nNo student records available.");
                    } else {
                        System.out.println("\n--------- STUDENT RECORDS ---------\n");
                        System.out.printf("%-10s %-18s %s%n", "ID", "Student Name", "Marks");
                        for (int i = 0; i < names.size(); i++) {
                            System.out.printf("%-10d %-18s %d%n", ids.get(i), names.get(i), marks.get(i));
                        }
                        System.out.println("\nTotal Students: " + names.size());
                    }
                    break;
                case 3:
                    System.out.print("\nEnter Student Name: ");
                    String searchName = sc.nextLine();
                    if (names.contains(searchName)) {
                        int idx = names.indexOf(searchName);
                        System.out.println("\nStudent Found!\n");
                        System.out.println("ID: " + ids.get(idx));
                        System.out.println("Name: " + names.get(idx));
                        System.out.println("Marks: " + marks.get(idx));
                    } else {
                        System.out.println("\nStudent not found!");
                    }
                    break;
                case 4:
                    System.out.print("\nEnter Student Name: ");
                    String updateName = sc.nextLine();
                    if (names.contains(updateName)) {
                        int idx = names.indexOf(updateName);
                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();
                        sc.nextLine();
                        if (newMarks < 0 || newMarks > 100) {
                            System.out.println("\nInvalid Marks! Please enter marks between 0 and 100.");
                        } else {
                            marks.set(idx, newMarks);
                            System.out.println("\nStudent Marks Updated Successfully!");
                            System.out.println("Updated Record -> ID: " + ids.get(idx) + ", Name: " + names.get(idx) + ", Marks: " + marks.get(idx));
                        }
                    } else {
                        System.out.println("\nStudent not found!");
                    }
                    break;
                case 5:
                    System.out.print("\nEnter Student Name: ");
                    String removeName = sc.nextLine();
                    if (names.contains(removeName)) {
                        int idx = names.indexOf(removeName);
                        ids.remove(idx);
                        names.remove(idx);
                        marks.remove(idx);
                        System.out.println("\nStudent Removed Successfully!");
                        System.out.println("Updated Student List: " + names);
                    } else {
                        System.out.println("\nStudent not found!");
                    }
                    break;
                case 6:
                    System.out.print("\nEnter Student Name for Attendance: ");
                    String attName = sc.nextLine();
                    System.out.println("1. Add Normally");
                    System.out.println("2. Add at Beginning");
                    System.out.println("3. Add at End");
                    System.out.print("Choose Option: ");
                    int attOption = sc.nextInt();
                    sc.nextLine();
                    if (attOption == 2) {
                        attendance.addFirst(attName);
                    } else if (attOption == 3) {
                        attendance.addLast(attName);
                    } else {
                        attendance.add(attName);
                    }
                    System.out.println("\nAttendance Marked Successfully!");
                    break;
                case 7:
                    if (attendance.isEmpty()) {
                        System.out.println("\nNo students in attendance list.");
                    } else {
                        System.out.println("\nPresent Students: " + attendance);
                        System.out.println("Total Present Students: " + attendance.size());
                        System.out.print("Search Student in Attendance (or press Enter to skip): ");
                        String checkAtt = sc.nextLine();
                        if (!checkAtt.isEmpty()) {
                            if (attendance.contains(checkAtt)) {
                                System.out.println(checkAtt + " is present.");
                            } else {
                                System.out.println(checkAtt + " is not in the attendance list.");
                            }
                        }
                    }
                    break;
                case 8:
                    if (attendance.isEmpty()) {
                        System.out.println("\nAttendance list is already empty.");
                    } else {
                        System.out.println("\n1. Remove Specific Student");
                        System.out.println("2. Clear All Attendance");
                        System.out.print("Choose Option: ");
                        int remOption = sc.nextInt();
                        sc.nextLine();
                        if (remOption == 2) {
                            attendance.clear();
                            System.out.println("\nAll attendance records cleared!");
                        } else {
                            System.out.print("Enter Student Name to Remove: ");
                            String remAttName = sc.nextLine();
                            if (attendance.contains(remAttName)) {
                                attendance.remove(remAttName);
                                System.out.println("\nRemoved " + remAttName + " from attendance.");
                            } else {
                                System.out.println("\nStudent not found in attendance list!");
                            }
                        }
                    }
                    break;
                case 9:
                    if (marks.isEmpty()) {
                        System.out.println("\nNo student records available for statistics.");
                    } else {
                        int highest = marks.get(0);
                        int lowest = marks.get(0);
                        double sum = 0;
                        int above75 = 0;
                        for (int m : marks) {
                            if (m > highest) {
                                highest = m;
                            }
                            if (m < lowest) {
                                lowest = m;
                            }
                            if (m > 75) {
                                above75++;
                            }
                            sum += m;
                        }
                        double average = sum / marks.size();
                        System.out.println("\nTotal Students: " + names.size());
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);
                        System.out.printf("Average Marks: %.2f%n", average);
                        System.out.println("Students Above 75: " + above75);
                    }
                    break;
                case 10:
                    if (names.isEmpty()) {
                        System.out.println("\nNo student names to sort.");
                    } else {
                        ArrayList<String> sortedNames = new ArrayList<>(names);
                        Collections.sort(sortedNames);
                        System.out.println("\nAlphabetical Order: " + sortedNames);
                        Collections.reverse(sortedNames);
                        System.out.println("Reverse Order: " + sortedNames);
                    }
                    break;
                case 11:
                    System.out.println("\nExiting Student Management System...");
                    sc.close();
                    return;
                default:
                    System.out.println("\nInvalid Choice! Please enter a number between 1 and 11.");
            }
            System.out.println("\n------------------------------------");
        }
    }
}