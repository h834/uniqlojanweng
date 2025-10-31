package androidx.fragment.app;

import android.content.Intent;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements u0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3580b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f3579a = i10;
        this.f3580b = obj;
    }

    @Override // u0.a
    public final void accept(Object obj) {
        int i10 = this.f3579a;
        Object obj2 = this.f3580b;
        switch (i10) {
            case 0:
                ((v) obj2).lambda$init$2((Intent) obj);
                return;
            default:
                h0 h0Var = (h0) obj2;
                h0.g gVar = (h0.g) obj;
                if (h0Var.J()) {
                    boolean z10 = gVar.f14999a;
                    for (Fragment fragment : h0Var.f3420c.f()) {
                    }
                    return;
                }
                return;
        }
    }
}
