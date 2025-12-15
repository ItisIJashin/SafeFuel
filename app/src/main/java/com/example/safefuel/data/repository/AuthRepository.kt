package com.example.safefuel.data.repository

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AuthRepository(private val context: Context) {

    private val sharedPref = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    private val keyUsers = "users_list"

    private val keyLoggedInUsername = "logged_in_username"
    private val keyLoggedInEmail = "logged_in_email"

    fun saveUser(username: String, email: String, password: String) {
        val jsonArray = JSONArray(sharedPref.getString(keyUsers, "[]"))

        val newUser = JSONObject()
        newUser.put("username", username)
        newUser.put("email", email)
        newUser.put("password", password)

        jsonArray.put(newUser)
        sharedPref.edit().putString(keyUsers, jsonArray.toString()).apply()
    }

    fun userExists(loginInput: String): Boolean {
        val jsonArray = JSONArray(sharedPref.getString(keyUsers, "[]"))

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            if (loginInput == obj.getString("username") ||
                loginInput == obj.getString("email")
            ) {
                return true
            }
        }
        return false
    }

    fun login(loginInput: String, passwordInput: String): Boolean {
        val jsonArray = JSONArray(sharedPref.getString(keyUsers, "[]"))

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val username = obj.getString("username")
            val email = obj.getString("email")
            val password = obj.getString("password")

            android.util.Log.d(
                "AuthRepository",
                "Checking: $loginInput / $passwordInput vs $username / $email / $password"
            )

            if ((loginInput == username || loginInput == email) &&
                passwordInput == password
            ) {

                saveLoggedInUser(username, email)
                return true
            }
        }
        return false
    }

    fun updatePassword(loginInput: String, newPassword: String): Boolean {
        val jsonArray = JSONArray(sharedPref.getString(keyUsers, "[]"))
        var found = false
        val newArray = JSONArray()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val username = obj.getString("username")
            val email = obj.getString("email")
            val password = obj.getString("password")

            val newObj = JSONObject()
            newObj.put("username", username)
            newObj.put("email", email)
            newObj.put(
                "password",
                if (loginInput.trim() == username || loginInput.trim() == email) {
                    found = true
                    newPassword.trim()
                } else password
            )

            newArray.put(newObj)
        }

        if (found) {
            sharedPref.edit().putString(keyUsers, newArray.toString()).commit()
        }

        return found
    }

    fun saveLoggedInUser(username: String, email: String) {
        sharedPref.edit()
            .putString(keyLoggedInUsername, username)
            .putString(keyLoggedInEmail, email)
            .apply()
    }

    fun getSavedUsername(): String? {
        return sharedPref.getString(keyLoggedInUsername, null)
    }

    fun getSavedEmail(): String? {
        return sharedPref.getString(keyLoggedInEmail, null)
    }


    private val notificationPrefs =
        context.getSharedPreferences("notifications_prefs", Context.MODE_PRIVATE)
    private val keyNotifications = "notifications_list"

    fun saveNotification(title: String, message: String, timestamp: Long = System.currentTimeMillis()) {
        val jsonArray = JSONArray(notificationPrefs.getString(keyNotifications, "[]"))

        val newNotification = JSONObject()
        newNotification.put("title", title)
        newNotification.put("message", message)
        newNotification.put("timestamp", timestamp)

        jsonArray.put(newNotification)
        notificationPrefs.edit().putString(keyNotifications, jsonArray.toString()).apply()
    }

    fun getNotifications(): List<Map<String, Any>> {
        val jsonArray = JSONArray(notificationPrefs.getString(keyNotifications, "[]"))
        val list = mutableListOf<Map<String, Any>>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val item = mapOf(
                "title" to obj.getString("title"),
                "message" to obj.getString("message"),
                "timestamp" to obj.getLong("timestamp")
            )
            list.add(item)
        }
        return list
    }


    private val historyPrefs =
        context.getSharedPreferences("history_prefs", Context.MODE_PRIVATE)
    private val keyHistory = "history_list"

    fun saveHistory(day: Int, duration: String, usage: Double) {
        val jsonArray = JSONArray(historyPrefs.getString(keyHistory, "[]"))

        val newHistory = JSONObject()
        newHistory.put("day", day)
        newHistory.put("duration", duration)
        newHistory.put("usage", usage)

        jsonArray.put(newHistory)
        historyPrefs.edit().putString(keyHistory, jsonArray.toString()).apply()
    }

    fun getHistory(): List<Map<String, Any>> {
        val jsonArray = JSONArray(historyPrefs.getString(keyHistory, "[]"))
        val list = mutableListOf<Map<String, Any>>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val item = mapOf(
                "day" to obj.getInt("day"),
                "duration" to obj.getString("duration"),
                "usage" to obj.getDouble("usage")
            )
            list.add(item)
        }
        return list
    }


    private val usagePrefs =
        context.getSharedPreferences("usage_prefs", Context.MODE_PRIVATE)
    private val keyUsage = "usage_list"

    fun saveUsage(day: Int, usage: Double) {
        val jsonArray = JSONArray(usagePrefs.getString(keyUsage, "[]"))

        val newUsage = JSONObject()
        newUsage.put("day", day)
        newUsage.put("usage", usage)

        jsonArray.put(newUsage)
        usagePrefs.edit().putString(keyUsage, jsonArray.toString()).apply()
    }

    fun getUsage(): List<Map<String, Any>> {
        val jsonArray = JSONArray(usagePrefs.getString(keyUsage, "[]"))
        val list = mutableListOf<Map<String, Any>>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val item = mapOf(
                "day" to obj.getInt("day"),
                "usage" to obj.getDouble("usage")
            )
            list.add(item)
        }
        return list
    }


    private val devicesPrefs =
        context.getSharedPreferences("devices_prefs", Context.MODE_PRIVATE)
    private val keyDevices = "devices_list"

    fun saveDevice(deviceId: String, name: String) {
        val jsonArray = JSONArray(devicesPrefs.getString(keyDevices, "[]"))

        val newDevice = JSONObject()
        newDevice.put("id", deviceId)
        newDevice.put("name", name)

        jsonArray.put(newDevice)
        devicesPrefs.edit().putString(keyDevices, jsonArray.toString()).apply()
    }

    fun getDevices(): List<Map<String, String>> {
        val jsonArray = JSONArray(devicesPrefs.getString(keyDevices, "[]"))
        val list = mutableListOf<Map<String, String>>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val item = mapOf(
                "id" to obj.getString("id"),
                "name" to obj.getString("name")
            )
            list.add(item)
        }
        return list
    }


    private val sensorPrefs =
        context.getSharedPreferences("sensor_prefs", Context.MODE_PRIVATE)
    private val keySensorData = "sensor_data"

    fun saveSensorData(fuelType: String, location: String, volume: String) {
        val obj = JSONObject()
        obj.put("fuelType", fuelType)
        obj.put("location", location)
        obj.put("volume", volume)
        sensorPrefs.edit().putString(keySensorData, obj.toString()).apply()
    }

    fun getSensorData(): Map<String, String?> {
        val jsonString = sensorPrefs.getString(keySensorData, null) ?: return emptyMap()
        val obj = JSONObject(jsonString)
        return mapOf(
            "fuelType" to obj.optString("fuelType", "LPG"),
            "location" to obj.optString("location", ""),
            "volume" to obj.optString("volume", "")
        )
    }

    fun clearSensorData() {
        sensorPrefs.edit().remove(keySensorData).apply()
    }
}
