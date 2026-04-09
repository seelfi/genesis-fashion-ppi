package com.genesis.fashion.repository;

import com.genesis.fashion.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * EQUIVALENTE AL LABORATORIO:
 * En NetBeans + Java EE esta capa era el EJB Stateless (CustomerFacade)
 * anotado con @Stateless, corriendo dentro del contenedor GlassFish.
 *
 * AQUÍ EN SPRING BOOT:
 * @Service reemplaza @Stateless. Spring gestiona el ciclo de vida
 * de esta clase sin necesidad de un contenedor EJB externo.
 * La inyección de dependencias con @Autowired reemplaza al @EJB del lab pero en este caso no lo estoy usando por que en el service usare constructor.
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * EQUIVALENTE AL LABORATORIO:
     * En el lab esto se implementaba manualmente con CriteriaBuilder:
     *   CriteriaBuilder cb = em.getCriteriaBuilder();
     *   CriteriaQuery<Manufacturer> cq = cb.createQuery(Manufacturer.class);
     *   criteriaQuery.where(cb.like(manufacturer.get("name"), $name));
     *
     * AQUÍ EN SPRING BOOT:
     * Spring Data genera la consulta automáticamente leyendo el nombre
     * del método. ContainingIgnoreCase equivale al LIKE '%nombre%' del lab.
     */
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}