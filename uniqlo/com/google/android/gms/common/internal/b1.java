package com.google.android.gms.common.internal;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b1 extends n0 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f8679g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c cVar, int i10) {
        super(cVar, i10, null);
        this.f8679g = cVar;
    }

    @Override // com.google.android.gms.common.internal.n0
    public final void c(fb.b bVar) {
        c cVar = this.f8679g;
        if (cVar.enableLocalFallback() && c.zzo(cVar)) {
            c.zzk(cVar, 16);
        } else {
            cVar.zzc.a(bVar);
            cVar.onConnectionFailed(bVar);
        }
    }

    @Override // com.google.android.gms.common.internal.n0
    public final boolean d() {
        this.f8679g.zzc.a(fb.b.f13667e);
        return true;
    }
}
