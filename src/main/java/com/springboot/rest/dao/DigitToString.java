package com.springboot.rest.dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class DigitToString {

	public static void main(String[] args) {

		try {

			Boolean flag = true;

			while (flag) {
				System.out.println("--------------------------------------");
				System.out.println("Please enter the value : ");
				System.out.println("--------------------------------------\n");

				String finalString = null;
				int i = 1;
				int j = 1;
				int k = 1;
				char firstChar;
				char secondChar;
				char thirdChar;
				String lastTwo = "";
				char[] lastTwos = new char[2];
				String firstTwoChars = "";
				String lastThree = "";
				char[] lastThrees = new char[3];

				Scanner scanner = new Scanner(System.in);
				String number = scanner.nextLine();
				
//				BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//				System.out.println("Enter a number:");
//				String number = reader.readLine();

				int stringLength = number.length();
				System.out.println("Numbers length is : " + stringLength);

				char[] numbers = number.toCharArray();
				// System.out.println("Character array length : " + numbers.length);

				if (Integer.parseInt(String.valueOf(number)) > 20) {
					stringLength = 3;
				}
				if (Integer.parseInt(String.valueOf(number)) == 100) {
					stringLength = 4;
				}
				if (Integer.parseInt(String.valueOf(number)) > 100) {
					stringLength = 5;
				}
				if (Integer.parseInt(String.valueOf(number)) == 1000) {
					stringLength = 6;
				}
				if (Integer.parseInt(String.valueOf(number)) > 1000) {
					stringLength = 7;
				}
				if (Integer.parseInt(String.valueOf(number)) >= 10000) {
					stringLength = 8;
				}
				if (Integer.parseInt(String.valueOf(number)) >= 100000) {
					stringLength = 9;
				}

				switch (stringLength) {
				case 1:

					finalString = getStr1(number);

					break;
				case 2:
					finalString = getStr2(number);

					break;
				case 3:

					for (char num : numbers) {

						if (i == 1) {
							finalString = getStr3(String.valueOf(num));
						}
						i++;
						if (Integer.parseInt(String.valueOf(num)) == 0) {
							i--;
						}
						if (i == 3) {

							finalString += getStr1(String.valueOf(num));
						}
					}

					break;
				case 4:
					finalString = "Hundred";

					break;
				case 5:
					firstChar = number.charAt(0);
					secondChar = number.charAt(1);
					thirdChar = number.charAt(2);
					if (Integer.parseInt(String.valueOf(firstChar)) != 0) {
						finalString = getStr1(String.valueOf(firstChar));
						finalString += " Hundred ";
					}

					lastTwo = number.substring(1, 3);
					lastTwos = lastTwo.toCharArray();

					if (Integer.parseInt(String.valueOf(secondChar)) != 0) {

						if (Integer.parseInt(String.valueOf(lastTwo)) < 20) {

							finalString += getStr2(String.valueOf(lastTwo));
							break;
						} else {

							for (char num : lastTwos) {

								if (Integer.parseInt(String.valueOf(num)) != 0) {
									if (j == 1) {
										String nullHandle = "";
										nullHandle = getStr3(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
									j++;
									if (Integer.parseInt(String.valueOf(num)) == 0) {
										j--;
									}
									if (j == 3) {
										String nullHandle = "";
										nullHandle = getStr1(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
								}
							}
						}
					} else {
						String nullHandle = "";
						nullHandle = getStr1(String.valueOf(thirdChar));
						if (nullHandle == null) {
							nullHandle = "";
						}
						finalString += nullHandle;
					}
					break;
				case 6:
					finalString = "Thousand";

					break;
				case 7:
					for (char num : numbers) {

						if (k == 1) {
							finalString = getStr1(String.valueOf(num));
							finalString += " Thousand ";
						}
						k++;
						if (Integer.parseInt(String.valueOf(num)) == 0) {
							k++;
						}
						if (k == 3) {
							String nullHandle = "";
							nullHandle = getStr1(String.valueOf(num));
							if (nullHandle == null) {
								nullHandle = "";
							}
							finalString = finalString + nullHandle;
							finalString += " Hundred ";
						}
						if (k == 4) {
							String nullHandle = "";
							nullHandle = getStr3(String.valueOf(num));
							if (nullHandle == null) {
								nullHandle = "";
							}
							finalString = finalString + nullHandle;
						}
						if (Integer.parseInt(String.valueOf(num)) == 0) {
							k--;
						}
						if (k == 5) {
							String nullHandle = "";
							nullHandle = getStr1(String.valueOf(num));
							if (nullHandle == null) {
								nullHandle = "";
							}
							finalString = finalString + nullHandle;
							break;
						}
					}

					break;
				case 8:

					firstTwoChars = number.substring(0, 2);
					lastThree = number.substring(2, 5);
					lastThrees = lastThree.toCharArray();
					if (Integer.parseInt(firstTwoChars) < 20) {

						finalString = getStr2(String.valueOf(firstTwoChars));
						finalString += " Thousand ";
					} else {

						char[] firstTwoCharss = firstTwoChars.toCharArray();

						finalString = getStr3(String.valueOf(firstTwoCharss[0]));
						finalString += getStr1(String.valueOf(firstTwoCharss[1]));
						finalString += " Thousand ";
					}

					firstChar = number.charAt(2);
					secondChar = number.charAt(3);
					thirdChar = number.charAt(4);
					if (Integer.parseInt(String.valueOf(firstChar)) != 0) {
						finalString += getStr1(String.valueOf(firstChar));
						finalString += " Hundred ";
					}

					lastTwo = number.substring(3, 5);
					lastTwos = lastTwo.toCharArray();

					if (Integer.parseInt(String.valueOf(secondChar)) != 0) {

						if (Integer.parseInt(String.valueOf(lastTwo)) < 20) {

							finalString += getStr2(String.valueOf(lastTwo));
							break;
						} else {

							for (char num : lastTwos) {

								if (Integer.parseInt(String.valueOf(num)) != 0) {
									if (j == 1) {
										String nullHandle = "";
										nullHandle = getStr3(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
									j++;
									if (Integer.parseInt(String.valueOf(num)) == 0) {
										j--;
									}
									if (j == 3) {
										String nullHandle = "";
										nullHandle = getStr1(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
								}
							}
						}
					} else {
						String nullHandle = "";
						nullHandle = getStr1(String.valueOf(thirdChar));
						if (nullHandle == null) {
							nullHandle = "";
						}
						finalString += nullHandle;
					}

					break;
				case 9:

					firstTwoChars = number.substring(0, 2);
					lastThree = number.substring(2, 6);
					lastThrees = lastThree.toCharArray();
					if (Integer.parseInt(firstTwoChars) < 20) {

						finalString = getStr2(String.valueOf(firstTwoChars)); // 100000
						finalString += " Lakh ";
					} else {

						char[] firstTwoCharss = firstTwoChars.toCharArray();

						finalString = getStr3(String.valueOf(firstTwoCharss[0]));
						finalString += getStr1(String.valueOf(firstTwoCharss[1]));
						finalString += " Lakh ";
					}

					firstChar = number.charAt(2);
					secondChar = number.charAt(3);
					thirdChar = number.charAt(4);
					if (Integer.parseInt(String.valueOf(firstChar)) != 0) {
						finalString += getStr1(String.valueOf(firstChar));
						finalString += " Hundred ";
					}

					lastTwo = number.substring(3, 6);
					lastTwos = lastTwo.toCharArray();

					if (Integer.parseInt(String.valueOf(secondChar)) != 0) {

						if (Integer.parseInt(String.valueOf(lastTwo)) < 20) {

							finalString += getStr2(String.valueOf(lastTwo));
							break;
						} else {

							for (char num : lastTwos) {

								if (Integer.parseInt(String.valueOf(num)) != 0) {
									if (j == 1) {
										String nullHandle = "";
										nullHandle = getStr3(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
									j++;
									if (Integer.parseInt(String.valueOf(num)) == 0) {
										j--;
									}
									if (j == 3) {
										String nullHandle = "";
										nullHandle = getStr1(String.valueOf(num));
										if (nullHandle == null) {
											nullHandle = "";
										}
										finalString += nullHandle;
									}
								}
							}
						}
					} else {
						String nullHandle = "";
						nullHandle = getStr1(String.valueOf(thirdChar));
						if (nullHandle == null) {
							nullHandle = "";
						}
						finalString += nullHandle;
					}

					break;
				case 10:
					finalString = "Corore";
					break;
				case 11:
					finalString = "Corore";
					break;
				default:
					break;
				}

				System.out.println("Provided number in string format as followed : " + finalString.toString());
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static String getStr1(String number) {
//		System.out.println("Inside getStr1() :");
		String finalString = null;
		try {
			if (Integer.parseInt(String.valueOf("1")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "One";
			} else if (Integer.parseInt(String.valueOf("2")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Two";
			} else if (Integer.parseInt(String.valueOf("3")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Three";
			} else if (Integer.parseInt(String.valueOf("4")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Four";
			} else if (Integer.parseInt(String.valueOf("5")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Five";
			} else if (Integer.parseInt(String.valueOf("6")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Six";
			} else if (Integer.parseInt(String.valueOf("7")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Seven";
			} else if (Integer.parseInt(String.valueOf("8")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Eight";
			} else if (Integer.parseInt(String.valueOf("9")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Nine";
			}

		} catch (Exception e) {
			System.out.println("Eror in getStr1 : " + e);
		}

		return finalString;
	}

	public static String getStr2(String number) {
//		System.out.println("Inside getStr2() :");
		String finalString = null;
		try {
			if (Integer.parseInt(String.valueOf("10")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Ten";

			} else if (Integer.parseInt(String.valueOf("11")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Eleven";

			} else if (Integer.parseInt(String.valueOf("12")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Twelve";

			} else if (Integer.parseInt(String.valueOf("13")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Thirteen";

			} else if (Integer.parseInt(String.valueOf("14")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Fourteen";

			} else if (Integer.parseInt(String.valueOf("15")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Fifteen";

			} else if (Integer.parseInt(String.valueOf("16")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Sixteen";

			} else if (Integer.parseInt(String.valueOf("17")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Seventeen";

			} else if (Integer.parseInt(String.valueOf("18")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Eighteen";

			} else if (Integer.parseInt(String.valueOf("19")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Nineteen";

			} else if (Integer.parseInt(String.valueOf("20")) == Integer.parseInt(String.valueOf(number))) {
				finalString = "Twenty";

			}
		} catch (Exception e) {
			System.out.println("Eror in getStr2 : " + e);
		}

		return finalString;
	}

	public static String getStr3(String number) {
//		System.out.println("Inside getStr3() :");
		String finalString = null;
		try {
			if (Integer.parseInt(String.valueOf(number)) == 1) {
				finalString = "Ten ";
			} else if (Integer.parseInt(String.valueOf(number)) == 2) {
				finalString = "Twenty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 3) {
				finalString = "Thirty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 4) {
				finalString = "Forty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 5) {
				finalString = "Fifty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 6) {
				finalString = "Sixty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 7) {
				finalString = "Seventy ";
			} else if (Integer.parseInt(String.valueOf(number)) == 8) {
				finalString = "Eighty ";
			} else if (Integer.parseInt(String.valueOf(number)) == 9) {
				finalString = "Ninty ";
			}
		} catch (Exception e) {
			System.out.println("Eror in getStr3 : " + e);
		}

		return finalString;
	}

}
