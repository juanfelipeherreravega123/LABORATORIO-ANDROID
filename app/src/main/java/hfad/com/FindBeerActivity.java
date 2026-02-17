package hfad.com;

import android.os.Bundle;
import android.app.Activity;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.List;


public class FindBeerActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_beer);

    }
    public void onClickFindBeer(View view) {

        Spinner color = findViewById(R.id.color);
        String beerType = String.valueOf(color.getSelectedItem());

        BeerExpert expert = new BeerExpert();
        List<String> brandList = expert.getBrands(beerType);

        TextView brands = (TextView) findViewById(R.id.brands);

        StringBuilder formattedBrands = new StringBuilder();

        for (String brand : brandList) {
            formattedBrands.append(brand).append("\n");
        }

        brands.setText(formattedBrands.toString());
    }

}