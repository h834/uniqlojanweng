package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class ax {

    /* renamed from: a, reason: collision with root package name */
    private static aw f9725a;

    public static synchronized aw a(Context context) {
        aw awVar;
        synchronized (ax.class) {
            if (f9725a == null) {
                u uVar = new u(null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                uVar.a(context);
                f9725a = uVar.b();
            }
            awVar = f9725a;
        }
        return awVar;
    }
}
