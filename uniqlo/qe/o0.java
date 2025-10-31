package qe;

import android.content.Context;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final o0 f28415b = new o0();

    /* renamed from: a, reason: collision with root package name */
    public final a0 f28416a;

    public o0() {
        a0 a0Var = a0.f28330d;
        if (s.f28433c == null) {
            s.f28433c = new s();
        }
        this.f28416a = a0Var;
    }

    public final void a(Context context) {
        a0 a0Var = this.f28416a;
        a0Var.getClass();
        com.google.android.gms.common.internal.r.j(context);
        a0.b(context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        a0Var.f28332b = 0L;
    }
}
