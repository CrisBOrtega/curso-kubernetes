package org.aguzman.springcloud.mscv.cursos

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@EnableFeignClients
@SpringBootApplication
class MscvCursosApplication

fun main(args: Array<String>) {
	runApplication<MscvCursosApplication>(*args)
}
