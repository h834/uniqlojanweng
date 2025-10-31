package qe;

import android.content.BroadcastReceiver;
import android.content.Context;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static s f28433c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f28434a = false;

    /* renamed from: b, reason: collision with root package name */
    public BroadcastReceiver f28435b;

    public static void a(Context context) {
        s sVar = f28433c;
        sVar.f28434a = false;
        if (sVar.f28435b != null) {
            z1.a.a(context).d(f28433c.f28435b);
        }
        f28433c.f28435b = null;
    }
}
