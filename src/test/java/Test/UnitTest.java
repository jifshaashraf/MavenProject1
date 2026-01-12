package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import NewPackage.NewClass;

public class UnitTest {
  @Test
  public void testlogin1() 
  {
	 NewClass obj=new NewClass();
	 Assert.assertEquals(0,obj.userLogin("abc","abc123"));
	 
  }
  
  
 @Test 
 public void testlogin2() 
 {
	  NewClass obj=new NewClass();
	  Assert.assertEquals(1,obj.userLogin("abc","abc@123"));
 }
  
}
