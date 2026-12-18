/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class InsuranceProviderTest {
    private InsuranceProvider provider;
    @Before
    public void setUp() {
        provider= new InsuranceProvider(1,"Provider A","0501234567");
    }
    @Test
    public void testValidatePolicyValid(){
        assertTrue(provider.validatePolicy("POL-1010"));
    }
    @Test
    public void testValidatePolicyNull(){
        assertFalse(provider.validatePolicy(null));
    }
    @Test
    public void testValidatePolicyBlank(){
        assertFalse(provider.validatePolicy(""));
    }
    @Test
    public void testValidatePolicyInvalidNumber(){
        assertFalse(provider.validatePolicy("ABC-1010"));
    }
    @Test
    public void testAuthorizePaymentValid(){
        assertTrue(provider.authorizePayment("POL-1010", 500.0));
    }
    @Test
    public void testAuthorizePaymentInvalidPolicy(){
        assertFalse(provider.authorizePayment("ABC-1010", 500.0));        
    }
    @Test
    public void testAuthorizePaymentNegativeAmount(){
        assertFalse(provider.authorizePayment("POL-1010", -100.0));
    }
    @Test
    public void testAuthorizePaymentZeroAmount() {
        assertTrue(provider.authorizePayment("POL-1010", 0.0));
    }
    @Test
    public void testGetProvider_Id() {
        assertEquals(1,provider.getProvider_Id());
    }
    @Test
    public void testGetProvider_Name() {
        assertEquals("Provider A",provider.getProvider_Name());
    }
    @Test
    public void testGetContact_Number() {
        assertEquals("0501234567",provider.getContact_Number());
    }
}
