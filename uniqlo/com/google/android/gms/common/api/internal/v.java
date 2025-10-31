package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class v implements e.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f8650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f8651b;

    public v(x xVar, c cVar) {
        this.f8651b = xVar;
        this.f8650a = cVar;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        this.f8651b.f8658a.remove(this.f8650a);
    }
}
