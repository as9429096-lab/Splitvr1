package com.splitvr.app;

import android.content.Context;
import android.content.ContextWrapper;

/**
 * Makes the Shizuku helper (which runs as the "shell" user) introduce itself to Android
 * as the shell app. Android checks that the package name matches the calling user.
 *
 * Written in Java on purpose: the methods below override Android methods that are hidden in
 * the public SDK, and Java lets us do that without the "@Override" marker.
 */
public class ShellContext extends ContextWrapper {
    private static final String PACKAGE = "com.android.shell";

    public ShellContext(Context base) {
        super(base);
    }

    public String getPackageName() {
        return PACKAGE;
    }

    public String getOpPackageName() {
        return PACKAGE;
    }

    public Context getApplicationContext() {
        return this;
    }
}
