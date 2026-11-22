/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.glyph;

import android.app.Application;

import co.aospa.glyph.Constants.Constants;

public class GlyphApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        // The services, tiles and settings all read Constants.CONTEXT. Set it on every
        // process start, the boot receiver only runs once per boot.
        Constants.CONTEXT = getApplicationContext();
    }
}
