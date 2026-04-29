package com.nit.copyconstructor;

public class Player {
	private int playerJersyNo;
	private String playerName;

	public Player(int playerJerseyNo, String playerName) {
		super();
		this.playerJersyNo = playerJerseyNo;
		this.playerName = playerName;
	}

	public Player(Player player) {
		this.playerJersyNo = player.playerJersyNo;
		this.playerName = player.playerName;
	}

	@Override
	public String toString() {
		return "Player [playerJersyNo=" + playerJersyNo + ", playerName=" + playerName + "]";
	}

	public static void main(String[] args) {
		Player p1 = new Player(1, "Manoj");
		Player p2 = new Player(p1);
		System.out.println(p1);
		System.out.println(p2);

	}

}
