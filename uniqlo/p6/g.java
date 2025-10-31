package p6;

import androidx.annotation.NonNull;
import n6.m;
import n6.v;
import p6.h;

/* compiled from: LruResourceCache.java */
/* loaded from: classes.dex */
public final class g extends h7.g<k6.e, v<?>> implements h {

    /* renamed from: d, reason: collision with root package name */
    public h.a f27127d;

    public g(long j10) {
        super(j10);
    }

    @Override // h7.g
    public final int a(v<?> vVar) {
        v<?> vVar2 = vVar;
        if (vVar2 == null) {
            return 1;
        }
        return vVar2.c();
    }

    @Override // h7.g
    public final void b(@NonNull k6.e eVar, v<?> vVar) {
        v<?> vVar2 = vVar;
        h.a aVar = this.f27127d;
        if (aVar != null && vVar2 != null) {
            ((m) aVar).f24189e.a(vVar2, true);
        }
    }
}
