package i7;

import android.util.Log;
import androidx.annotation.NonNull;
import i7.d;
import u0.f;

/* compiled from: FactoryPools.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0234a f16935a = new C0234a();

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        T create();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public static final class c<T> implements u0.d<T> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T> f16936a;

        /* renamed from: b, reason: collision with root package name */
        public final e<T> f16937b;

        /* renamed from: c, reason: collision with root package name */
        public final u0.d<T> f16938c;

        public c(@NonNull f fVar, @NonNull b bVar, @NonNull e eVar) {
            this.f16938c = fVar;
            this.f16936a = bVar;
            this.f16937b = eVar;
        }

        @Override // u0.d
        public final boolean a(@NonNull T t7) {
            if (t7 instanceof d) {
                ((d) t7).i().f16939a = true;
            }
            this.f16937b.a(t7);
            return this.f16938c.a(t7);
        }

        @Override // u0.d
        public final T b() {
            T b9 = this.f16938c.b();
            if (b9 == null) {
                b9 = this.f16936a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + b9.getClass());
                }
            }
            if (b9 instanceof d) {
                b9.i().f16939a = false;
            }
            return (T) b9;
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface d {
        @NonNull
        d.a i();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface e<T> {
        void a(@NonNull T t7);
    }

    @NonNull
    public static c a(int i10, @NonNull b bVar) {
        return new c(new f(i10), bVar, f16935a);
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: i7.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0234a implements e<Object> {
        @Override // i7.a.e
        public final void a(@NonNull Object obj) {
        }
    }
}
