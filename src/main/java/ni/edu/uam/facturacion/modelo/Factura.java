package ni.edu.uam.facturacion.modelo;

import calculador.CalculadorSiguienteNumeroParaAnio;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.*;
import org.openxava.calculators.CurrentDateCalculator;
import org.openxava.calculators.CurrentLocalDateCalculator;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Collection;

@Entity
@Getter
@Setter
public class Factura {
    @Id
    @GeneratedValue(generator = "system-uuid")
    @Hidden
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    @Column(length = 32)
    String oid;

    @DefaultValueCalculator(CurrentDateCalculator.class)
    @Column(length = 4)
    int anio;

    @Column(length = 6)
            @DefaultValueCalculator(value = CalculadorSiguienteNumeroParaAnio.class,
            properties = @PropertyValue(name = "anio"))
    int numero;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    Cliente cliente;

    @ElementCollection
    @ListProperties("producto.numero,producto.descripcion, cantidad")
    Collection<Detalle> detalles;

    @Required
            @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    LocalDate fecha;

    @Stereotype("MEMO")
    String Observaciones;

}
