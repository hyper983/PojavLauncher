package com.peakcraft.launcher.fragments;

import com.peakcraft.launcher.modloaders.FabriclikeUtils;
import com.peakcraft.launcher.modloaders.ModloaderListenerProxy;

public class FabricInstallFragment extends FabriclikeInstallFragment {

    public static final String TAG = "FabricInstallFragment";

    public FabricInstallFragment() {
        super(FabriclikeUtils.FABRIC_UTILS, TAG);
    }
}
