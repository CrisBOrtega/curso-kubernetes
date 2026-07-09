package org.aguzman.springcloud.mscv.usuarios

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@EnableFeignClients
@SpringBootApplication
class MscvUsuariosApplication

fun main(args: Array<String>) {
	runApplication<MscvUsuariosApplication>(*args)
}
