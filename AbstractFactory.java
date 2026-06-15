public class AbstractFactory {
    public static void main(String[] args) {
        
    }
}

abstract class CheckBox {

}

class OsCheckBox extends CheckBox {

}

class MacCheckBox extends CheckBox {

}

abstract class CheckboxFactory {

}


class OsCheckboxFactory extends CheckboxFactory {
    public CheckBox getCheckbox() {
       return new OsCheckBox();
    }
}

class MacCheckboxFactory extends CheckboxFactory {
    public CheckBox getCheckbox() {
       return new MacCheckBox();
    }
}


abstract class Assemble {
  public Assemble assemble;
  public Assemble getAssemble(String system) {
    switch (system) {
        case "OS":
            return new OsAssemble();
        case "MAC":
            return new MacAssemble();
        default:
            break;
    }
    return null;
  }
}

class OsAssemble extends Assemble {
   public CheckboxFactory getCheckboxFactory() {
      return new OsCheckboxFactory();
   }
}

class MacAssemble extends Assemble {
   public CheckboxFactory getCheckboxFactory() {
      return new MacCheckboxFactory();
   }
}

