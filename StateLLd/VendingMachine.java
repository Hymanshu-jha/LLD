package StateLLd;

public class VendingMachine {
    
}

abstract class State {
    abstract State insertCash();
    abstract State selectProduct();
    abstract State dispenseProduct();
    abstract State returnCoin();
    abstract State Refill();
}

class InsertingState {
    
}

class SelectingState {

}

class DispensingState {

}

class ReturningState {
    
}

class RefillingState {

}
