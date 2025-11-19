/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activity;

/**
 *
 * @author ljapo
 */import java.util.Scanner;


class User {
    String n;
    String i;
    String r;
    String p;

    User(String n, String i, String r, String p) {
        this.n = n;
        this.i = i;
        this.r = r.toLowerCase();
        this.p = p;
    }
}
class PermissionManager {
    String getP(User u) {
        switch (u.r) {
            case "student":
                return "View Only";
            case "teacher":
                return "VIEW + EDIT";
            case "admin":
                return "Full Access";
            default:
                return "No Access";
        }
    }
}
class SecurityLayer{
    
    boolean checkP(User u, String p) {
        return u.p.equals(p);
    }

    //2fa
    boolean check2FA(String c) {
        return c.equals("123456");
    }

    
    boolean blockBad(String a) {
        String al = a.toLowerCase();
        if (al.contains("delete") || al.contains("drop") || al.contains("hack")) {
            System.out.println("Blocked Action!");
            return false;
        }
        return true;
    }
}

public class Activity {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        //Accounts
        User stu = new User("mak", "1325", "student", "1234");
        User tea = new User("neto", "2077", "teacher", "1234");
        User adm = new User("rone", "6677", "admin", "1234");

        PermissionManager ms = new PermissionManager();
        SecurityLayer sl = new SecurityLayer();

        while (true) {
            System.out.println("Select Account to Login:");
            System.out.println("1. Student");
            System.out.println("2. Teacher");
            System.out.println("3. Admin");
            System.out.print("Enter choice (1-3): ");

            String ch = s.nextLine();
            User cu = null;
            switch (ch) {
                case "1":
                    cu = stu;
                    break;
                case "2":
                    cu = tea;
                    break;
                case "3":
                    cu = adm;
                    break;
                default:
                    System.out.println("Invalid choice. Exiting.");
                    s.close();
                    return;
            }

            System.out.println("Logging in as " + cu.n + " (" + cu.r + "), ID: " + cu.i);
          
            boolean pOk = false;
            while (!pOk) {
                System.out.print("Enter Password: ");
                String p = s.nextLine();
                pOk = sl.checkP(cu, p);
                if (!pOk) {
                    System.out.println("Wrong Password.");
                    if (!askR(s)) {
                        System.out.println("Exiting Program. Bye!");
                        s.close();
                        return;
                    }
                }
            }
            boolean tOk = false;
            while (!tOk) {
                System.out.print("Enter 2FA code (hint: 123456): ");
                String c = s.nextLine();
                tOk = sl.check2FA(c);
                if (!tOk) {
                    System.out.println("2FA failed.");
                    if (!askR(s)) {
                        System.out.println("Exiting program. Bye!");
                        s.close();
                        return;
                    }
                }
            }

            System.out.println("Login successful!");
            String per = ms.getP(cu);
            System.out.println("Permission level: " + per);

            if ("student".equals(cu.r)) {
                
                printUT();
                System.out.print("Enter action (" + per + ") to perform: ");
                String a = s.nextLine();
                if (!sl.blockBad(a)) {
                    System.out.println("Action blocked .");
                    continue; 
                }
                if (a.toLowerCase().contains("view")) {
                    System.out.println("Action performed successfully.");
                    s.close();
                    return; 
                } else {
                    System.out.println("You do NOT have permission to perform this action. Back to login.");
                    continue; 
                }
            } else {
                
                while (true) {
                    printUT();
                    System.out.print("Enter action (" + per + ") to perform: ");
                    String a = s.nextLine();
                    if (!sl.blockBad(a)) {
                        System.out.println("Action blocked by security system.");
                        continue; 
                    }
                    boolean allowed = false;
                    if ("FULL ACCESS".equals(per)) {
                        allowed = true;
                    } else if ("VIEW + EDIT".equals(per)) {
                        if (a.toLowerCase().contains("view") || a.toLowerCase().contains("edit")) {
                            allowed = true;
                        }
                    }
                    if (allowed) {
                        System.out.println("Action Successfully Performed.");
                        
                    } else {
                        System.out.println("You do NOT have permission to perform this action.");
                        
                    }
                }
            }
        }
    }  
    private static boolean askR(Scanner s) {
        while (true) {
            System.out.print("Would you like to try again? (y/n): ");
            String i = s.nextLine().trim().toLowerCase();
            if ("y".equals(i)) {
                return true;
            } else if ("n".equals(i)) {
                return false;
            } else {
                System.out.println("Please enter 'y' or 'n'.");
            }
        }
    }
    private static void printUT() {
        System.out.println("\nUser Table:");
        System.out.println("----------------");
        System.out.printf("%-10s | %-4s\n", "Name", "ID");
        System.out.println("----------------");
        System.out.printf("%-10s | %-4s\n", "mak", "1325");
        System.out.printf("%-10s | %-4s\n", "neto", "2077");
        System.out.printf("%-10s | %-4s\n", "rone", "6677");
        //System.out.println();
    }
}