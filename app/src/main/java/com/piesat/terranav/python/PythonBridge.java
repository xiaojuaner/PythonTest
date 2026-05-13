package com.piesat.terranav.python;

import android.content.Context;

import com.chaquo.python.PyObject;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

public final class PythonBridge {
    private static final String MODULE_NAME = "add";

    private PythonBridge() {
    }

    public static String test(Context context) {
        if (!Python.isStarted()) {
            Python.start(new AndroidPlatform(context.getApplicationContext()));
        }

        PyObject module = Python.getInstance().getModule(MODULE_NAME);
        return module.callAttr("add", 10, 20).toString();
    }
}
