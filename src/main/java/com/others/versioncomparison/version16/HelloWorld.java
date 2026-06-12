package com.others.versioncomparison.version16;

interface HelloWorld {
    default String helloMethod() {
        return "world";
    }
}