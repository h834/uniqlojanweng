package r;

import com.uniqlo.sg.catalogue.R;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class k implements androidx.lifecycle.y<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28913a;

    public k(e eVar) {
        this.f28913a = eVar;
    }

    @Override // androidx.lifecycle.y
    public final void b(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f28913a;
            if (eVar.v0()) {
                eVar.x0();
            } else {
                CharSequence t7 = eVar.g0.t();
                if (t7 == null) {
                    t7 = eVar.y(R.string.default_error_msg);
                }
                eVar.y0(13, t7);
                eVar.s0(2);
            }
            eVar.g0.x(false);
        }
    }
}
