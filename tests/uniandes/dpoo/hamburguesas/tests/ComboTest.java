package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Combo;

public class ComboTest {
	private ProductoMenu producto1;
	private ProductoMenu producto2;
	private ProductoMenu producto3;
	private ProductoMenu producto4;
	private ProductoMenu producto5;
	
	private Combo combo1;
	private Combo combo2;
	private Combo combo3;
	
	@BeforeEach
    void setUp( ) throws Exception {
		
        producto1 = new ProductoMenu("Hamburguesa", 32000);
        producto2 = new ProductoMenu("Papas Fritas", 6500);
        producto3 = new ProductoMenu("Bebida", 5500);
        producto4 = new ProductoMenu("Nuggets", 21000);
        producto5 = new ProductoMenu("Helado Vainilla", 4600);
        
        ArrayList<ProductoMenu> lstProductosCombo1 = new ArrayList<>(Arrays.asList(producto1, producto2, producto3));
        ArrayList<ProductoMenu> lstProductosCombo2 = new ArrayList<>(Arrays.asList(producto4, producto2, producto3));
        ArrayList<ProductoMenu> lstProductosCombo3 = new ArrayList<>(Arrays.asList(producto5, producto2));
        
        combo1 = new Combo("Combo Hamburguesa", 0, lstProductosCombo1);
        combo2 = new Combo("Combo Nuggets", 1, lstProductosCombo2);
        combo3 = new Combo("Combo Helado", 0, lstProductosCombo3);
    }
	
	
    @AfterEach
    void tearDown( ) throws Exception
    {
    }
    
    
    // TESTS
    
    
    /**
     * El test ya se encarga de probar todos los metodos de la clase 'Combo'
     * El único metodo que no se prueba es el de 'generarTextoFactura'
     */
    @Test
    void testConstructor() {
    	// Verificar nombre del combo
    	assertEquals("Combo Hamburguesa", combo1.getNombre(), "El nombre del combo es incorrecto");
    	assertEquals("Combo Nuggets", combo2.getNombre(), "El nombre del combo es incorrecto");
    	assertEquals("Combo Helado", combo3.getNombre(), "El nombre del combo es incorrecto");
    	
    	// Verificar precio del combo
    	assertEquals(44000, combo1.getPrecio(), "El precio del combo es incorrecto");
    	assertEquals(0, combo2.getPrecio(), "El precio del combo es incorrecto");
    	assertEquals(11100, combo3.getPrecio(), "El precio del combo es incorrecto");
    }
    
    /**
     * El test se encarga de probar el metodo 'generarTextoFactura' en los diferentes casos
     */
    @Test
    void testGenerarFactura() {
    	String mensaje1 = "Combo seleccionado: " + combo1.getNombre() + "\nDescuento: " + combo1.getDescuento() + "\nprecio total: " + combo1.getPrecio() + "\n";
    	String mensaje2 = "Combo seleccionado: " + combo2.getNombre() + "\nDescuento: " + combo2.getDescuento() + "\nprecio total: " + combo2.getPrecio() + "\n";
    	String mensaje3 = "Combo seleccionado: " + combo3.getNombre() + "\nDescuento: " + combo3.getDescuento() + "\nprecio total: " + combo3.getPrecio() + "\n";
    	
    	assertEquals(mensaje1, combo1.generarTextoFactura(), "No se genero la factura correctamente");
    	assertEquals(mensaje2, combo2.generarTextoFactura(), "No se genero la factura correctamente");
    	assertEquals(mensaje3, combo3.generarTextoFactura(), "No se genero la factura correctamente");
    }

}
