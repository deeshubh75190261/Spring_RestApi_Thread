package com.springboot.rest.dao;

public class CommaSeperate {

	public static void main(String[] args) {

		String l_recvData = "Linux,12,15799.23,192327432,MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCKyRhUXy386Gsayu86XFJLhBw5wymBZBrgtewY\n"
				+ "8/jIOHBRb33DAZO1hlb7ar3NOC1Q2BTvPIUJzHH7mGbsCp3Lq+7u+Ux7b5TQS8i/fCtGmTUjSP3C\n"
				+ "siPVT45a48U3pJZWSHqY7g+1UE+Si6xME4M2pcKbEi9eOJko8yVXpB+yLQIDAQAB,PKCS #1 SHA-1 With RSA Encryption,1024,5051,5051,000000000000,21.0,10,/home/credentek/Agent_D/bin/,30-MAY-2022,01:56:10,1,1910,3410,XXXXXXXXXXXXXXXXXXXX,2A572CAA00291894A4A6564F46A3A0973EC12DAEE92212DE33EFD1008D3C902DE03C1502FF801DDA68D327360C43EF81,/usr/lib/jvm/java-8-openjdk-amd64/jre/bin/java,1.8.0_392,Credentek Software and Consultancy Pvt ltd.,Y,2024-02-16 12:09:05,5236.53,60,59,17,60,0,0,1,0,12.00,0.89,0.89,2024-02-16 12:09:05";

		String[] recvData = l_recvData.split("\\,");
		int i = 0;
		for (String str : recvData) {

			System.out.print("    " + str + "       " + i);
			i++;
			System.out.println();
		}

	}

}
