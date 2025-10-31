package jh;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: Gson.java */
/* loaded from: classes2.dex */
public final class g extends w<AtomicLongArray> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f18037a;

    public g(w wVar) {
        this.f18037a = wVar;
    }

    @Override // jh.w
    public final AtomicLongArray a(ph.a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.s0()) {
            arrayList.add(Long.valueOf(((Number) this.f18037a.a(aVar)).longValue()));
        }
        aVar.d0();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
        }
        return atomicLongArray;
    }

    @Override // jh.w
    public final void b(ph.c cVar, AtomicLongArray atomicLongArray) {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        cVar.h();
        int length = atomicLongArray2.length();
        for (int i10 = 0; i10 < length; i10++) {
            this.f18037a.b(cVar, Long.valueOf(atomicLongArray2.get(i10)));
        }
        cVar.d0();
    }
}
