package br.com.execicio.eq2grau2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txvLabel;
    private EditText etnAxx;
    private EditText etnBx;
    private EditText etnC;
    private TextView txvLabelResult;
    private TextView txvResult;
    private Button btnCalc;
    private CtrMain ctrMain;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txvLabel = findViewById(R.id.txvLabel);
        etnAxx = findViewById(R.id.etnAxx);
        etnBx = findViewById(R.id.etnBx);
        etnC = findViewById(R.id.etnC);
        txvLabelResult = findViewById(R.id.txvLabelResult);
        txvResult = findViewById(R.id.txvResult);
        btnCalc = findViewById(R.id.btnCalc);

        ctrMain = new CtrMain();

        btnCalc.setOnClickListener(op -> ctrMain.calc(this));
    }

    public TextView getTxvLabel() {
        return txvLabel;
    }

    public void setTxvLabel(TextView txvLabel) {
        this.txvLabel = txvLabel;
    }

    public EditText getEtnAxx() {
        return etnAxx;
    }

    public void setEtnAxx(EditText etnAxx) {
        this.etnAxx = etnAxx;
    }

    public EditText getEtnBx() {
        return etnBx;
    }

    public void setEtnBx(EditText etnBx) {
        this.etnBx = etnBx;
    }

    public EditText getEtnC() {
        return etnC;
    }

    public void setEtnC(EditText etnC) {
        this.etnC = etnC;
    }

    public TextView getTxvLabelResult() {
        return txvLabelResult;
    }

    public void setTxvLabelResult(TextView txvLabelResult) {
        this.txvLabelResult = txvLabelResult;
    }

    public TextView getTxvResult() {
        return txvResult;
    }

    public void setTxvResult(TextView txvResult) {
        this.txvResult = txvResult;
    }

    public Button getBtnCalc() {
        return btnCalc;
    }

    public void setBtnCalc(Button btnCalc) {
        this.btnCalc = btnCalc;
    }
}