fun main() {
    val request = post {
        url("https://example.com/api")
        header {
            contentType("application/json")
            authorization("Bearer token")
        }
        body("{\"name\": \"John\", \"age\": 30}")
    }
}