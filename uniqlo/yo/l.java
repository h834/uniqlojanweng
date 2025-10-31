package yo;

import android.content.Intent;
import bo.a;

/* compiled from: StoreListFragment.kt */
/* loaded from: classes2.dex */
public final class l implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f37717a;

    public l(j jVar) {
        this.f37717a = jVar;
    }

    @Override // bo.a.b
    public final void a() {
        this.f37717a.q0(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    @Override // bo.a.b
    public final void b() {
    }

    @Override // bo.a.b
    public final void onDismiss() {
    }
}
