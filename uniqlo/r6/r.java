package r6;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import l6.d;
import r6.o;

/* compiled from: MultiModelLoader.java */
/* loaded from: classes.dex */
public final class r<Model, Data> implements o<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final List<o<Model, Data>> f29086a;

    /* renamed from: b, reason: collision with root package name */
    public final u0.d<List<Throwable>> f29087b;

    /* compiled from: MultiModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> implements l6.d<Data>, d.a<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final List<l6.d<Data>> f29088a;

        /* renamed from: b, reason: collision with root package name */
        public final u0.d<List<Throwable>> f29089b;

        /* renamed from: c, reason: collision with root package name */
        public int f29090c;

        /* renamed from: d, reason: collision with root package name */
        public com.bumptech.glide.h f29091d;

        /* renamed from: e, reason: collision with root package name */
        public d.a<? super Data> f29092e;

        /* renamed from: f, reason: collision with root package name */
        public List<Throwable> f29093f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f29094i;

        public a(@NonNull ArrayList arrayList, @NonNull u0.d dVar) {
            this.f29089b = dVar;
            if (!arrayList.isEmpty()) {
                this.f29088a = arrayList;
                this.f29090c = 0;
                return;
            }
            throw new IllegalArgumentException("Must not be empty.");
        }

        @Override // l6.d
        @NonNull
        public final Class<Data> a() {
            return this.f29088a.get(0).a();
        }

        @Override // l6.d
        public final void b() {
            List<Throwable> list = this.f29093f;
            if (list != null) {
                this.f29089b.a(list);
            }
            this.f29093f = null;
            Iterator<l6.d<Data>> it = this.f29088a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super Data> aVar) {
            this.f29091d = hVar;
            this.f29092e = aVar;
            this.f29093f = this.f29089b.b();
            this.f29088a.get(this.f29090c).c(hVar, this);
            if (this.f29094i) {
                cancel();
            }
        }

        @Override // l6.d
        public final void cancel() {
            this.f29094i = true;
            Iterator<l6.d<Data>> it = this.f29088a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // l6.d.a
        public final void d(@NonNull Exception exc) {
            List<Throwable> list = this.f29093f;
            h7.j.b(list);
            list.add(exc);
            g();
        }

        @Override // l6.d
        @NonNull
        public final k6.a e() {
            return this.f29088a.get(0).e();
        }

        @Override // l6.d.a
        public final void f(Data data) {
            if (data != null) {
                this.f29092e.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.f29094i) {
                return;
            }
            if (this.f29090c < this.f29088a.size() - 1) {
                this.f29090c++;
                c(this.f29091d, this.f29092e);
            } else {
                h7.j.b(this.f29093f);
                this.f29092e.d(new GlideException("Fetch failed", new ArrayList(this.f29093f)));
            }
        }
    }

    public r(@NonNull ArrayList arrayList, @NonNull u0.d dVar) {
        this.f29086a = arrayList;
        this.f29087b = dVar;
    }

    @Override // r6.o
    public final o.a<Data> a(@NonNull Model model, int i10, int i11, @NonNull k6.g gVar) {
        o.a<Data> a10;
        List<o<Model, Data>> list = this.f29086a;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        k6.e eVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            o<Model, Data> oVar = list.get(i12);
            if (oVar.b(model) && (a10 = oVar.a(model, i10, i11, gVar)) != null) {
                arrayList.add(a10.f29081c);
                eVar = a10.f29079a;
            }
        }
        if (arrayList.isEmpty() || eVar == null) {
            return null;
        }
        return new o.a<>(eVar, new a(arrayList, this.f29087b));
    }

    @Override // r6.o
    public final boolean b(@NonNull Model model) {
        Iterator<o<Model, Data>> it = this.f29086a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f29086a.toArray()) + '}';
    }
}
