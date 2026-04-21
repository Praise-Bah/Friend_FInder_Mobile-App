package com.friendradar.app.ble

import java.util.UUID

object BleConstants {
    val SERVICE_UUID: UUID = UUID.fromString("0000FD00-0000-1000-8000-00805F9B34FB")

    const val MAX_PAYLOAD_BYTES = 20
}
