//package com.lowes;
//
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//
//@RunWith(MockitoJUnitRunner.class)
//public class ControllerExTest {
//    @InjectMock
//    private ControllerEx controller;
//
//    @Mock
//    UserRepository repository;
//
//    public ControllerExTest() {
//        MockitoAnnotations.initMock();
//    }
//
//    @Test
//    public void writeTest() {
//        // Arrange
//        User user = new User();
//        Mockito.when(repository).write(isA(User.class)).return(new User());
//        //Act
//        User response = controller.create(user);
//        // Assert
//        Assert.assertNotNull(response);
//    }
//
//
//}
