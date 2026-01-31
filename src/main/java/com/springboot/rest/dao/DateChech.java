//package com.springboot.rest.dao;
//
//import java.sql.Date;
//import java.text.DateFormat;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.time.temporal.ChronoUnit;
//import java.util.Calendar;
//
//public class DateChech {
//
//	public static void main(String[] args) throws ParseException {
//
////		Date dt = new Date();
////		System.out.println("Original Date: " + dt);
////
////		// Formatting date to a string
////		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yy");
////		SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yy");
////		String dt1 = format.format(dt);
////		System.out.println("Formatted Date String: " + dt1);
////
////		String dateString = "10-01-2024";
////		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
////		LocalDate date = LocalDate.parse(dateString, formatter);
////
////		int day1 = date.getDayOfMonth();
////		int month1 = date.getMonthValue();
////		int year1 = date.getYear();
////
////		System.out.println("Day: " + day1 + ", Month: " + month1 + ", Year: " + year1);
//
////		System.out.println("******************************************");
////		
////		String dtt1 = "10-11-2024";
////		DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
////		LocalDate date1 = LocalDate.parse(dtt1, formatter1);
////
////		int day = date1.getDayOfMonth();
////		int month = date1.getMonthValue();
////		int year = date1.getYear();
////
////		System.out.println("Day: " + day + ", Month: " + month + ", Year: " + year);
////		System.out.println("******************************************");
////		String st="10-10-2024";
////		DateTimeFormatter formatterr = DateTimeFormatter.ofPattern("dd-MM-yyyy");
////        LocalDate date11 = LocalDate.parse(st, formatterr);
////
////		System.out.println(date11);
////		System.out.println("Day: " + day + ", Month: " + month + ", Year: " + year);
//
//		System.out.println("******************************************");
//
////		String str = "2015-03-31";
////		Date date = Date.valueOf(str);
////		System.out.println("Date " + date);
////		Date dated = Date.valueOf(LocalDate.now());
////        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yy");
////        String deedate = format.format(dated);
////
////        System.out.println("deedate " + deedate);
////        System.out.println("Dated " + dated);
//
//		try {
//
//			Date dated = Date.valueOf(LocalDate.now());
//			SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
//			String deedate = format.format(dated);
//			java.util.Date utilDate = format.parse(deedate);
//			Date parsedDate = new Date(utilDate.getTime());
//			System.out.println("Parsed Date: " + format.format(parsedDate));
//			System.out.println("deedate " + deedate);
//			System.out.println("Dated " + dated);
//		} catch (ParseException e) {
//			System.out.println("Error parsing date: " + e.getMessage());
//		}
//
//		System.out.println("++++++++++++++++++++++++++++++++++++++++");
//		System.out.println();
//
//		// Your date string
//		String dateString = "2024-01-16 14:21:16";
//
//		// Specify the format of the date string
//		SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//		try {
//			// Parse the string to get a Date object
//			java.util.Date date = (java.util.Date) dateFormat1.parse(dateString);
//
//			// Use the Date object as needed
//			System.out.println("Parsed Date: " + date);
//		} catch (ParseException e) {
//			e.printStackTrace();
//			// Handle the parsing exception, log an error, or take appropriate action
//		}
//
//		System.out.println("********************************************");
//
//		java.util.Date lYesterday = new java.util.Date();
//		java.util.Date lYesterday1 = new java.util.Date();
//		SimpleDateFormat lOutputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//		Calendar cal = Calendar.getInstance();
//		cal.add(Calendar.DATE, -1);
//		DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
//		String yesterdayDate = dateFormatter.format(cal.getTime()) + " 00:00:00";
//		lYesterday = lOutputFormat.parse(yesterdayDate);
//		String yesterdayDate1 = dateFormatter.format(cal.getTime()) + " 23:59:59";
//		lYesterday1 = lOutputFormat.parse(yesterdayDate1);
//
//		System.out.println("lYesterday : " + lYesterday);
//		System.out.println("lYesterday1 : " + lYesterday1);
//
//		System.out.println("******************************************************");
//		
//		SimpleDateFormat formate = new SimpleDateFormat("dd-MM-yyyy");
//		String issueDate = formate.format("27-02-24");
//		LocalDate startDate = LocalDate.parse(issueDate);
//		LocalDate endDate = LocalDate.now();
//		long differenceInDays = ChronoUnit.DAYS.between(startDate, endDate);
//		
//		System.out.println("Days difference : "+differenceInDays);
//
//	}
//
//}
