public class Polynomial {
    private double [] coeff;

    public Polynomial(){
        coeff = new double[]{0.0};
    }

    public Polynomial(double[] array){
        if(array == null){
            coeff = new double[]{0.0};
        }
        else{
            int l = array.length;
            coeff = new double[l]; 
            for(int i=0;i<l;i++){
                    coeff[i] = array[i];
            }
        }
    }

    public Polynomial add(Polynomial p){
        if(p == null)
            p = new Polynomial();

        int len_p = p.coeff.length;
        int len_coeff = coeff.length;
        double result [];
        int len_result;
        if(len_p >= len_coeff){
            len_result = len_p;
            result = new double [len_result];
            for(int i=0;i<len_coeff;i++){
                result[i] = coeff[i] + p.coeff[i];
            }
            for(int j=len_coeff;j<len_result;j++){
                result[j] = p.coeff[j];
            }
        }
        else{
            len_result = len_coeff;
            result = new double [len_result];
            for(int i=0;i<len_p;i++){
                result[i] = coeff[i] + p.coeff[i];
            }
            for(int j=len_p;j<len_result;j++){
                result[j] = coeff[j];
            }
        }

        return new Polynomial(result);
    }

    public double evaluate(double x){
        double sum = 0.0;
        for(int i=(coeff.length-1);i>=0;i--){
            sum = sum * x + coeff[i];
        }
        return sum;
    }

    public boolean hasRoot(double root){
        double y = evaluate(root);
        if(y <= 1e-10 && y >= -(1e-10))
            return true;
        else
            return false;
    }

}

