
import org.junit.Assert;
import org.junit.Test;

public class TestMathProgram {

    MathProgram obj = new MathProgram();

    //Addition
    @Test
    public void addPositiveNumbers(){
        Assert.assertEquals(20, obj.addition(10,10));
    }

    @Test
    public void addNegativeTwoNumbers(){
        Assert.assertEquals(-30, obj.addition(-15,-15));
    }

    @Test
    public void addNegativeOneNumber(){
        Assert.assertEquals(30, obj.addition(45,-15));
    }

    @Test
    public void addTwoZeroNumbers(){
        Assert.assertEquals(0, obj.addition(0,0));
    }

    @Test
    public void addZeroNumbers(){
        Assert.assertEquals(10, obj.addition(10,0));
    }

    //Subtraction
    @Test
    public void subPositiveNumber(){
        Assert.assertEquals(10,obj.subtraction(20,10));
    }

    //Multiplication
    @Test
    public void posMultiplication(){
        Assert.assertEquals(20,obj.multiplication(5,4));
    }
}
