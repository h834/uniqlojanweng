package androidx.fragment.app;

import android.content.res.Configuration;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements u0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3554b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f3553a = i10;
        this.f3554b = obj;
    }

    @Override // u0.a
    public final void accept(Object obj) {
        int i10 = this.f3553a;
        Object obj2 = this.f3554b;
        switch (i10) {
            case 0:
                ((v) obj2).lambda$init$1((Configuration) obj);
                return;
            default:
                h0 h0Var = (h0) obj2;
                Integer num = (Integer) obj;
                if (h0Var.J() && num.intValue() == 80) {
                    for (Fragment fragment : h0Var.f3420c.f()) {
                        if (fragment != null) {
                            fragment.onLowMemory();
                        }
                    }
                    return;
                }
                return;
        }
    }
}
