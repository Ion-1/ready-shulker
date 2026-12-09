stonecutter active "26.4"

plugins {
    id("me.modmuss50.mod-publish-plugin") version "2.2.1" apply false
}

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
    swaps["mod_version"] = "\"${properties["mod.version"]}\";"
    swaps["minecraft"] = "\"${current.version}\";"
    constants["release"] = properties["mod.id"] != "template"
    targets["fapi"] = properties["deps.fabric_api"]
}
