import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Polynomial{
    private double [] coeff;
    private int [] exp;

    public Polynomial(){
        this.coeff = new double[0];
        this.exp = new int[0];
    }

    public Polynomial(double [] input_coeff, int [] input_exp){
        if(input_coeff == null || input_exp == null){
            this.coeff = new double[0];
            this.exp = new int [0];
            return;
        }

        // assuming the length of input_coeff and input_exp are equal
        int input_len = input_coeff.length;
        this.coeff = new double [input_len];
        this.exp = new int [input_len];

        for(int i=0;i<input_len;i++){
            this.coeff[i] = input_coeff[i];
            this.exp[i] = input_exp[i];
        }
    }

    public Polynomial(File file) throws FileNotFoundException{
        Scanner input = new Scanner(file);
        String line = input.nextLine();
        input.close();

        line = line.replace("-", "+-");
        String[] terms = line.split("\\+");

        double[] temp_coeff = new double[terms.length];
        int[] temp_exp = new int[terms.length];
        int size = 0;

        for(String term: terms){
            double c;
            int e;

            if(term.contains("x") == false){
                c = Double.parseDouble(term);
                e = 0;
            }
            else{
                String [] s = term.split("x");
                if(s[0].equals("")){
                    c = 1.0;
                }
                else if(s[0].equals("-")){
                    c = -1.0;
                }
                else{
                    c = Double.parseDouble(s[0]);
                }

                if(s[1].equals("")){
                    e = 1;
                }
                else{
                    e = Integer.parseInt(s[1]);
                }
            }

            temp_coeff[size] = c;
            temp_exp[size] = e;
            size++;
        }

        this.coeff = new double[size];
        this.exp = new int[size];
        for (int i = 0; i < size; i++) {
            this.coeff[i] = temp_coeff[i];
            this.exp[i] = temp_exp[i];
        }
    }

    public Polynomial add(Polynomial p){
        if(p == null)
            p = new Polynomial();

        int len_p = p.coeff.length;
        int len_this = this.coeff.length;

        double[] temp_coeff = new double[len_p + len_this];
        int[] temp_exp = new int[len_p + len_this];
        int size = 0;

        for(int i = 0; i < len_this; i++){
            temp_coeff[size] = this.coeff[i];
            temp_exp[size] = this.exp[i];
            size++;
        }

        for(int i = 0; i < len_p; i++){
            int e = p.exp[i];
            double c = p.coeff[i];
            boolean exist = false;

            for(int j = 0; j < size; j++){
                if(temp_exp[j] == e){
                    temp_coeff[j] =  temp_coeff[j] + c;
                    exist = true;
                }
            }
            if(exist == false){
                temp_coeff[size] = c;
                temp_exp[size] = e;
                size++;
            }
        }


        int result_size = 0;
        for(int i=0;i<size;i++){
            if(Math.abs(temp_coeff[i]) > 1e-10){
                result_size++;
            }
        }

        double[] result_coeff = new double[result_size];
        int[] result_exp = new int[result_size];
        int id=0;

        for(int i=0;i<size;i++){
            if(Math.abs(temp_coeff[i]) > 1e-10){
                result_coeff[id] = temp_coeff[i];
                result_exp[id] = temp_exp[i];
                id++;
            }
        }

        Polynomial result = new Polynomial(result_coeff,result_exp);
        return result;
    }

    public double evaluate(double x){
        double result = 0.0;
        for(int i=0;i<this.coeff.length;i++){
            result = result + this.coeff[i] * Math.pow(x,this.exp[i]);
        }
        return result;
    }

    public boolean hasRoot(double root){
        double y = evaluate(root);
        if(Math.abs(y)< 1e-10)
            return true;
        else
            return false;
    }

    public Polynomial multiply(Polynomial p){
        if(p == null)  
            return new Polynomial();

        int len_p = p.coeff.length;
        int len_this = this.coeff.length;

        double[] temp_coeff = new double[len_p * len_this];
        int[] temp_exp = new int[len_p * len_this];
        int size = 0;

        for(int i=0;i<len_this;i++){
            for(int j=0;j<len_p;j++){
                double c = this.coeff[i] * p.coeff[j];
                int e = this.exp[i] + p.exp[j];
                boolean exist = false;

                for(int n=0; n<size;n++){
                    if(temp_exp[n] == e){
                        temp_coeff[n] =  temp_coeff[n] + c;
                        exist = true;
                    }
                }

                if(exist == false){
                    temp_coeff[size] = c;
                    temp_exp[size] = e;
                    size++;
                }
            }
        }

        int result_size = 0;
        for(int i=0;i<size;i++){
            if(Math.abs(temp_coeff[i]) > 1e-10){
                result_size++;
            }
        }

        double[] result_coeff = new double[result_size];
        int[] result_exp = new int[result_size];
        int id=0;

        for(int i=0;i<size;i++){
            if(Math.abs(temp_coeff[i]) > 1e-10){
                result_coeff[id] = temp_coeff[i];
                result_exp[id] = temp_exp[i];
                id++;
            }
        }

        Polynomial result = new Polynomial(result_coeff,result_exp);
        return result;
    }

    public void saveToFile(String filename) throws IOException{
        FileWriter out = new FileWriter(filename);
        String poly = "";

        for(int i=0;i<this.coeff.length;i++){
            double c = this.coeff[i];
            int e = this.exp[i];

            if(c > 0){
                poly = poly + "+";
            }

            if(e == 0){
                poly = poly + Double.toString(c);
            }
            else{
                if (c == 1.0) {
                    poly = poly + "x";
                } else if (c == -1.0) {
                    poly = poly + "-x";
                } else {
                    poly = poly + Double.toString(c) + "x";
                }

                if(e != 1){
                    poly = poly + Integer.toString(e);
                }
            }
        }

        if (poly.startsWith("+")) {
            poly = poly.substring(1);
        }

        out.write(poly);
        out.close();
    }
}
