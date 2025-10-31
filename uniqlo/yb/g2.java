package yb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class g2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i3 f36950b;

    public /* synthetic */ g2(i3 i3Var, int i10) {
        this.f36949a = i10;
        this.f36950b = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i10 = this.f36949a;
        i3 i3Var = this.f36950b;
        switch (i10) {
            case 0:
                i3Var.K();
                return;
            default:
                h6 h6Var = i3Var.f37018z;
                d2 d2Var = h6Var.f36987a;
                a2 a2Var = d2Var.f36895r;
                d2.d(a2Var);
                a2Var.i();
                if (h6Var.b()) {
                    boolean c10 = h6Var.c();
                    i3 i3Var2 = d2Var.f36900x;
                    i1 i1Var = d2Var.f36893p;
                    if (c10) {
                        d2.c(i1Var);
                        i1Var.G.b(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        d2.b(i3Var2);
                        i3Var2.Q("auto", "_cmpx", bundle);
                    } else {
                        d2.c(i1Var);
                        l1 l1Var = i1Var.G;
                        String a10 = l1Var.a();
                        if (TextUtils.isEmpty(a10)) {
                            w0 w0Var = d2Var.f36894q;
                            d2.d(w0Var);
                            w0Var.f37405p.a("Cache still valid but referrer not found");
                        } else {
                            long a11 = ((i1Var.H.a() / 3600000) - 1) * 3600000;
                            Uri parse = Uri.parse(a10);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String str2 : parse.getQueryParameterNames()) {
                                bundle2.putString(str2, parse.getQueryParameter(str2));
                            }
                            ((Bundle) pair.second).putLong("_cc", a11);
                            Object obj = pair.first;
                            if (obj == null) {
                                str = "app";
                            } else {
                                str = (String) obj;
                            }
                            d2.b(i3Var2);
                            i3Var2.Q(str, "_cmp", (Bundle) pair.second);
                        }
                        l1Var.b(null);
                    }
                    d2.c(i1Var);
                    i1Var.H.b(0L);
                    return;
                }
                return;
        }
    }
}
