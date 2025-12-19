package site.sanikava.calulator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    TextView workingsTV;
    TextView resultsTV;
    String workings="";
    String formula ="";
    String tempFormula="";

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
        initTextViews();
    }

private void initTextViews(){
        workingsTV =(TextView) findViewById(R.id.workingsTextView);
        resultsTV =(TextView) findViewById(R.id.resultTextView);
}
public void equalsOnClick(){
//ToDo
}

    private void checkForPowerOf(){
      ArrayList<Integer> indexOfPowers = new ArrayList<>();
      for(int i=0;i <= indexOfPowers.size(); i++){
          if(workings.charAt(i)=="^"){
              indexOfPowers.add(i);
          }

      }
      formula=workings;
      tempFormula=workings;
      for(int i = 0;i<indexOfPowers.size();i++){
          changeFormula(indexOfPowers.get(i));
      }
    formula= tempFormula;
    }
    private void changeFormula(int index){
        String numberLeft = "";
        String numberRight = "";
        for (int i = index+1; i<workings.size();i++){
            if (isNumeric(workings.charAt(i))==true) {
                numberRight = numberRight + workings.charAt(i);
            }else{break;}
            }

        for(int i = index-1;i>=0;i--){
            if(isNumaric(workings.charAt(i))==true){
                numberLeft=workings.charAt(i)+ numberLeft;
            }else {break;}
    }
        String orig = numberLeft+"^"+numberRight;
        String changed = "Math.pow("+numberLeft+","+numberRight+")";
        tempFomula=rempformula.replace(orig,changed);
        }
        private boolean isNumeric(char c){
        if ((c<= '9' && c>='0') || c == '.'){
            return true;
            }
        return false;
        }
        public void clearOnClick(View view){
        workingsTV.setText("");
        workings="";
        resultTV.setText("");
        leftBracket=true;
        }
        public void bracketOnClick(View view){
        if(leftBracket==true){
            setWorkings("(");
            leftBracket==false;
        }else {
        setWorkings(")");
        leftBracket=true;
        }
    }

    public void zeroOnClick(View view){
        setWorkings("0");
    }
    public void oneOnClick(View view){
        setWorkings("1");
    }
    public void twoOnClick(View view){
        setWorkings("2");
    }public void threeOnClick(View view){
        setWorkings("3");
    }public void fourOnClick(View view){
        setWorkings("4");
    }public void fiveOnClick(View view){
        setWorkings("5");
    }public void sixOnClick(View view){
        setWorkings("6");
    }
    public void sevenOnClick(View view){
        setWorkings("7");
    }
    public void eightOnClick(View view){
        setWorkings("8");
    }
    public void nineOnClick(View view){
        setWorkings("9");
    }

    public void sumOnClick(View view){
        setWorkings("+");
    }
    public void multiOnClick(View view){
        setWorkings("*");
    }
    public void divOnClick(View view){
        setWorkings("/");
    }
    public void subOnClick(View view){
        setWorkings("-");
    }
}


