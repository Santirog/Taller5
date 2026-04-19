package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;

public class ProductoAjustadoTest {
	private ProductoMenu producto1;
	private ProductoMenu producto2;
	private ProductoMenu producto3;
	
	private Ingrediente ingrediente1;
	private Ingrediente ingrediente2;
	private Ingrediente ingrediente3;
	
	private ProductoAjustado p1;
	private ProductoAjustado p2;
	private ProductoAjustado p3;
	
	
	@BeforeEach
    void setUp( ) throws Exception
    {
		ingrediente1 = new Ingrediente("Queso", 2000);
		ingrediente2 = new Ingrediente("Tocineta", 6000);
		ingrediente3 = new Ingrediente("Cebolla", 4200);
		
        producto1 = new ProductoMenu( "Hamburguesa", 32000);
        producto2 = new ProductoMenu( "Papas Fritas", 6500);
        producto3 = new ProductoMenu( "Nuggets", 21000);
        
        
        // producto sin añadir ni eliminar ingredientes
        p1 = new ProductoAjustado(producto1);
        
        
        // producto añadiendo ingredientes
        p2 = new ProductoAjustado(producto2);
        p2.agregarIngrediene(ingrediente1);
        p2.agregarIngrediene(ingrediente2);
        p2.agregarIngrediene(ingrediente3);
        
        
        // producto eliminando ingredientes
        p3 = new ProductoAjustado(producto3);
        p3.eliminarIngrediente(ingrediente1);
        p3.eliminarIngrediente(ingrediente2);
        p3.eliminarIngrediente(ingrediente3);
    }
	
	
    @AfterEach
    void tearDown( ) throws Exception
    {
    }
    
    
    // TESTS
    

    /**
     * El test ya se encarga de probar todos los metodos de la clase 'ProductoAjustado'
     * El único metodo que no se prueba es el de 'generarTextoFactura'
     */
    @Test
    void testConstructor() {
    	// Verificar el nombre del producto
    	assertEquals("Hamburguesa", p1.getNombre(), "El nombre del producto no es correcto");
    	assertEquals("Papas Fritas", p2.getNombre(), "El nombre del producto no es correcto");
    	assertEquals("Nuggets", p3.getNombre(), "El nombre del producto no es correcto");
    	
    	// Verificar precio del producto
    	assertEquals(32000, p1.getPrecio(), "El precio del prodcuto no es correcto");
    	assertEquals(18700, p2.getPrecio(), "El precio del prodcuto no es correcto");
    	assertEquals(21000, p3.getPrecio(), "El precio del prodcuto no es correcto");
    	
    	// Verificar instancia de la lista 'agregados'
    	assertEquals(0, p1.getAgregados().size(), "Se añadieron ingredientes incorrectamente");
    	assertEquals(3, p2.getAgregados().size(), "Se añadieron ingredientes incorrectamente");
    	assertEquals(0, p3.getAgregados().size(), "Se añadieron ingredientes incorrectamente");
    	
    	// Verificar instancia de la lista 'eliminados'
    	assertEquals(0, p1.getEliminados().size(), "Se eliminaron ingredientes incorrectamente");
    	assertEquals(0, p2.getEliminados().size(), "Se eliminaron ingredientes incorrectamente");
    	assertEquals(3, p3.getEliminados().size(), "Se eliminaron ingredientes incorrectamente");
    }
    
    /**
     * El test se encarga de probar el metodo 'generarTextoFactura' en los diferentes casos
     */
    @Test
    void testGenerarFactura() {
    	String mensaje1 = "Hamburguesa\n" + "precio total: " + p1.getPrecio() + "\n";
    	String mensaje2 = "Papas Fritas + Queso, costo: 2000 + Tocineta, costo: 6000 + Cebolla, costo: 4200" + "\nprecio total: " + p2.getPrecio() + "\n";
    	String mensaje3 = "Nuggets" + " - " + "Queso" + " - " + "Tocineta" + " - " + "Cebolla" + "\nprecio total: " + p3.getPrecio() + "\n";
    	
    	assertEquals(mensaje1, p1.generarTextoFactura(), "No se genero la factura correctamente");
    	assertEquals(mensaje2, p2.generarTextoFactura(), "No se genero la factura correctamente");
    	assertEquals(mensaje3, p3.generarTextoFactura(), "No se genero la factura correctamente"); 	
    }

}



