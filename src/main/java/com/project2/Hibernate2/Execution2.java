package com.project2.Hibernate2;

import org.hibernate.SessionFactory;

public class Execution2 {

	public static void main(String[] args) {
		SessionFactory sf=HBConfig.getsf();
		System.out.println(sf);

	}

}
