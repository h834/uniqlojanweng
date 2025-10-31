package fo;

import android.content.Intent;
import bo.a;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class h1 implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14090a;

    public h1(t0 t0Var) {
        this.f14090a = t0Var;
    }

    @Override // bo.a.b
    public final void a() {
        this.f14090a.r0(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 101, null);
    }

    @Override // bo.a.b
    public final void b() {
    }

    @Override // bo.a.b
    public final void onDismiss() {
    }
}
