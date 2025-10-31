package r6;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import i7.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import r6.o;

/* compiled from: MultiModelLoaderFactory.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final c f29095e = new c();

    /* renamed from: f, reason: collision with root package name */
    public static final a f29096f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f29097a;

    /* renamed from: b, reason: collision with root package name */
    public final c f29098b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f29099c;

    /* renamed from: d, reason: collision with root package name */
    public final u0.d<List<Throwable>> f29100d;

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class a implements o<Object, Object> {
        @Override // r6.o
        public final o.a<Object> a(@NonNull Object obj, int i10, int i11, @NonNull k6.g gVar) {
            return null;
        }

        @Override // r6.o
        public final boolean b(@NonNull Object obj) {
            return false;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class b<Model, Data> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<Model> f29101a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<Data> f29102b;

        /* renamed from: c, reason: collision with root package name */
        public final p<? extends Model, ? extends Data> f29103c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
            this.f29101a = cls;
            this.f29102b = cls2;
            this.f29103c = pVar;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class c {
    }

    public s(@NonNull a.c cVar) {
        c cVar2 = f29095e;
        this.f29097a = new ArrayList();
        this.f29099c = new HashSet();
        this.f29100d = cVar;
        this.f29098b = cVar2;
    }

    @NonNull
    public final synchronized ArrayList a(@NonNull Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f29097a.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!this.f29099c.contains(bVar) && bVar.f29101a.isAssignableFrom(cls)) {
                    this.f29099c.add(bVar);
                    o b9 = bVar.f29103c.b(this);
                    h7.j.b(b9);
                    arrayList.add(b9);
                    this.f29099c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f29099c.clear();
            throw th2;
        }
        return arrayList;
    }

    @NonNull
    public final synchronized <Model, Data> o<Model, Data> b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f29097a.iterator();
            boolean z10 = false;
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                b<?, ?> bVar = (b) it.next();
                if (this.f29099c.contains(bVar)) {
                    z10 = true;
                } else {
                    if (!bVar.f29101a.isAssignableFrom(cls) || !bVar.f29102b.isAssignableFrom(cls2)) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f29099c.add(bVar);
                        arrayList.add(c(bVar));
                        this.f29099c.remove(bVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f29098b;
                u0.d<List<Throwable>> dVar = this.f29100d;
                cVar.getClass();
                return new r(arrayList, dVar);
            }
            if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            }
            if (z10) {
                return f29096f;
            }
            throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
        } catch (Throwable th2) {
            this.f29099c.clear();
            throw th2;
        }
    }

    @NonNull
    public final <Model, Data> o<Model, Data> c(@NonNull b<?, ?> bVar) {
        o<Model, Data> oVar = (o<Model, Data>) bVar.f29103c.b(this);
        h7.j.b(oVar);
        return oVar;
    }

    @NonNull
    public final synchronized ArrayList d(@NonNull Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f29097a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (!arrayList.contains(bVar.f29102b) && bVar.f29101a.isAssignableFrom(cls)) {
                arrayList.add(bVar.f29102b);
            }
        }
        return arrayList;
    }
}
