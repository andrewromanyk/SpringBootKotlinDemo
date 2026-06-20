// MessageRepository.kt
package ua.romanyk.springbootkotlindemo

import org.springframework.data.repository.CrudRepository

interface MessageRepository : CrudRepository<Message, String>

