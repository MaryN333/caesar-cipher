package cz.wz.marysidy.caesar.exception;
//непроверяемые искл
public class CaesarException extends RuntimeException{//Exception{


    public CaesarException() {
    }

    public CaesarException(String message) {
        super(message);
    }


    public CaesarException(String message, Throwable cause) {
        super(message, cause);
    }

    public CaesarException(Throwable cause) {
        super(cause);
    }
}
