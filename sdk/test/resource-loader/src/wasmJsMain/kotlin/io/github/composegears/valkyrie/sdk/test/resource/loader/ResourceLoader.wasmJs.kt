package io.github.composegears.valkyrie.sdk.test.resource.loader

import com.goncalossilva.resources.Resource

actual object ResourceLoader {

    actual fun getResourceText(name: String): String = Resource(name).readText()
}
