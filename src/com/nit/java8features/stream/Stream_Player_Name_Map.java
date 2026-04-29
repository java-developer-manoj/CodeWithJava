package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

record Player(Integer jerseyNo, String name) {

}

public class Stream_Player_Name_Map {

	public static void main(String[] args) {

		List<Player> list = List.of(new Player(18, "Kohli"), new Player(17, "Dhoni"), new Player(12, "Hardik"),
				new Player(13, "Nithish"), new Player(19, "Rohith"), new Player(15, "Bumrah"));
		System.out.println("Players Name By Using For Each Method :");
		list.stream().map(Player::name).forEach(System.out::println);

		System.out.println("Players Name By Using collectors Method :");
		List<String> collect = list.stream().map(Player::name).collect(Collectors.toList());
		System.out.println(collect);

		List<Integer> collect2 = list.stream().map(Player::jerseyNo).collect(Collectors.toList());

		System.out.println(collect2);
	}

}
