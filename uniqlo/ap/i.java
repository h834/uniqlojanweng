package ap;

import android.content.Intent;
import bo.a;

/* compiled from: StoreSelectionFragment.kt */
/* loaded from: classes2.dex */
public final class i implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f6205a;

    public i(g gVar) {
        this.f6205a = gVar;
    }

    @Override // bo.a.b
    public final void a() {
        this.f6205a.q0(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    @Override // bo.a.b
    public final void b() {
    }

    @Override // bo.a.b
    public final void onDismiss() {
    }
}
