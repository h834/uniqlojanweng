package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class n0 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f8768d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f8769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f8770f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(c cVar, int i10, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        this.f8770f = cVar;
        this.f8768d = i10;
        this.f8769e = bundle;
    }

    @Override // com.google.android.gms.common.internal.x0
    public final /* bridge */ /* synthetic */ void a() {
        c cVar = this.f8770f;
        PendingIntent pendingIntent = null;
        int i10 = this.f8768d;
        if (i10 != 0) {
            cVar.zzp(1, null);
            Bundle bundle = this.f8769e;
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable(c.KEY_PENDING_INTENT);
            }
            c(new fb.b(i10, pendingIntent));
            return;
        }
        if (!d()) {
            cVar.zzp(1, null);
            c(new fb.b(8, null));
        }
    }

    public abstract void c(fb.b bVar);

    public abstract boolean d();

    @Override // com.google.android.gms.common.internal.x0
    public final void b() {
    }
}
