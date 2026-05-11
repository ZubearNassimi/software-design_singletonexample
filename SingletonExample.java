/**
 * @author Zubear Nassimi
 */
package singletonexample;

public class SingletonExample 
{
    public static void main(String[] args) 
    {
        Singleton s1 = Singleton.getInstance();
        System.out.println(s1);
        Singleton s2 = Singleton.getInstance();
        System.out.println(s2);
    }
}

class Singleton //can name it anything doesnt have to be singleton
{
    private static Singleton obj=null;
    
    private Singleton() //declare private instead of public
    {
        System.out.println("from the constructor");
    }
    
    public static Singleton getInstance() //create an object of this class, by making static
    {                                     //you can call method without making an instance.
        if(obj == null)
        {
            obj = new Singleton(); // here we use constructor
        }
        return obj;
    }
}


//step 1. declare constructor as private. this will cause other classes
//to throw an error because other classes cannot access it.

//step 2. create a global(static) object variable

//step 3. method provides object

//if you run program. you will see that both memory addresses are same.