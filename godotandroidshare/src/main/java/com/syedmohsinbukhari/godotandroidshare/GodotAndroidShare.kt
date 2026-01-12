package com.syedmohsinbukhari.godotandroidshare

import android.content.Intent
import org.godotengine.godot.Godot
import org.godotengine.godot.plugin.GodotPlugin
import org.godotengine.godot.plugin.UsedByGodot

class GodotAndroidShare(godot: Godot) : GodotPlugin(godot) {

    // The name Godot uses to register the singleton
    override fun getPluginName() = "GodotAndroidShare"

    @UsedByGodot
    fun share_text(text: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }

        // 'activity' is a property provided by the GodotPlugin base class
        val chooser = Intent.createChooser(intent, "Share via")
        activity?.startActivity(chooser)
    }
}