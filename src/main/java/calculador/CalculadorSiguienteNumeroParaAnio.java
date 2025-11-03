package calculador;

import lombok.Getter;
import lombok.Setter;
import org.openxava.calculators.ICalculator;
import org.openxava.jpa.XPersistence;

import javax.persistence.Query;

public class CalculadorSiguienteNumeroParaAnio implements ICalculator {
    @Getter
    @Setter
    private int anio;

    @Override
    public Object calculate() throws Exception {
        Query query = XPersistence.getManager()
                .createQuery("SELECT MAX(f.numero) FROM Factura f WHERE f.anio = :anio");
        query.setParameter("anio", anio);
        Integer maxNumero = (Integer) query.getSingleResult();
    return  maxNumero == null ? 1 : maxNumero + 1;
    }
}
