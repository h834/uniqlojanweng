package yb;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class u3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37329a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f37330b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37331c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f37334f;

    public /* synthetic */ u3(h1 h1Var, Object obj, Object obj2, Object obj3, long j10, int i10) {
        this.f37329a = i10;
        this.f37331c = obj;
        this.f37332d = obj2;
        this.f37333e = obj3;
        this.f37330b = j10;
        this.f37334f = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37329a;
        Object obj = this.f37332d;
        Object obj2 = this.f37331c;
        h1 h1Var = this.f37334f;
        switch (i10) {
            case 0:
                ((i3) h1Var).z((String) obj2, (String) obj, this.f37333e, this.f37330b);
                return;
            default:
                j4 j4Var = (j4) h1Var;
                Bundle bundle = (Bundle) obj2;
                k4 k4Var = (k4) obj;
                k4 k4Var2 = (k4) this.f37333e;
                long j10 = this.f37330b;
                if (bundle != null) {
                    bundle.remove("screen_name");
                    bundle.remove("screen_class");
                }
                j4Var.w(k4Var, k4Var2, j10, true, j4Var.h().s("screen_view", bundle, null, false));
                return;
        }
    }
}
