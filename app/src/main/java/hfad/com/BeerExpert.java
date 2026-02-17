package hfad.com;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {

    public List<String> getBrands(String zone) {

        List<String> brands = new ArrayList<>();

        if (zone.equals("Caribe")) {
            brands.add("Terpel - Barranquilla (Calle 30)");
            brands.add("Esso - Cartagena (Bocagrande)");
            brands.add("Primax - Santa Marta (Troncal Caribe)");

        } else if (zone.equals("Andina")) {
            brands.add("Terpel - Bogotá (Autopista Norte)");
            brands.add("Primax - Medellín (El Poblado)");
            brands.add("Esso - Bucaramanga (Cabecera)");

        } else if (zone.equals("Pacífico")) {
            brands.add("Primax - Cali (Av. 6N)");
            brands.add("Terpel - Buenaventura (Vía al Puerto)");

        } else if (zone.equals("Orinoquía")) {
            brands.add("Terpel - Villavicencio (Vía Restrepo)");
            brands.add("Primax - Yopal (Centro)");

        } else if (zone.equals("Amazonía")) {
            brands.add("Terpel - Leticia (Aeropuerto)");

        } else {
            brands.add("No hay estaciones registradas para esta zona.");
        }

        return brands;
    }
}
