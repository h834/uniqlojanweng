package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class z {

    /* renamed from: a, reason: collision with root package name */
    private static s f9809a;

    public static synchronized s a(Context context) {
        s sVar;
        synchronized (z.class) {
            if (f9809a == null) {
                q qVar = new q(null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                qVar.a(context);
                f9809a = qVar.b();
            }
            sVar = f9809a;
        }
        return sVar;
    }
}
