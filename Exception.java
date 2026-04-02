package LT03;

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) { super(message); }
}

class DataNotFoundException extends Exception {
    public DataNotFoundException(String message) { super(message); }
}
