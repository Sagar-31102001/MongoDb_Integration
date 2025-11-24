package com.example.routes

import com.example.models.UpdateUserRequest
import com.example.models.User
import com.example.service.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.*

fun Route.userRoutes(userService: UserService){
    route("/users") {

        // Create
        post {
            val user = call.receive<User>()
            val success = userService.createUser(user)

            if (success) call.respond(HttpStatusCode.Created, user)
            else call.respond(HttpStatusCode.InternalServerError)
        }

        // Read all
        get {
            call.respond(userService.getAllUsers())
        }

        // Read Specific User
        get("/{id}"){
            val id = call.parameters["id"]!!
            val user = userService.getUserById(id);
            if (user != null) call.respond(user)
            else call.respond(HttpStatusCode.NotFound)
        }

        // Update The Users
        put("/{id}") {
            val id = call.parameters["id"]!!
            val request = call.receive<UpdateUserRequest>()

            val existing = userService.getUserById(id);
            if (existing == null) {
                call.respond(HttpStatusCode.NotFound)
                return@put
            }
            val updatedUser = existing.copy(
                name = request.name,
                age = request.age,
                city = request.city
            )

            if(userService.updateUser(id,updatedUser)){
                call.respond(HttpStatusCode.OK,updatedUser);
            }else{
                call.respond(HttpStatusCode.BadRequest,"Something Went Wrong")
            }
        }

        // Delete
        delete("/{id}") {
            val id = call.parameters["id"]!!
            val success = userService.removeUser(id)

            if (success) call.respond(HttpStatusCode.NoContent)
            else call.respond(HttpStatusCode.NotFound)
        }

    }
}
