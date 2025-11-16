package br.com.execicio.eq2grau2;

import android.util.Log;
import android.widget.Toast;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CtrMain {
    public CtrMain(){
        super();
    }

    public void calc(MainActivity screen){
        if(!testFields(screen)){
            return;
        }

        double axx = Double.parseDouble(screen.getEtnAxx().getText().toString());
        double bx = Double.parseDouble(screen.getEtnBx().getText().toString());
        double c = Double.parseDouble(screen.getEtnC().getText().toString());
        double delta = (bx * bx) - (4 * axx * c);

        if(delta < 0){
            screen.getTxvResult().setText(screen.getString(R.string.rootless));
            clearFields(screen);
            return;
        }

        double x1 = (-bx + Math.sqrt(delta)) / (2 * axx);
        double x2 = (-bx - Math.sqrt(delta)) / (2 * axx);

        Log.v("X\'", String.valueOf(x1));
        BigDecimal r1 = new BigDecimal(x1)
                .setScale(2, RoundingMode.UP);

        Log.v("X\"", String.valueOf(x2));
        BigDecimal r2 = new BigDecimal(x2)
                .setScale(2, RoundingMode.UP);

        StringBuffer equals = new StringBuffer();
        if(delta > 0){
            equals.append(r1.toString());
            equals.append(" ; ");
            equals.append(r2.toString());
        }else{
            equals.append(r1.toString());
        }
        screen.getTxvResult().setText(equals.toString());

        clearFields(screen);
    }

    private boolean testFields(MainActivity screen){
        if(screen.getEtnAxx().getText().toString().isEmpty()){
            Toast.makeText(screen,
                    R.string.fill_axx,
                    Toast.LENGTH_LONG).show();
            Log.e(String.valueOf(R.string.space_empty),
                    screen.getString(R.string.fill_axx));
            screen.getEtnAxx().requestFocus();
            return false;
        }
        if(screen.getEtnBx().getText().toString().isEmpty()){
            Toast.makeText(screen,
                    R.string.fill_bx,
                    Toast.LENGTH_LONG).show();
            Log.e(String.valueOf(R.string.space_empty),
                    screen.getString(R.string.fill_bx));
            screen.getEtnBx().requestFocus();
            return false;
        }
        if(screen.getEtnC().getText().toString().isEmpty()){
            Toast.makeText(screen,
                    R.string.fill_c,
                    Toast.LENGTH_LONG).show();
            Log.e(String.valueOf(R.string.space_empty),
                    screen.getString(R.string.fill_c));
            screen.getEtnC().requestFocus();
            return false;
        }
        if(Double.parseDouble(screen.getEtnAxx().getText().toString()) == 0){
            Toast.makeText(screen,
                    R.string.notxx,
                    Toast.LENGTH_LONG).show();
            Log.e(String.valueOf(R.string.notxx),
                    screen.getString(R.string.notxx));
            screen.getEtnAxx().requestFocus();
            return false;
        }
        return true;
    }

    private void clearFields(MainActivity screen){
        screen.getEtnAxx().setText("");
        screen.getEtnBx().setText("");
        screen.getEtnC().setText("");
    }
}
