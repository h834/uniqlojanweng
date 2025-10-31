package yb;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f37395a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37396b;

    /* renamed from: c, reason: collision with root package name */
    public final String f37397c;

    /* renamed from: d, reason: collision with root package name */
    public final long f37398d;

    /* renamed from: e, reason: collision with root package name */
    public final long f37399e;

    /* renamed from: f, reason: collision with root package name */
    public final y f37400f;

    public w(d2 d2Var, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        y yVar;
        com.google.android.gms.common.internal.r.f(str2);
        com.google.android.gms.common.internal.r.f(str3);
        this.f37395a = str2;
        this.f37396b = str3;
        this.f37397c = TextUtils.isEmpty(str) ? null : str;
        this.f37398d = j10;
        this.f37399e = j11;
        if (j11 != 0 && j11 > j10) {
            w0 w0Var = d2Var.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.b("Event created with reverse previous/current timestamps. appId", w0.o(str2));
        }
        if (!bundle.isEmpty()) {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    w0 w0Var2 = d2Var.f36894q;
                    d2.d(w0Var2);
                    w0Var2.f37404i.a("Param name can't be null");
                    it.remove();
                } else {
                    e6 e6Var = d2Var.f36897t;
                    d2.c(e6Var);
                    Object b02 = e6Var.b0(bundle2.get(next), next);
                    if (b02 == null) {
                        w0 w0Var3 = d2Var.f36894q;
                        d2.d(w0Var3);
                        w0Var3.f37407r.b("Param value can't be null", d2Var.u.f(next));
                        it.remove();
                    } else {
                        e6 e6Var2 = d2Var.f36897t;
                        d2.c(e6Var2);
                        e6Var2.B(bundle2, next, b02);
                    }
                }
            }
            yVar = new y(bundle2);
        } else {
            yVar = new y(new Bundle());
        }
        this.f37400f = yVar;
    }

    public final w a(d2 d2Var, long j10) {
        return new w(d2Var, this.f37397c, this.f37395a, this.f37396b, this.f37398d, j10, this.f37400f);
    }

    public final String toString() {
        return "Event{appId='" + this.f37395a + "', name='" + this.f37396b + "', params=" + String.valueOf(this.f37400f) + "}";
    }

    public w(d2 d2Var, String str, String str2, String str3, long j10, long j11, y yVar) {
        com.google.android.gms.common.internal.r.f(str2);
        com.google.android.gms.common.internal.r.f(str3);
        com.google.android.gms.common.internal.r.j(yVar);
        this.f37395a = str2;
        this.f37396b = str3;
        this.f37397c = TextUtils.isEmpty(str) ? null : str;
        this.f37398d = j10;
        this.f37399e = j11;
        if (j11 != 0 && j11 > j10) {
            w0 w0Var = d2Var.f36894q;
            d2.d(w0Var);
            w0Var.f37407r.c("Event created with reverse previous/current timestamps. appId, name", w0.o(str2), w0.o(str3));
        }
        this.f37400f = yVar;
    }
}
