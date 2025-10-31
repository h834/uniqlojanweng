package o6;

import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: LruArrayPool.java */
/* loaded from: classes.dex */
public final class i implements o6.b {

    /* renamed from: a, reason: collision with root package name */
    public final g<a, Object> f25598a = new g<>();

    /* renamed from: b, reason: collision with root package name */
    public final b f25599b = new b();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f25600c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f25601d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final int f25602e;

    /* renamed from: f, reason: collision with root package name */
    public int f25603f;

    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class a implements l {

        /* renamed from: a, reason: collision with root package name */
        public final b f25604a;

        /* renamed from: b, reason: collision with root package name */
        public int f25605b;

        /* renamed from: c, reason: collision with root package name */
        public Class<?> f25606c;

        public a(b bVar) {
            this.f25604a = bVar;
        }

        @Override // o6.l
        public final void a() {
            this.f25604a.f(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f25605b != aVar.f25605b || this.f25606c != aVar.f25606c) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i10;
            int i11 = this.f25605b * 31;
            Class<?> cls = this.f25606c;
            if (cls != null) {
                i10 = cls.hashCode();
            } else {
                i10 = 0;
            }
            return i11 + i10;
        }

        public final String toString() {
            return "Key{size=" + this.f25605b + "array=" + this.f25606c + '}';
        }
    }

    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class b extends c {
        @Override // o6.c
        public final l a() {
            return new a(this);
        }
    }

    public i(int i10) {
        this.f25602e = i10;
    }

    @Override // o6.b
    public final synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                f(this.f25602e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // o6.b
    public final synchronized void b() {
        f(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o6.b
    public final synchronized <T> T c(int i10, Class<T> cls) {
        a aVar;
        boolean z10;
        Integer ceilingKey = i(cls).ceilingKey(Integer.valueOf(i10));
        boolean z11 = false;
        if (ceilingKey != null) {
            int i11 = this.f25603f;
            if (i11 != 0 && this.f25602e / i11 < 2) {
                z10 = false;
                if (!z10 || ceilingKey.intValue() <= i10 * 8) {
                    z11 = true;
                }
            }
            z10 = true;
            if (!z10) {
            }
            z11 = true;
        }
        if (z11) {
            b bVar = this.f25599b;
            int intValue = ceilingKey.intValue();
            aVar = (a) bVar.c();
            aVar.f25605b = intValue;
            aVar.f25606c = cls;
        } else {
            a aVar2 = (a) this.f25599b.c();
            aVar2.f25605b = i10;
            aVar2.f25606c = cls;
            aVar = aVar2;
        }
        return (T) h(aVar, cls);
    }

    @Override // o6.b
    public final synchronized Object d() {
        a aVar;
        aVar = (a) this.f25599b.c();
        aVar.f25605b = 8;
        aVar.f25606c = byte[].class;
        return h(aVar, byte[].class);
    }

    public final void e(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> i11 = i(cls);
        Integer num = i11.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                i11.remove(Integer.valueOf(i10));
                return;
            } else {
                i11.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    public final void f(int i10) {
        while (this.f25603f > i10) {
            Object c10 = this.f25598a.c();
            h7.j.b(c10);
            o6.a g4 = g(c10.getClass());
            this.f25603f -= g4.b() * g4.c(c10);
            e(g4.c(c10), c10.getClass());
            if (Log.isLoggable(g4.a(), 2)) {
                Log.v(g4.a(), "evicted: " + g4.c(c10));
            }
        }
    }

    public final <T> o6.a<T> g(Class<T> cls) {
        HashMap hashMap = this.f25601d;
        o6.a<T> aVar = (o6.a) hashMap.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new h();
            } else if (cls.equals(byte[].class)) {
                aVar = new f();
            } else {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            hashMap.put(cls, aVar);
        }
        return aVar;
    }

    public final <T> T h(a aVar, Class<T> cls) {
        o6.a<T> g4 = g(cls);
        T t7 = (T) this.f25598a.a(aVar);
        if (t7 != null) {
            this.f25603f -= g4.b() * g4.c(t7);
            e(g4.c(t7), cls);
        }
        if (t7 == null) {
            if (Log.isLoggable(g4.a(), 2)) {
                Log.v(g4.a(), "Allocated " + aVar.f25605b + " bytes");
            }
            return g4.newArray(aVar.f25605b);
        }
        return t7;
    }

    public final NavigableMap<Integer, Integer> i(Class<?> cls) {
        HashMap hashMap = this.f25600c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            hashMap.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // o6.b
    public final synchronized <T> void put(T t7) {
        boolean z10;
        Class<?> cls = t7.getClass();
        o6.a<T> g4 = g(cls);
        int c10 = g4.c(t7);
        int b9 = g4.b() * c10;
        int i10 = 1;
        if (b9 <= this.f25602e / 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        a aVar = (a) this.f25599b.c();
        aVar.f25605b = c10;
        aVar.f25606c = cls;
        this.f25598a.b(aVar, t7);
        NavigableMap<Integer, Integer> i11 = i(cls);
        Integer num = i11.get(Integer.valueOf(aVar.f25605b));
        Integer valueOf = Integer.valueOf(aVar.f25605b);
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        i11.put(valueOf, Integer.valueOf(i10));
        this.f25603f += b9;
        f(this.f25602e);
    }
}
