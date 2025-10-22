package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import blocks.CloseableResource;
import blocks.ExceptionThrowerClass;
import blocks.InitBlocks;
import blocks.Singleton1;
import blocks.Singleton2;
import blocks.Singleton3;
import blocks.Tile;
import blocks.TileFactory;
import blocks.TileFactoryA;


public class DiverseTest {

	@Test
	public void testCreation() {
		assertEquals(InitBlocks.counter, 1);
		
		InitBlocks b = new InitBlocks();
		
		assertTrue(b != null);
		assertEquals(InitBlocks.counter, 4);
	}
		
	@Test
	public void testAutoClose() {
		boolean failed = false;
		CloseableResource res=null;
		try (CloseableResource r= res = new CloseableResource(2)) {
			assertTrue(r != null);
			r.use();
		}catch (Exception e) {
			assertTrue(res.isClosed());
			failed=true;
		}
		assertTrue(failed ==true);
			try (CloseableResource r = res =new CloseableResource(2)){
			assertTrue(r != null);
			r.use();
			} catch (Exception e){
			assertTrue(res.isClosed());
			failed=true;
			}
			assertTrue(failed == true);

			failed=false;
			CloseableResource res2=null;
			try (CloseableResource r2=res2=new CloseableResource(3)){
			assertTrue(r2 !=null);
			r2.use();
			} catch (Exception e) {
			fail("this code should not be reached");
			failed=true;
			}finally {
			assertTrue(res2.isClosed());
			}
			assertTrue(failed == false);
		assertTrue(failed == false);}
	
	
	@Test
	public void testSingletons() {
		// the constructor call throws an error
		// Singleton1 s1 = new Singleton1();
		Singleton1 s11 = Singleton1.getInstance();
		Singleton1 s12 = Singleton1.getInstance();
		assertTrue(s11 == s12);
		assertTrue(s11 != null && s12 != null);
		
		Singleton2 s21 = Singleton2.getInstance();
		Singleton2 s22 = Singleton2.getInstance();
		assertTrue(s21 == s22);
		assertTrue(s21 != null & s22 != null);
		
		Singleton3 s31 = Singleton3.getInstance();
		Singleton3 s32 = Singleton3.getInstance();
		assertTrue(s31 == s32);
		assertTrue(s31 != null & s32 != null);
	}
	
	@Test
	public void testTiles() {
		// you cannot directly call these constructors
		//Tile t = new Tile();
		//Tile t = new TileFactory.TileImpl();
		
		TileFactory tf = new TileFactory();
		
		Tile tg = tf.newTile(Tile.Color.GREEN);
		assertEquals(tg.getColor(), "green");
		
		Tile tr = tf.newTile(Tile.Color.RED);
		assertEquals(tr.getColor(), "red");		
	}
	
	@Test
	public void testSemaphoreEnum() {

	}
	
	@Test
	public void testException() {

		int s = 0;
		ExceptionThrowerClass etc = new ExceptionThrowerClass();
		try {
			etc.method(3);
		} catch (IllegalArgumentException e) {
			s += 1;
		} catch (RuntimeException e) {
			s += 2;
		} catch(Exception e) {
			s += 4;
		}
		assertTrue(s == 0);
		
		s = 0;
		try {
			etc.method(2);
		} catch (IllegalArgumentException e) {
			s += 1;
		} catch (RuntimeException e) {
			s += 2;
		} catch(Exception e) {
			s += 4;
		}
		assertTrue(s == 1);
		
		s = 0;
		try {
			etc.method(1);
		} catch (IllegalArgumentException e) {
			s += 1;
		} catch (RuntimeException e) {
			s += 2;
		} catch(Exception e) {
			s += 4;
		}
		assertTrue(s == 2);
		
		s = 0;
		try {
			etc.method(0);
		} catch (IllegalArgumentException e) {
			s += 1;
		} catch (RuntimeException e) {
			s += 2;
		} catch(Exception e) {
			s += 4;
		}
		assertTrue(s == 4);
	}
	
	@Test
	public void testTileFactoryA() {
		TileFactoryA tf = new TileFactoryA();
		
		Tile tg = tf.newTile(Tile.Color.GREEN);
		assertEquals(tg.getColor(), "green");
		
		Tile tr = tf.newTile(Tile.Color.RED);
		assertEquals(tr.getColor(), "red");
	}
	@org.junit.Test
	public void testColouredTilesFactory() {
	    blocks.ColouredTilesFactory f = new blocks.ColouredTilesFactory(3);

	    blocks.ColouredTile t1a = f.createTile(1);
	    blocks.ColouredTile t1b = f.createTile(1);
	    org.junit.Assert.assertSame(t1a, t1b);        // singleton per color

	    blocks.ColouredTile t2 = f.createTile(2);
	    org.junit.Assert.assertNotSame(t1a, t2);      // different colors → different instances
	    org.junit.Assert.assertEquals(1, t1a.getColorNumber());

	    boolean threw = false;
	    try { f.createTile(4); } catch (IllegalArgumentException e) { threw = true; }
	    org.junit.Assert.assertTrue(threw);           // cannot create N+1th color
	}

}
