package c7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import k6.j;

/* compiled from: ResourceEncoderRegistry.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7220a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<T> f7221a;

        /* renamed from: b, reason: collision with root package name */
        public final j<T> f7222b;

        public a(@NonNull Class<T> cls, @NonNull j<T> jVar) {
            this.f7221a = cls;
            this.f7222b = jVar;
        }
    }

    public final synchronized <Z> j<Z> a(@NonNull Class<Z> cls) {
        int size = this.f7220a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f7220a.get(i10);
            if (aVar.f7221a.isAssignableFrom(cls)) {
                return (j<Z>) aVar.f7222b;
            }
        }
        return null;
    }
}
