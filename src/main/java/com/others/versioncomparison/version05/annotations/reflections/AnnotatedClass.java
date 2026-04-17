package com.others.versioncomparison.version05.annotations.reflections;

@Author(name = "Johny")
@Version(number = 1.0)
public class AnnotatedClass {

    @Author(name = "Author1")
    @Version(number = 2.0f)
    public void annotatedMethod1() {
    }

    @Author(name = "Author2")
    @Version(number = 4.0)
    public void annotatedMethod2() {
    }
}