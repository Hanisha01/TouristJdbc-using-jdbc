package com.codegnan.controller;
import java.util.List;
import java.util.Scanner;

import com.codegnan.beans.Guide;
import com.codegnan.exception.GuideNotFoundException;
import com.codegnan.service.GuideService;
import com.codegnan.service.GuideServiceImp;


public class GuideApp {

	public static void main(String[] args) {
		GuideService service = new GuideServiceImp();
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("||==============================================||");
			System.out.println("||         Tourist Guide Management System       ||");
			System.out.println("||==============================================||");
			System.out.println("||========== 1. Add Guide ======================||");
			System.out.println("||========== 2. View all Guides ================||");
			System.out.println("||========== 3. Search Guide By Id =============||");
			System.out.println("||========== 4. Update Guide ===================||");
			System.out.println("||========== 5. Delete Guide ===================||");
			System.out.println("||========== 6. Exit ===========================||");
			System.out.println("||==============================================||");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("\n----- Add Guide -----");
				System.out.print("Enter Guide ID : ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Guide Name : ");
				String name = sc.nextLine();
				System.out.print("Enter Language : ");
				String language = sc.nextLine();
				System.out.print("Enter Experience : ");
				int experience = sc.nextInt();
				Guide guide = new Guide(id, name, language, experience);
				service.addGuide(guide);
				System.out.println("Guide Added Successfully...");
				break;
			case 2:
				System.out.println("\n----- Guide Records -----");
				List<Guide> guides = service.getAll();
				System.out.println("------------------------------------------------");
				System.out.println("ID\tNAME\t\tLANGUAGE\tEXPERIENCE");
				System.out.println("------------------------------------------------");
				for (Guide g : guides) {
					System.out.println(g);
				}
				break;
			case 3:
				System.out.println("\n----- Search Guide -----");
				System.out.print("Enter Guide ID : ");
				int searchId = sc.nextInt();
				try {
					Guide g = service.getGuideByID(searchId);
					System.out.println("Guide Found");
					System.out.println("--------------------------------");
					System.out.println("ID         : " + g.getId());
					System.out.println("Name       : " + g.getName());
					System.out.println("Language   : " + g.getLanguage());
					System.out.println("Experience : " + g.getExperience());
				} catch (GuideNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 4:
				System.out.println("\n----- Update Guide -----");
				System.out.print("Enter Guide ID : ");
				int updateId = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter New Name : ");
				String updateName = sc.nextLine();
				System.out.print("Enter New Language : ");
				String updateLanguage = sc.nextLine();
				System.out.print("Enter New Experience : ");
				int updateExperience = sc.nextInt();
				Guide updateGuide = new Guide(updateId, updateName, updateLanguage, updateExperience);
				try {
					service.updateGuide(updateGuide);
					System.out.println("Guide Updated Successfully");
				} catch (GuideNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 5:
				System.out.println("\n----- Delete Guide -----");
				System.out.print("Enter Guide ID : ");
				int deleteId = sc.nextInt();
				try {
					service.deleteGuide(deleteId);
					System.out.println("Guide Deleted Successfully");
				} catch (GuideNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 6:
				System.out.println("\nThank You For Using Tourist Guide Management System");
				break;
			default:
				System.out.println("\nInvalid Choice... Please Try Again");
			}
		} while (choice != 6);
		sc.close();
	}
}
