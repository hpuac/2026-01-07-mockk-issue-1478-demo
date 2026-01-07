package com.example.demo

import org.springframework.stereotype.Service

@Service
class MyDemoStore {
    fun getData(
        someParam: String,
        theValueClassParam: DemoValueClass,
    ): DemoValueClass? = DemoValueClass("$someParam-unrelated-implementation")
}
