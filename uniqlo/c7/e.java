package c7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k6.i;

/* compiled from: ResourceDecoderRegistry.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7215a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7216b = new HashMap();

    /* compiled from: ResourceDecoderRegistry.java */
    /* loaded from: classes.dex */
    public static class a<T, R> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<T> f7217a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<R> f7218b;

        /* renamed from: c, reason: collision with root package name */
        public final i<T, R> f7219c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, i<T, R> iVar) {
            this.f7217a = cls;
            this.f7218b = cls2;
            this.f7219c = iVar;
        }
    }

    @NonNull
    public final synchronized List<a<?, ?>> a(@NonNull String str) {
        List<a<?, ?>> list;
        if (!this.f7215a.contains(str)) {
            this.f7215a.add(str);
        }
        list = (List) this.f7216b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f7216b.put(str, list);
        }
        return list;
    }

    @NonNull
    public final synchronized ArrayList b(@NonNull Class cls, @NonNull Class cls2) {
        ArrayList arrayList;
        boolean z10;
        arrayList = new ArrayList();
        Iterator it = this.f7215a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f7216b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.f7217a.isAssignableFrom(cls) && cls2.isAssignableFrom(aVar.f7218b)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && !arrayList.contains(aVar.f7218b)) {
                        arrayList.add(aVar.f7218b);
                    }
                }
            }
        }
        return arrayList;
    }
}
