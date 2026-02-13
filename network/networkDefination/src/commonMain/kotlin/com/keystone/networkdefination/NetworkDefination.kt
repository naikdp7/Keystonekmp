import com.keystone.networkdefination.NetworkResponse

interface NetworkDefinition {

    suspend fun get(
        path: String,
        query: Map<String, String> = emptyMap(),
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse

    suspend fun post(
        path: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse

    suspend fun put(
        path: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse

    suspend fun patch(
        path: String,
        body: Any? = null,
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse

    suspend fun delete(
        path: String,
        headers: Map<String, String> = emptyMap()
    ): NetworkResponse
}