package com.HybridFramework.utils;

import com.github.javafaker.Faker;

public class TestData {
	static Faker faker= new Faker();
	public static String randommailID=faker.internet().emailAddress();
	public static String password="Simmi@199119";
	public static String invalidrandomemailId=faker.name().username();
	public static String invalidrandomPassword=faker.name().firstName();
	

}
