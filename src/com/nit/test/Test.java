package com.nit.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record Player(Integer playerId, String playerName, Integer playerJerseyNo) {

}

record Customer(Integer custId, String custName, Double custSalary) {

}

class Product {
	private Integer productId;
	private String productName;
	private Double productPrice;

	public Product(Integer productId, String productName, Double productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ "]";
	}

}

public class Test {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(202);
		al.add(312);
		al.add(97);
		al.add(202);
		al.add(312);
		al.add(97);
		al.add(8);
		al.add(109);
		al.add(901);
		/*
		 * al.stream().forEach(num -> System.out.println(num));
		 */

		/*
		 * ArrayList<Product> al = new ArrayList<Product>(); al.add(new Product(1,
		 * "Mobile", 50000.0)); al.add(new Product(2, "Laptop", 70000.0)); al.add(new
		 * Product(4, "Watch", 5000.0)); al.add(new Product(3, "Earbuds", 1500.0));
		 * 
		 * Optional<Product> min =
		 * al.stream().min(Comparator.comparing(Product::getProductPrice)); Product
		 * product = min.get(); System.out.println(product.getProductPrice());
		 */

		/*
		 * System.out.println("------------");
		 * 
		 * al.stream().map(num->String.valueOf(num)).filter(str->str.startsWith("1")).
		 * forEach(n->System.out.println(n));
		 */

		/*
		 * boolean match = al.stream().allMatch(num->num%2==0);
		 * System.out.println(match);
		 */

		/*
		 * OptionalDouble average =
		 * al.stream().mapToInt(num->Integer.valueOf(num)).average();
		 * System.out.println(average);
		 */

		/*
		 * ArrayList<Integer> al2 = new ArrayList<Integer>(); al.add(105); al.add(202);
		 * al.add(312); al.add(97); al.add(8); al.add(109); al.add(901); List<Integer>
		 * collect = Stream.concat(al.stream(),
		 * al2.stream()).collect(Collectors.toList()); System.out.println(collect);
		 */
		ArrayList<String> al1 = new ArrayList<String>();
		al1.add("Apple");
		al1.add("Banana");
		al1.add("Mango");
		al1.add("Guava");
		al1.add("Graphes");
		al1.add("Watermelon");
		al1.add("Pineapple");
		al1.add("Mango");
		al1.add("Guava");
		/*
		 * String collect = al1.stream().collect(Collectors.joining());
		 * System.out.println(collect);
		 */
		/*
		 * List<String> collect = al1.stream().filter(str ->
		 * str.contains("A")).collect(Collectors.toList()); System.out.println(collect);
		 */

		/*
		 * long count = al.stream().count();
		 * 
		 * System.out.println(count);
		 */

		/*
		 * ArrayList<Customer> a = new ArrayList<Customer>(); a.add(new Customer(1,
		 * "Manoj", 50000.0)); a.add(new Customer(2, "Nithin", 70000.0)); a.add(new
		 * Customer(4, "Venkatesh", 52000.0)); a.add(new Customer(3, "Raju", 85000.0));
		 * 
		 * List<Double> collect =
		 * a.stream().map(cust->cust.custSalary()).collect(Collectors.toList());
		 * 
		 * System.out.println(collect);
		 */

		/*
		 * long count = al.stream().distinct().count();
		 * 
		 * System.out.println(count);
		 */

		/*
		 * List<Integer> collect =
		 * al.stream().filter(num->num%2==0).collect(Collectors.toList());
		 * System.out.println(collect);
		 */
		/*
		 * long count = al.stream().filter(num -> num % 2 == 0).count();
		 * System.out.println(count);
		 */

		/*
		 * List<Integer> collect =
		 * al.stream().filter(num->num%2==0).map(n->n*10).collect(Collectors.toList());
		 * System.out.println(collect);
		 */

		/*
		 * List<Integer> collect =
		 * al.stream().sorted().distinct().collect(Collectors.toList());
		 * System.out.println(collect);
		 */

		/*
		 * Optional<Integer> any = al.stream().map(num->num%10).findAny();
		 * System.out.println(any);
		 */
		/*
		 * Optional<Integer> first = al.stream().findFirst(); System.out.println(first);
		 */

		/*
		 * ArrayList<Integer> a = new ArrayList<Integer>(); a.add(105); a.add(202);
		 * a.add(312); ArrayList<Integer> al2 = new ArrayList<Integer>();
		 * 
		 * al2.add(97); al2.add(8); al2.add(109); al2.add(901);
		 * 
		 * List<ArrayList<Integer>> asList = Arrays.asList(al,a,al2);
		 * 
		 * List<Integer> collect =
		 * asList.stream().flatMap(list->list.stream()).collect(Collectors.toList());
		 * System.out.println(collect);
		 */

		/*
		 * Map<Integer, Long> collect =
		 * al.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()));
		 * System.out.println(collect);
		 */

		List<Integer> collect = al.stream().filter(num -> Collections.frequency(al, num) > 1).distinct().distinct()
				.collect(Collectors.toList());
		System.out.println(collect);
		/*
		 * ArrayList<Integer> as = new ArrayList<Integer>(); as.add(10); as.add(20);
		 * as.add(30);
		 * 
		 * List<Integer> collect =
		 * al.stream().filter(as::contains).collect(Collectors.toList());
		 * System.out.println(collect);
		 */
		/*
		 * List<Integer> collect = al.stream().limit(4).collect(Collectors.toList());
		 * System.out.println(collect);
		 * 
		 * long count = al.stream().limit(4).count(); System.out.println(count);
		 */

		/*
		 * List<String> collect =
		 * al1.stream().sorted((a,b)->a.compareTo(b)).distinct().collect(Collectors.
		 * toList()); System.out.println(collect);
		 */
		/*
		 * ArrayList<Integer> ab = new ArrayList<Integer>(); ab.add(10); ab.add(20);
		 * ab.add(30); boolean noneMatch = ab.stream().noneMatch(num -> num % 2 == 1);
		 * System.out.println(noneMatch);
		 */

		/*
		 * OptionalInt min = al.stream().mapToInt(num->Integer.valueOf(num)).min();
		 * System.out.println(min);
		 */

		/*
		 * al.stream().peek(num->System.out.println("peek :"+num)).map(num->num*10).
		 * filter(num->num%2==0).forEach(num->System.out.println("filter :"+num));
		 */

		/*
		 * ArrayList<Player> p = new ArrayList<Player>(); p.add(new Player(1, "Virat",
		 * 18)); p.add(new Player(3, "Dhoni", 7)); p.add(new Player(2, "Rohit", 32));
		 * p.add(new Player(5, "Pandya", 82)); p.add(new Player(4, "Gill", 91));
		 * p.stream().map(player -> player.playerName()).forEach(name ->
		 * System.out.println(name));
		 */

		/*
		 * String name="Manoj 12 Nithin 23 Venky34 Sheshi 567 Raju Ajay 1112";
		 * 
		 * String[] split = name.split(" ");
		 * 
		 * Stream<String> stream = Arrays.stream(split);
		 * 
		 * List<String> list =
		 * stream.filter(na->na.matches("[0123456789]+")).collect(Collectors.toList());
		 * System.out.println(list);
		 */

		/*
		 * ArrayList<Product> ap = new ArrayList<Product>(); ap.add(new Product(1,
		 * "Mobile", 50000.0)); ap.add(new Product(2, "Laptop", 70000.0)); ap.add(new
		 * Product(4, "Watch", 5000.0)); ap.add(new Product(3, "Earbuds", 1500.0));
		 * 
		 * Optional<Product> max =
		 * ap.stream().max(Comparator.comparing(Product::getProductPrice));
		 * System.out.println(max);
		 * 
		 * 
		 * Optional<Product> secondMax =
		 * ap.stream().sorted((p1,p2)->p2.getProductPrice().compareTo(p1.getProductPrice
		 * ())).skip(1).findFirst(); System.out.println(secondMax);
		 */

		/*
		 * ArrayList<Integer> pro=new ArrayList<Integer>(); pro.add(3); pro.add(2);
		 * pro.add(1); pro.add(5); pro.add(4);
		 * 
		 * Integer reduce = pro.stream().reduce(1,(a,b)->a*b);
		 * System.out.println(reduce);
		 */

		/*
		 * String str="manoj12 nithin32 venky45 jay sheshi56"; String[] split =
		 * str.split(" "); Stream<String> stream = Arrays.stream(split);
		 * 
		 * Pattern pattern = Pattern.compile("[^0-9]");
		 * 
		 * 
		 * List<String> collect2 =
		 * stream.map(st->pattern.matcher(st).replaceAll("")).collect(Collectors.toList(
		 * )); System.out.println(collect2);
		 */

		/*
		 * Optional<Integer> first = al.stream().distinct().sorted((num1, num2) -> num2
		 * - num1).skip(1).findFirst(); System.out.println(first);
		 */

		/*
		 * Optional<String> first =
		 * al1.stream().sorted((fruit1,fruit2)->fruit2.length()-fruit1.length()).skip(1)
		 * .findFirst(); System.out.println(first);
		 */

		String str = "nithin manoj venky manoj nithin venky sai sheshi sheshi";
		String[] split = str.split(" ");
		ArrayList<String> a = new ArrayList<String>(Arrays.asList(split));
		/*
		 * List<String> list = a.stream().filter(s->Collections.frequency(a,
		 * s)>1).distinct().collect(Collectors.toList()); System.out.println(list);
		 */
		
		/*
		 * Map<String, Long> collect2 =
		 * a.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()));
		 * 
		 * for(Entry<String, Long> m:collect2.entrySet()) { if(m.getValue()==1) {
		 * System.out.println(m.getKey()); } }
		 */
		
		
		/*
		 * Stream<String> stream = Stream.of("R avi", "Raj u", "Ma noj", "Nit hin",
		 * "Ma noj");
		 * stream.map(name->name.replaceAll(" ","")).forEach(name->System.out.println(
		 * name));
		 */
		
		/*
		 * long count = al1.stream().map(fruit->fruit.length()).distinct().count();
		 * if(count==1) { System.out.println("All Strings length same!!"); } else
		 * System.out.println("All Strings length not same!!");
		 */
		ArrayList<Integer> pro=new ArrayList<Integer>(); pro.add(3); pro.add(2);
		 pro.add(1); pro.add(5); pro.add(4);
		  
		 Integer reduce = pro.stream().reduce(0,(a1,b1)->a1+b1);
		System.out.println(reduce);
	}

}