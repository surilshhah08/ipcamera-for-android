package com.suril.ipcamera

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun appVersionName_isStableForInitialRelease() {
        assertEquals("1.0.0", AppVersion.name)
    }
}
