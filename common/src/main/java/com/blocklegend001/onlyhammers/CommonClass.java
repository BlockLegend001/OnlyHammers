package com.blocklegend001.onlyhammers;

import com.blocklegend001.onlyhammers.platform.Services;

public class CommonClass {
    public static void init() {
        if (Services.PLATFORM.isModLoaded("onlyhammers")) {
            Constants.LOG.info("OnlyHammers Loaded!");
        }
    }
}