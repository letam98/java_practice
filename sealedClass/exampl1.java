package sealedClass;

sealed class A permits B,C {

}


non-sealed class B extends A{

}

sealed class  C extends A permits D{

}

non-sealed class D extends C{

}

public class exampl1 {
    public static void main(String[] args) {

    }
}
