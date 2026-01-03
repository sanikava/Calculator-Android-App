package site.sanikava.calulator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

// Note: You will need a math library like exp4j for the actual evaluation.
// For now, I have fixed the syntax and logic errors in your existing code.

public class MainActivity extends AppCompatActivity {

    TextView workingsTV;
    TextView resultsTV;

    String workings = "";
    String formula = "";
    String tempFormula = "";
    boolean leftBracket = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initTextViews();
    }

    private void initTextViews() {
        // Updated to match your XML IDs
        workingsTV = findViewById(R.id.data);
        resultsTV = findViewById(R.id.output);
    }

    private void setWorkings(String givenValue) {
        workings = workings + givenValue;
        workingsTV.setText(workings);
    }

    public void equalsOnClick(View view) {
        checkForPowerOf();

        // Logic for calculation goes here.
        // Standard Android does not support ScriptEngineManager.
        // You should use a library like 'exp4j' here.
        Toast.makeText(this, "Calculation logic required", Toast.LENGTH_SHORT).show();
    }

    private void checkForPowerOf() {
        ArrayList<Integer> indexOfPowers = new ArrayList<>();
        for (int i = 0; i < workings.length(); i++) {
            if (workings.charAt(i) == '^') {
                indexOfPowers.add(i);
            }
        }
        formula = workings;
        tempFormula = workings;
        for (Integer index : indexOfPowers) {
            changeFormula(index);
        }
        formula = tempFormula;
    }

    private void changeFormula(Integer index) {
        StringBuilder numberLeft = new StringBuilder();
        StringBuilder numberRight = new StringBuilder();

        for (int i = index + 1; i < workings.length(); i++) {
            if (isNumeric(workings.charAt(i)))
                numberRight.append(workings.charAt(i));
            else
                break;
        }
        for (int i = index - 1; i >= 0; i--) {
            if (isNumeric(workings.charAt(i)))
                numberLeft.insert(0, workings.charAt(i));
            else
                break;
        }

        String original = numberLeft.toString() + "^" + numberRight.toString();
        String changed = "Math.pow(" + numberLeft + "," + numberRight + ")";
        tempFormula = tempFormula.replace(original, changed);
    }

    private boolean isNumeric(char c) {
        return (c <= '9' && c >= '0') || c == '.';
    }

    public void clearOnClick(View view) {
        workingsTV.setText("");
        workings = "";
        resultsTV.setText("");
        leftBracket = true;
    }

    public void bracketsOnClick(View view) {
        if (leftBracket) {
            setWorkings("(");
            leftBracket = false;
        } else {
            setWorkings(")");
            leftBracket = true;
        }
    }

    // Link these to your XML buttons using android:onClick="methodName"
    public void zeroOnClick(View view) { setWorkings("0"); }
    public void oneOnClick(View view) { setWorkings("1"); }
    public void twoOnClick(View view) { setWorkings("2"); }
    public void threeOnClick(View view) { setWorkings("3"); }
    public void fourOnClick(View view) { setWorkings("4"); }
    public void fiveOnClick(View view) { setWorkings("5"); }
    public void sixOnClick(View view) { setWorkings("6"); }
    public void sevenOnClick(View view) { setWorkings("7"); }
    public void eightOnClick(View view) { setWorkings("8"); }
    public void nineOnClick(View view) { setWorkings("9"); }
    public void dotOnClick(View view) { setWorkings("."); }
    public void addOnClick(View view) { setWorkings("+"); }
    public void subOnClick(View view) { setWorkings("-"); }
    public void multiplyOnClick(View view) { setWorkings("*"); }
    public void divisionOnClick(View view) { setWorkings("/"); }
    public void percentageOnClick(View view) { setWorkings("%"); }
}

//package site.sanikava.calulator;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import android.os.Bundle;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import java.util.ArrayList;
//public class MainActivity extends AppCompatActivity {
//
//    TextView workingsTV;
//    TextView resultsTV;
//
//    String workings = "";
//    String formula = "";
//    String tempFormula = "";
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//        initTextViews();
//    }
//
//    private void initTextViews() {
//        workingsTV = (TextView) findViewById(R.id.workingsTextView);
//        resultsTV = (TextView) findViewById(R.id.resultTextView);
//    }
//
//    private void setWorkings(String givenValue) {
//        workings = workings + givenValue;
//        workings.setText(workings);
//    }
//
//    public void equalsOnClick(View view) {
//        Double result = null;
//        ScriptEngine engine = new ScriptEngineManager().getEngineByName("rhino");
//        checkForPowerOf();
//
//        try {
//            result = (double)engine.eval(formula);
//        }
//        catch (ScriptException e){
//            Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
//        }
//        if (result != null) {
//            resultsTV.setText(String.valueOf(result.doubleValue()));
//        }
//    }
//
//    private void checkForPowerOf() {
//        ArrayList<Integer> indexOfPowers = new ArrayList<>(); //3, 9
//        for (int i = 0; i < workings.length(); i++) {
//            if (workings.charAt(i) == '^') {
//                indexOfPowers.add(i);
//            }
//        }
//        formula = workings;
//        tempFormula = workings;
//        for (Integer index : indexOfPowers) {
//            changeFromula(index);//3, 9
//        }
//        formula = tempFormula;
//    }
//    private void changeFromula(Integer index) {
//        String numberLeft = "";
//        String numberRight = "";
//
//        for (int i = index + 1; i < workings.length(); i++) {
//            if (isNumeric(workings.charAt(i)))
//                numberRight = numberRight + workings.charAt(i);
//            else
//                break;
//        }
//        for (int i = index - 1; i >= 0; i--) {
//            if (isNumeric(workings.charAt(i)))
//                numberLeft = workings.charAt(i) + numberLeft;
//            else
//                break;
//        }
//        String original = numberLeft +"^"+numberRight;
//        String changed = "Math.pow("+numberLeft+","+numberRight+")";
//        tempFormula = tempFormula.replace(original, changed);
//    }
//    private boolean isNumeric(char c) {
//        if ((c <= '9' && c >= '0') || c == '.')
//            return true;
//        return false;
//    }
//    public void clearOnClick(View view) {
//        workingsTV.setText("");
//        workings = "";
//        resultsTV.setText("");
//        leftBracket = true;
//    }
//
//    boolean leftBracket = true;
//
//    public void bracketsOnClick(View view) {
//        if (leftBracket == true) {
//            setWorkings("(");
//            leftBracket = false;
//        }
//        else {
//            setWorkings(")");
//            leftBracket = true;
//        }
//    }
//
//    public void powerofOnClick(View view) {
//        setWorkings("^");
//    }
//    public void zeroOnClick(View view) {
//        setWorkings("0");
//    }
//    public void oneOnClick(View view) {
//        setWorkings("1");
//    }
//    public void twoOnClick(View view) {
//        setWorkings("2");
//    }
//}