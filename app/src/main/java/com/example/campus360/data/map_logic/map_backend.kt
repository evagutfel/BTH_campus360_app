package com.example.campus360.data.map_logic
//map logic outline
//needs to interact with a bunch of different co-ordinates and know how to navigate around them all
//needs some test data, how should this data be stored [step 1]
//for the sake of local testing
import java.sql.DriverManager
import java.sql.Connection
import java.sql.ResultSet
import java.sql.Statement



//test table querying


//[step 2]navigation algorithm
//[step 3] add POI and all icons
//[step 4]add iconography to link to each POI



class map_backend {
    fun run(){
    val url = "jdbc:sqlite:C:/Users/cejm3/Documents/MappingBTH.gpkg"
    val connection = DriverManager.getConnection(url)

    val stmt =connection.createStatement()
    val rs:ResultSet = stmt.executeQuery("SELECT * FROM room LIMIT 10")
    while (rs.next()) {
        println(rs.getString("roomType"))
    }
}}

fun main(){
    val obj = map_backend()
    obj.run()
}