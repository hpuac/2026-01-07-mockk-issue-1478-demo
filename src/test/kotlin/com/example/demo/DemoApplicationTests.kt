package com.example.demo

import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals

@SpringBootTest
class DemoApplicationTests {

	@MockkBean
	lateinit var myDemoStore: MyDemoStore

	@Test
	fun demoTest() {
		every {
			myDemoStore.getData(
				any<String>(),
				any()
			)
		} answers {
			val firstArg = firstArg<String>()
			DemoValueClass("$firstArg-bla")
		}

		val result = myDemoStore.getData(
			"en",
			DemoValueClass("test")
		)

		assertEquals(result, DemoValueClass("en-bla"))
	}

}
