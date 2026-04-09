package com.genesis.fashion.controller;

import com.genesis.fashion.model.Producto;
import com.genesis.fashion.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * EQUIVALENTE AL LABORATORIO:
 * En NetBeans + Java EE este era el ManagedBean (BankingBeanAjax)
 * anotado con @Named y @SessionScoped, registrado en faces-config.xml.
 *
 * AQUÍ EN SPRING BOOT:
 * @Controller reemplaza el ManagedBean. No necesitas registrarlo
 * en ningún XML, Spring lo detecta automáticamente.
 * El Model reemplaza los atributos del ManagedBean que la vista leía
 * con expresiones como #{bankingBeanAjax.message}
 */
@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // Listar todos los productos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.listarTodos());
        return "productos/listar";
    }

    // Mostrar formulario para crear
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "productos/formulario";
    }

    // Guardar producto nuevo o editado
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        productoService.guardar(producto);
        return "redirect:/productos";
    }

    // Mostrar formulario para editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.buscarPorId(id));
        return "productos/formulario";
    }

    // Eliminar producto
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

    /**
     * EQUIVALENTE AL LABORATORIO:
     * En JSF el Ajax llamaba directamente al ManagedBean mediante
     * listener="#{manufacturerManagedBean.nombreChangeListener}"
     *
     * AQUÍ EN SPRING BOOT:
     * @ResponseBody le dice a Spring que retorne JSON directamente
     * en lugar de buscar un archivo HTML en templates/.
     * El fetch() del JavaScript consumirá este endpoint.
     */
    @GetMapping("/buscar")
    @ResponseBody
    public List<Producto> buscar(@RequestParam String nombre) {
        return productoService.buscarPorNombre(nombre);
    }
}