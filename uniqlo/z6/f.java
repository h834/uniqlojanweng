package z6;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TranscoderRegistry.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f38079a = new ArrayList();

    /* compiled from: TranscoderRegistry.java */
    /* loaded from: classes.dex */
    public static final class a<Z, R> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<Z> f38080a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<R> f38081b;

        /* renamed from: c, reason: collision with root package name */
        public final e<Z, R> f38082c;

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull e<Z, R> eVar) {
            this.f38080a = cls;
            this.f38081b = cls2;
            this.f38082c = eVar;
        }
    }

    @NonNull
    public final synchronized ArrayList a(@NonNull Class cls, @NonNull Class cls2) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f38079a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f38080a.isAssignableFrom(cls) && cls2.isAssignableFrom(aVar.f38081b)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}
