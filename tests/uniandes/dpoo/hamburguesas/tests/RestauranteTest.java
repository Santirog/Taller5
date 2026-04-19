package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.Pedido;

public class RestauranteTest {
	private Restaurante restauranteConErrores;
	private Restaurante restauranteVacio;
	private File archivoIngredientes;
	private File archivoMenu;
	private File archivoCombos;
	private File archivoCombosProductoFaltante;
	
	
	@BeforeEach
    void setUp( ) throws Exception
    {
		archivoIngredientes = new File("./data/ingredientes.txt");
		archivoMenu = new File("./data/menu.txt");
		archivoCombos = new File("./data/combos.txt");
		archivoCombosProductoFaltante = new File("./data/combosProductoFaltante.txt");
		
		restauranteConErrores = new Restaurante();
		
		restauranteVacio = new Restaurante();
    }
	
	
	// TESTS - EXCEPTIONS
	
	@Test
	void testExcepcionIngredientesRepetidos() throws NumberFormatException, IOException {
		restauranteConErrores.getIngredientes().add(new Ingrediente("lechuga", 1000));
        try {
            // Llama al método que debe lanzar la excepción
            restauranteConErrores.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("El ingrediente lechuga está repetido", e.getMessage());
        }
    }
	
	@Test
	void testExcepcionProductosRepetidos() throws NumberFormatException, IOException {
		restauranteConErrores.getMenuBase().add(new ProductoMenu("corral", 14000));
        try {
            // Llama al método que debe lanzar la excepción
            restauranteConErrores.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("El producto corral está repetido", e.getMessage());
        }
    }
	
	@Test
	void testExcepcionCombosRepetidos() throws NumberFormatException, IOException {
		restauranteConErrores.getMenuCombos().add(new Combo("combo corral", 0.1, 
				new ArrayList<ProductoMenu>(Arrays.asList(new ProductoMenu("papas medianas", 5500), 
						new ProductoMenu("gaseosa", 5000)))));
        try {
            // Llama al método que debe lanzar la excepción
            restauranteConErrores.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("El producto combo corral está repetido", e.getMessage());
        }
    }
	
	@Test
	void testExcepcionProductoFaltante() throws NumberFormatException, IOException {
        try {
            // Llama al método que debe lanzar la excepción
            restauranteConErrores.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombosProductoFaltante);
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("El producto pescado no aparece en la información del restaurante", e.getMessage());
        }
    }
	
	@Test
	void testExcepcionPedidoEnCurso() throws YaHayUnPedidoEnCursoException {
		restauranteConErrores.iniciarPedido("Gabriel", "carrera 9 #3- 00");
        try {
            // Llama al método que debe lanzar la excepción
            restauranteConErrores.iniciarPedido("Ana", "carrera 7 #11- 78");
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("Ya existe un pedido en curso, para el cliente Gabriel así que no se puede crear un pedido para Ana",
            		e.getMessage());
        }
    }
	
	@Test
	void testExcepcionNoHayPedidoEnCurso() throws NoHayPedidoEnCursoException, IOException {
        try {
            // Llama al método que debe lanzar la excepción
        	restauranteConErrores.cerrarYGuardarPedido();
        } catch (HamburguesaException e) {
            // Verificación adicional sobre el mensaje de la excepción si es necesario
            assertEquals("Actualmente no hay un pedido en curso", e.getMessage());
        }
    }
	
	
	
	// TESTS - PRUEBAS RESTAURANTE
	
	@Test
	void testPedido() throws NumberFormatException, HamburguesaException, IOException {
		restauranteVacio.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
		
		//Verificar que el pedido se inicializo
		restauranteVacio.iniciarPedido("Gabriel", "Carrera 9 #3- 00");
		assertNotNull(restauranteVacio.getPedidoEnCurso(), "No se inicio el pedido correctamente");
		assertEquals(new ArrayList<Pedido>(), restauranteVacio.getPedidos(), "Se cerro el pedido antes de tiempo");
		
		// Verificar que el pedido se cerro y guardo
		restauranteVacio.cerrarYGuardarPedido();
		assertNull(restauranteVacio.getPedidoEnCurso(), "No se cerro correctamente el pedido");
		assertTrue(restauranteVacio.getPedidos().size() > 0, "No se guardo correctamente el pedido");
	}
}
