package jdbc_project;

import java.util.Scanner;
import jdbc_project_model.Crecketer_Model;
import jdbc_project_utils.Crecketer;

public class App {
	public static void main(String[] args) {
		Crecketer_Model cm = new Crecketer_Model();
		Scanner sc = new Scanner(System.in);
		System.out.println("HELLO PROGRAMER UES BELOW FUNCTIONALITY:\n" + "1. Insert the Cricketer Data\n"
				+ "2. Update the Cricketer Name\n" + "3. Fetch All The Cricketers Data\n"
				+ "4. Fetch All The Cricketers Data Reverse\n" + "5. Fetch The data Using Cricketer Id\n"
				+ "6. Fetch the Cricketer Data Stored Procedures\n"
				+ "7. Fetch the Cricketer Data Specific Stored Procedures\n"
				+ "8. Update the Cricketer Name By Stored Procedures\n"
				+ "9. Delete the Cricketer Data By Id using Stored Procedures\n" + "0. Exit");
		System.out.println("============================================================================");
		System.out.print("Enter your choice: ");
		int ch = sc.nextInt();
		System.out.println("============================================================================");
		switch (ch) {
		case 1:
			System.out.println("Enter the Cricketer Data: ");
			System.out.println("Enter the name : ");
			String name = sc.next();
			System.out.println("Enter the country : ");
			String country = sc.next();
			System.out.println("Enter the age : ");
			int age = sc.nextInt();
			System.out.println("Enter the matches : ");
			int matches = sc.nextInt();
			System.out.println("Enter the runs : ");
			int runs = sc.nextInt();
			System.out.println("Enter the wickets : ");
			int wickets = sc.nextInt();
			System.out.println("Enter the catches : ");
			int catches = sc.nextInt();
			System.out.println("Enter the mom : ");
			int mom = sc.nextInt();
			System.out.println("Enter the average : ");
			float average = sc.nextFloat();

			Crecketer c = new Crecketer(name, country, age, matches, runs, wickets, catches, mom, average);
			boolean res = cm.insertData(c);
			if (res == true) {
				System.out.println("Data is inserted.");
				System.out.println("(Y --> to Continue, N --> End)");
				if (sc.next().equalsIgnoreCase("y")) {
					main(null);
				} else {
					System.exit(0);
				}
			}
			break;

		case 2:
			System.out.println("Enetr the Id: ");
			int id = sc.nextInt();
			System.out.println("Enter te Name: ");
			name = sc.next();
			cm.updateName(id, name);

			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}

		case 3:
			cm.fetchAllData();
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 4:
			cm.fetchAllDataReverse();
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 5:
			System.out.println("Enter the Id: ");
			id = sc.nextInt();
			cm.fetchById(id);
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 6:
			cm.fetchDataByProc();
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 7:
			System.out.println("Enter the Id: ");
			id = sc.nextInt();
			cm.fetchSpecificDataByProc(id);
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 8:
			System.out.println("Enter the Id: ");
			id = sc.nextInt();
			System.out.println("Enter the Name: ");
			name = sc.next();
			cm.updateByProcName(id, name);
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 9:
			System.out.println("Enter the Id: ");
			id = sc.nextInt();
			cm.deleteByIdProc(id);
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		case 0:
			System.out.println("Out of the Program");
			System.out.println("(Y --> to Continue, N --> End)");
			if (sc.next().equalsIgnoreCase("y")) {
				main(null);
			} else {
				System.exit(0);
			}
			break;

		default:
			break;
		}
	}
}
