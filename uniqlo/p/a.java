package p;

import androidx.annotation.NonNull;
import java.util.HashMap;
import p.b;

/* compiled from: FastSafeIterableMap.java */
/* loaded from: classes.dex */
public final class a<K, V> extends b<K, V> {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap<K, b.c<K, V>> f26937e = new HashMap<>();

    @Override // p.b
    public final b.c<K, V> a(K k10) {
        return this.f26937e.get(k10);
    }

    @Override // p.b
    public final V h(@NonNull K k10, @NonNull V v4) {
        b.c<K, V> a10 = a(k10);
        if (a10 != null) {
            return a10.f26943b;
        }
        HashMap<K, b.c<K, V>> hashMap = this.f26937e;
        b.c<K, V> cVar = new b.c<>(k10, v4);
        this.f26941d++;
        b.c<K, V> cVar2 = this.f26939b;
        if (cVar2 == null) {
            this.f26938a = cVar;
            this.f26939b = cVar;
        } else {
            cVar2.f26944c = cVar;
            cVar.f26945d = cVar2;
            this.f26939b = cVar;
        }
        hashMap.put(k10, cVar);
        return null;
    }

    @Override // p.b
    public final V i(@NonNull K k10) {
        V v4 = (V) super.i(k10);
        this.f26937e.remove(k10);
        return v4;
    }
}
