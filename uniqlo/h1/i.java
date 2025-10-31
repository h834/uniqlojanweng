package h1;

import androidx.annotation.NonNull;
import h1.c;
import h1.r;

/* compiled from: ListChangeRegistry.java */
/* loaded from: classes.dex */
public final class i extends c<r.a, r, b> {

    /* renamed from: f, reason: collision with root package name */
    public static final u0.f<b> f15063f = new u0.f<>(10);

    /* renamed from: i, reason: collision with root package name */
    public static final a f15064i = new a();

    /* compiled from: ListChangeRegistry.java */
    /* loaded from: classes.dex */
    public class a extends c.a<r.a, r, b> {
        @Override // h1.c.a
        public final void a(int i10, Object obj, Object obj2, Object obj3) {
            r.a aVar = (r.a) obj;
            r rVar = (r) obj2;
            b bVar = (b) obj3;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            aVar.a(rVar);
                            return;
                        } else {
                            int i11 = bVar.f15065a;
                            aVar.h(rVar);
                            return;
                        }
                    }
                    int i12 = bVar.f15065a;
                    aVar.g(rVar);
                    return;
                }
                int i13 = bVar.f15065a;
                aVar.f(rVar);
                return;
            }
            int i14 = bVar.f15065a;
            aVar.e(rVar);
        }
    }

    /* compiled from: ListChangeRegistry.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f15065a;
    }

    public i() {
        super(f15064i);
    }

    public static b j(int i10, int i11) {
        b b9 = f15063f.b();
        if (b9 == null) {
            b9 = new b();
        }
        b9.f15065a = i10;
        b9.getClass();
        b9.getClass();
        return b9;
    }

    @Override // h1.c
    public final /* bridge */ /* synthetic */ void d(int i10, @NonNull Object obj, Object obj2) {
        throw null;
    }

    public final synchronized void k(@NonNull r rVar, int i10, b bVar) {
        super.d(i10, rVar, bVar);
        f15063f.a(bVar);
    }
}
