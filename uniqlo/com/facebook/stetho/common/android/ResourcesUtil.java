package com.facebook.stetho.common.android;

import a0.a;
import ag.x;
import android.content.res.Resources;
import com.facebook.stetho.common.LogUtil;

/* loaded from: classes.dex */
public class ResourcesUtil {
    private ResourcesUtil() {
    }

    private static String getFallbackIdString(int i10) {
        return "#" + Integer.toHexString(i10);
    }

    public static String getIdString(Resources resources, int i10) {
        String str;
        String str2;
        if (resources == null) {
            return getFallbackIdString(i10);
        }
        if (getResourcePackageId(i10) != 127) {
            str = resources.getResourcePackageName(i10);
            str2 = ":";
        } else {
            str = "";
            str2 = "";
        }
        String resourceTypeName = resources.getResourceTypeName(i10);
        String resourceEntryName = resources.getResourceEntryName(i10);
        StringBuilder sb2 = new StringBuilder(resourceEntryName.length() + resourceTypeName.length() + str2.length() + str.length() + 1 + 1);
        x.m(sb2, "@", str, str2, resourceTypeName);
        return a.n(sb2, "/", resourceEntryName);
    }

    public static String getIdStringQuietly(Object obj, Resources resources, int i10) {
        try {
            return getIdString(resources, i10);
        } catch (Resources.NotFoundException unused) {
            String fallbackIdString = getFallbackIdString(i10);
            LogUtil.w("Unknown identifier encountered on " + obj + ": " + fallbackIdString);
            return fallbackIdString;
        }
    }

    private static int getResourcePackageId(int i10) {
        return (i10 >>> 24) & 255;
    }
}
