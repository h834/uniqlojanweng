package dm;

import em.e;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c implements yq.j, lh.m, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final c f12017a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final c f12018b = new c();

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[LOOP:1: B:9:0x002e->B:21:?, LOOP_END, SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        boolean z10;
        em.e it = (em.e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getClass();
        ArrayList arrayList = new ArrayList();
        List<e.a> list = it.f13293d;
        if (list != null) {
            for (e.a aVar : list) {
                try {
                } catch (NoSuchElementException e10) {
                    e10.printStackTrace();
                }
                for (Object obj2 : it.f13290a) {
                    Integer b9 = aVar.b();
                    int i10 = ((e.c) obj2).f13309e;
                    if (b9 != null && b9.intValue() == i10) {
                        z10 = true;
                        if (!z10) {
                            arrayList.add((e.c) obj2);
                        }
                    }
                    z10 = false;
                    if (!z10) {
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        return new em.e(arrayList, it.f13291b, it.f13292c, list);
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return !((Boolean) obj).booleanValue();
    }

    @Override // lh.m
    public Object w() {
        return new ConcurrentHashMap();
    }
}
