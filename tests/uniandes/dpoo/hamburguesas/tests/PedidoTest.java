package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;

public class PedidoTest {
	
	private ProductoMenu producto1;
	private ProductoMenu producto2;
	private ProductoMenu producto3;
	private ProductoMenu producto4;
	private ProductoMenu producto5;
	
	private ProductoAjustado producto1A;
	private ProductoAjustado producto2A;
	private ProductoAjustado producto3A;
	
	private Ingrediente ingrediente1;
	private Ingrediente ingrediente2;
	private Ingrediente ingrediente3;
	
	private Combo combo1;
	private Combo combo2;
	private Combo combo3;
	
	private Pedido pedido1;
	private Pedido pedido2;
	private Pedido pedido3;
	
	
	@BeforeEach
    void setUp( ) throws Exception {
		
        producto1 = new ProductoMenu("Hamburguesa", 32000);
        producto2 = new ProductoMenu("Papas Fritas", 6500);
        producto3 = new ProductoMenu("Bebida", 5500);
        producto4 = new ProductoMenu("Nuggets", 21000);
        producto5 = new ProductoMenu("Helado Vainilla", 4600);
        
        ingrediente1 = new Ingrediente("Queso", 2000);
		ingrediente2 = new Ingrediente("Tocineta", 6000);
		ingrediente3 = new Ingrediente("Cebolla", 4200);
        
        
        // producto sin añadir ni eliminar ingredientes
        producto1A = new ProductoAjustado(producto1);
        
        
        // producto añadiendo ingredientes
        producto2A = new ProductoAjustado(producto2);
        producto2A.agregarIngrediene(ingrediente1);
        producto2A.agregarIngrediene(ingrediente2);
        producto2A.agregarIngrediene(ingrediente3);
        
        
        // producto eliminando ingredientes
        producto3A = new ProductoAjustado(producto3);
        producto3A.eliminarIngrediente(ingrediente1);
        producto3A.eliminarIngrediente(ingrediente2);
        producto3A.eliminarIngrediente(ingrediente3);
        
        ArrayList<ProductoMenu> lstProductosCombo1 = new ArrayList<>(Arrays.asList(producto1, producto2, producto3));
        ArrayList<ProductoMenu> lstProductosCombo2 = new ArrayList<>(Arrays.asList(producto4, producto2, producto3));
        ArrayList<ProductoMenu> lstProductosCombo3 = new ArrayList<>(Arrays.asList(producto5, producto2));
        
        combo1 = new Combo("Combo Hamburguesa", 0, lstProductosCombo1);
        combo2 = new Combo("Combo Nuggets", 1, lstProductosCombo2);
        combo3 = new Combo("Combo Helado", 0, lstProductosCombo3);
        
        // Solo Combos
        pedido1 = new Pedido("Gabriel", "Carrera 9 # 3- 00");
        pedido1.agregarProducto(combo1);
        pedido1.agregarProducto(combo2);
        pedido1.agregarProducto(combo3);
        
        // Solo Productos Ajustados
        pedido2 = new Pedido("Ana", "Carrera 7 # 5- 79");
        pedido2.agregarProducto(producto1A);
        pedido2.agregarProducto(producto2A);
        pedido2.agregarProducto(producto3A);
        
        // Combos y Productos Ajustados
        pedido3 = new Pedido("David", "Carrera 11 # 8- 10");
        pedido3.agregarProducto(combo1);
        pedido3.agregarProducto(combo2);
        pedido3.agregarProducto(combo3);
        pedido3.agregarProducto(producto1A);
        pedido3.agregarProducto(producto2A);
        pedido3.agregarProducto(producto3A);  
    }
	
	
    @AfterEach
    void tearDown() {
    	pedido1 = null;
    	pedido2 = null;
    	pedido3 = null;
    	
    	Pedido.setNumeroPedidos(0);
    }
    
    
    // TESTS
    
    
    @Test
    void testConstructor() {
    	// Verificar id del pedido
    	assertEquals(0, pedido1.getIdPedido(), "el 'id' del pedido no es correcto");
    	assertEquals(1, pedido2.getIdPedido(), "el 'id' del pedido no es correcto");
    	assertEquals(2, pedido3.getIdPedido(), "el 'id' del pedido no es correcto");
    	
    	// Verificar nombre del cliente
    	assertEquals("Gabriel", pedido1.getNombreCliente(), "el nombre del cliente no es correcto");
    	assertEquals("Ana", pedido2.getNombreCliente(), "el nombre del cliente no es correcto");
    	assertEquals("David", pedido3.getNombreCliente(), "el nombre del cliente no es correcto");
    	
    	// Verificar precio del pedido
    	assertEquals(65569, pedido1.getPrecioTotalPedido(), "el precio del pedido no es correcto");
    	assertEquals(66878, pedido2.getPrecioTotalPedido(), "el precio del pedido no es correcto");
    	assertEquals(132447, pedido3.getPrecioTotalPedido(), "el precio del pedido no es correcto");
    }
    
    
    @Test
    void testGenerarFactura() throws FileNotFoundException {
    	String facturaPedido1 = pedido1.generarTextoFactura();
    	String facturaPedido2 = pedido2.generarTextoFactura();
    	String facturaPedido3 = pedido3.generarTextoFactura();
    	
    	// Verificar string de factura
    	assertNotNull(facturaPedido1, "la factura no se genero correctamente");
    	assertNotNull(facturaPedido2, "la factura no se genero correctamente");
    	assertNotNull(facturaPedido3, "la factura no se genero correctamente");
    	
    	// Verificar generación de factura
    	File archivo1 = new File("./tests/facturas/facturaPedido1");
    	File archivo2 = new File("./tests/facturas/facturaPedido2");
    	File archivo3 = new File("./tests/facturas/facturaPedido3");
    	
    	pedido1.guardarFactura(archivo1);
    	pedido2.guardarFactura(archivo2);
    	pedido3.guardarFactura(archivo3);
    	
    	assertTrue(archivo1.exists(), "La factura no se guardo correctamente");
    	assertTrue(archivo2.exists(), "La factura no se guardo correctamente");
    	assertTrue(archivo3.exists(), "La factura no se guardo correctamente");
    	
    	
    }

}
