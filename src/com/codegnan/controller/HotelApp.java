package com.codegnan.controller;



import java.util.List;
import java.util.Scanner;

import com.codegnan.beans.Hotel;
import com.codegnan.exception.HotelNotFoundException;
import com.codegnan.service.HotelService;
import com.codegnan.service.HotelServiceImp;

public class HotelApp {

	public static void main(String[] args) {
		HotelService service = new HotelServiceImp();
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("||==============================================||");
			System.out.println("||         Hotel Management System              ||");
			System.out.println("||==============================================||");
			System.out.println("||========== 1. Add Hotel ======================||");
			System.out.println("||========== 2. View all Hotels ================||");
			System.out.println("||========== 3. Search Hotel By Id =============||");
			System.out.println("||========== 4. Update Hotel ===================||");
			System.out.println("||========== 5. Delete Hotel ===================||");
			System.out.println("||========== 6. Exit ===========================||");
			System.out.println("||==============================================||");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("\n----- Add Hotel -----");
				System.out.print("Enter Hotel ID : ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Hotel Name : ");
				String name = sc.nextLine();
				System.out.print("Enter Location : ");
				String location = sc.nextLine();
				System.out.print("Enter Rating : ");
				int rating = sc.nextInt();
				Hotel hotel = new Hotel(id, name, location, rating);
				service.addHotel(hotel);
				System.out.println("Hotel Added Successfully...");
				break;
			case 2:
				System.out.println("\n----- Hotel Records -----");
				List<Hotel> hotels = service.getAll();
				System.out.println("------------------------------------------------");
				System.out.println("ID\tNAME\t\tLOCATION\tRATING");
				System.out.println("------------------------------------------------");
				for (Hotel h : hotels) {
					System.out.println(h);
				}
				break;
			case 3:
				System.out.println("\n----- Search Hotel -----");
				System.out.print("Enter Hotel ID : ");
				int searchId = sc.nextInt();
				try {
					Hotel h = service.getHotelByID(searchId);
					System.out.println("Hotel Found");
					System.out.println("--------------------------------");
					System.out.println("ID         : " + h.getId());
					System.out.println("Name       : " + h.getName());
					System.out.println("Location   : " + h.getLocation());
					System.out.println("Rating     : " + h.getRating());
				} catch (HotelNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 4:
				System.out.println("\n----- Update Hotel -----");
				System.out.print("Enter Hotel ID : ");
				int updateId = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter New Name : ");
				String updateName = sc.nextLine();
				System.out.print("Enter New Location : ");
				String updateLocation = sc.nextLine();
				System.out.print("Enter New Rating : ");
				int updateRating = sc.nextInt();
				Hotel updateHotel = new Hotel(updateId, updateName, updateLocation, updateRating);
				try {
					service.updateHotel(updateHotel);
					System.out.println("Hotel Updated Successfully");
				} catch (HotelNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 5:
				System.out.println("\n----- Delete Hotel -----");
				System.out.print("Enter Hotel ID : ");
				int deleteId = sc.nextInt();
				try {
					service.deleteHotel(deleteId);
					System.out.println("Hotel Deleted Successfully");
				} catch (HotelNotFoundException ex) {
					System.out.println(ex.getMessage());
				}
				break;
			case 6:
				System.out.println("\nThank You For Using Hotel Management System");
				break;
			default:
				System.out.println("\nInvalid Choice... Please Try Again");
			}
		} while (choice != 6);
		sc.close();
	}
}
