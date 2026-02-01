package edu.ncsu.csc326.coffeemaker;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import edu.ncsu.csc326.coffeemaker.exceptions.InventoryException;
import edu.ncsu.csc326.coffeemaker.exceptions.RecipeException;

public class CoffeeMakerTest
{
	private CoffeeMaker coffeeMaker;
	
	private Recipe recipe1;
	private Recipe recipe2;
	private Recipe recipe3;
	private Recipe recipe4;

	@Before
	public void setUp() throws RecipeException
    {
		coffeeMaker = new CoffeeMaker();

		recipe1 = new Recipe();
		recipe1.setName("Coffee");
		recipe1.setAmtChocolate("0");
		recipe1.setAmtCoffee("3");
		recipe1.setAmtMilk("1");
		recipe1.setAmtSugar("1");
		recipe1.setPrice("50");

		recipe2 = new Recipe();
		recipe2.setName("Mocha");
		recipe2.setAmtChocolate("20");
		recipe2.setAmtCoffee("3");
		recipe2.setAmtMilk("1");
		recipe2.setAmtSugar("1");
		recipe2.setPrice("75");

		recipe3 = new Recipe();
		recipe3.setName("Latte");
		recipe3.setAmtChocolate("0");
		recipe3.setAmtCoffee("3");
		recipe3.setAmtMilk("3");
		recipe3.setAmtSugar("1");
		recipe3.setPrice("100");

		recipe4 = new Recipe();
		recipe4.setName("Hot Chocolate");
		recipe4.setAmtChocolate("4");
		recipe4.setAmtCoffee("0");
		recipe4.setAmtMilk("1");
		recipe4.setAmtSugar("1");
		recipe4.setPrice("65");

	}

	@Test
	public void testAddInventory() throws InventoryException
    {
		coffeeMaker.addInventory("4","7","0","9");
	}

	@Test(expected = InventoryException.class)
	public void testAddInventoryException() throws InventoryException
    {
		coffeeMaker.addInventory("4", "-1", "asdf", "3");
	}

	@Test
	public void testMakeCoffee()
    {
		coffeeMaker.addRecipe(recipe1);
		assertEquals(25, coffeeMaker.makeCoffee(0, 75));
	}

	@Test
	public void testDeleteRecipe()
    {
		coffeeMaker.addRecipe(recipe1);
		coffeeMaker.addRecipe(recipe2);
		coffeeMaker.deleteRecipe(0);
		Recipe [] array = coffeeMaker.getRecipes();
		assertEquals(null, array[0]);
	}

	@Test
	public void testAddRecipe()
    {
		coffeeMaker.addRecipe(recipe1);
		coffeeMaker.addRecipe(recipe2);
		coffeeMaker.addRecipe(recipe3);
		boolean result = coffeeMaker.addRecipe(recipe4);
		assertEquals(false, result);
	}

	@Test
	public void testInventoryRemoval()
    {
		coffeeMaker.addRecipe(recipe1);
		coffeeMaker.makeCoffee(0,50);
		assertEquals("Coffee: " + "12\n" + "Milk: " + "14\n" + "Sugar: " + "14\n" + "Chocolate: " + "15\n", coffeeMaker.checkInventory());
	}

	@Test
	public void testCheckInventory()
    {
		assertEquals("Coffee: " + "15\n" + "Milk: " + "15\n" + "Sugar: " + "15\n" + "Chocolate: " + "15\n", coffeeMaker.checkInventory());
	}

	@Test
	public void testEditRecipe() throws RecipeException
    {
		coffeeMaker.addRecipe(recipe1);
		coffeeMaker.addRecipe(recipe2);
		String recipeName = coffeeMaker.editRecipe(0, recipe3);

		assertEquals("Coffee", recipe3.getName());
	}
}
