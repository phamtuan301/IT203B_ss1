package exception;

public class uncheckedexception extends RuntimeException{
    private String error;
    public uncheckedexception(String message){
        super(message);
    }
    public String getError(){
        return error;
    }
    public void setError(String error){
        this.error = error;
    }
}
