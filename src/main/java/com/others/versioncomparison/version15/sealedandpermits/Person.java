package com.others.versioncomparison.version15.sealedandpermits;

public abstract sealed class Person
        permits Employee, Manager {

    //...
}