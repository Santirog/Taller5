package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	private ProductoMenu producto1;
	private ProductoMenu producto2;
	private ProductoMenu producto3;
	
	
	@BeforeEach
    void setUp( ) throws Exception
    {
        producto1 = new ProductoMenu( "Hamburguesa", 32000);
        producto2 = new ProductoMenu( "Papas Fritas", 6500);
        producto3 = new ProductoMenu( "Nuggets", 21000);
    }
	
	
    @AfterEach
    void tearDown( ) throws Exception
    {
    }
    
    
    // TESTS
    
    
    @Test
    void testNombreProducto() {
    	assertEquals("Hamburguesa", producto1.getNombre().trim(), "El producto no coincide con su identificador");
    	assertEquals("Papas Fritas", producto2.getNombre().trim(), "El producto no coincide con su identificador");
    	assertEquals("Nuggets", producto3.getNombre().trim(), "El producto no coincide con su identificador");
    }
    
    
    
    @Test
    void testPrecioProducto() {
    	assertEquals(32000, producto1.getPrecio(), "El precio del producto no es correcto");
    	assertEquals(6500, producto2.getPrecio(), "El precio del producto no es correcto");
    	assertEquals(21000, producto3.getPrecio(), "El precio del producto no es correcto");
    }
    
    @Test
    void testGenerarFactura() {
    	assertEquals("Hamburguesa" + "\n" + "            " + 32000 + "\n", producto1.generarTextoFactura(), "La factura no fue generada correctamente");
    	assertEquals("Papas Fritas" + "\n" + "            " + 6500 + "\n", producto2.generarTextoFactura(), "La factura no fue generada correctamente");
    	assertEquals("Nuggets" + "\n" + "            " + 21000 + "\n", producto3.generarTextoFactura(), "La factura no fue generada correctamente");
    }
	
}
