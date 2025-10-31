package com.google.android.gms.internal.measurement;

import ag.x;
import android.content.Context;
import android.net.Uri;
import w.b;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzhk {
    private static final b<String, Uri> zza = new b<>();

    public static synchronized Uri zza(String str) {
        Uri orDefault;
        synchronized (zzhk.class) {
            b<String, Uri> bVar = zza;
            orDefault = bVar.getOrDefault(str, null);
            if (orDefault == null) {
                orDefault = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
                bVar.put(str, orDefault);
            }
        }
        return orDefault;
    }

    public static String zza(Context context, String str) {
        if (!str.contains("#")) {
            return x.h(str, "#", context.getPackageName());
        }
        throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
    }

    public static boolean zza(String str, String str2) {
        if (str.equals("eng") || str.equals("userdebug")) {
            return str2.contains("dev-keys") || str2.contains("test-keys");
        }
        return false;
    }
}
