package com.golnegari.footballplayer.data.remote.configs

public object MockFitConfig {
    @JvmField
    public val REQUEST_TO_JSON: Map<String, String> = mapOf(
        "[GET] players?page=1" to "players_page1.json",
        "[GET] players?page=2" to "players_page2.json",
        "[GET] players?page=3" to "players_page3.json",
        "[GET] players?page=4" to "players_page4.json",
    )
}