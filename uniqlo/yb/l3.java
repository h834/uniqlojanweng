package yb;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class l3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37119a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f37120b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i3 f37121c;

    public /* synthetic */ l3(i3 i3Var, Bundle bundle, int i10) {
        this.f37119a = i10;
        this.f37121c = i3Var;
        this.f37120b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle a10;
        int i10;
        boolean z10;
        int i11 = this.f37119a;
        Bundle bundle = this.f37120b;
        i3 i3Var = this.f37121c;
        switch (i11) {
            case 0:
                i3Var.getClass();
                if (bundle.isEmpty()) {
                    a10 = bundle;
                } else {
                    a10 = i3Var.g().I.a();
                    if (i3Var.e().v(null, b0.f36796g1)) {
                        a10 = new Bundle(a10);
                    }
                    Iterator<String> it = bundle.keySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        l2.m mVar = i3Var.E;
                        if (hasNext) {
                            String next = it.next();
                            Object obj = bundle.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                i3Var.h();
                                if (e6.R(obj)) {
                                    i3Var.h();
                                    e6.M(mVar, null, 27, null, null, 0);
                                }
                                i3Var.zzj().f37409t.c("Invalid default event parameter type. Name, value", next, obj);
                            } else if (e6.o0(next)) {
                                i3Var.zzj().f37409t.b("Invalid default event parameter name. Name", next);
                            } else if (obj == null) {
                                a10.remove(next);
                            } else if (i3Var.h().T("param", next, i3Var.e().l(null, false), obj)) {
                                i3Var.h().B(a10, next, obj);
                            }
                        } else {
                            i3Var.h();
                            if (i3Var.e().h().Y(201500000)) {
                                i10 = 100;
                            } else {
                                i10 = 25;
                            }
                            if (a10.size() <= i10) {
                                z10 = false;
                            } else {
                                Iterator it2 = new TreeSet(a10.keySet()).iterator();
                                int i12 = 0;
                                while (true) {
                                    z10 = true;
                                    if (it2.hasNext()) {
                                        String str = (String) it2.next();
                                        i12++;
                                        if (i12 > i10) {
                                            a10.remove(str);
                                        }
                                    }
                                }
                            }
                            if (z10) {
                                i3Var.h();
                                e6.M(mVar, null, 26, null, null, 0);
                                i3Var.zzj().f37409t.a("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                        }
                    }
                }
                i3Var.g().I.b(a10);
                if (!bundle.isEmpty() || i3Var.e().v(null, b0.f36791e1)) {
                    m4 n10 = i3Var.n();
                    n10.i();
                    n10.p();
                    n10.s(new com.google.android.gms.common.api.internal.s1(3, n10, n10.F(false), a10));
                    return;
                }
                return;
            default:
                i3Var.i();
                i3Var.p();
                com.google.android.gms.common.internal.r.j(bundle);
                String string = bundle.getString("name");
                com.google.android.gms.common.internal.r.f(string);
                if (!((d2) i3Var.f15764b).e()) {
                    i3Var.zzj().f37411w.a("Conditional property not cleared since app measurement is disabled");
                    return;
                }
                z5 z5Var = new z5(string, "", 0L, null);
                try {
                    e6 h = i3Var.h();
                    bundle.getString("app_id");
                    i3Var.n().u(new d(bundle.getString("app_id"), "", z5Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), h.x(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
        }
    }
}
