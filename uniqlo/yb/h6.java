package yb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class h6 {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f36987a;

    public h6(d2 d2Var) {
        this.f36987a = d2Var;
    }

    public final void a(String str, Bundle bundle) {
        String uri;
        d2 d2Var = this.f36987a;
        a2 a2Var = d2Var.f36895r;
        d2.d(a2Var);
        a2Var.i();
        if (!d2Var.e()) {
            if (bundle.isEmpty()) {
                uri = null;
            } else {
                if (str == null || str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str2 : bundle.keySet()) {
                    builder.appendQueryParameter(str2, bundle.getString(str2));
                }
                uri = builder.build().toString();
            }
            if (!TextUtils.isEmpty(uri)) {
                i1 i1Var = d2Var.f36893p;
                d2.c(i1Var);
                i1Var.G.b(uri);
                d2.c(i1Var);
                d2Var.f36898v.getClass();
                i1Var.H.b(System.currentTimeMillis());
            }
        }
    }

    public final boolean b() {
        i1 i1Var = this.f36987a.f36893p;
        d2.c(i1Var);
        if (i1Var.H.a() > 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (!b()) {
            return false;
        }
        d2 d2Var = this.f36987a;
        d2Var.f36898v.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        i1 i1Var = d2Var.f36893p;
        d2.c(i1Var);
        if (currentTimeMillis - i1Var.H.a() <= d2Var.f36892i.q(null, b0.V)) {
            return false;
        }
        return true;
    }
}
