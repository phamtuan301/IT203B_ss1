package exception;

public class checkedexception extends Exception{
    private String error;
    public checkedexception(String message){
        super(message);
    }
    public void setError(String error){
        this.error = error;
    }
    public String getError(){
        return error;
    }

}
