package o6;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: SizeConfigStrategy.java */
/* loaded from: classes.dex */
public final class m implements k {

    /* renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f25616d;

    /* renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f25617e;

    /* renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f25618f;

    /* renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f25619g;
    public static final Bitmap.Config[] h;

    /* renamed from: a, reason: collision with root package name */
    public final c f25620a = new c();

    /* renamed from: b, reason: collision with root package name */
    public final g<b, Bitmap> f25621b = new g<>();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f25622c = new HashMap();

    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25623a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f25623a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25623a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25623a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25623a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static final class b implements l {

        /* renamed from: a, reason: collision with root package name */
        public final c f25624a;

        /* renamed from: b, reason: collision with root package name */
        public int f25625b;

        /* renamed from: c, reason: collision with root package name */
        public Bitmap.Config f25626c;

        public b(c cVar) {
            this.f25624a = cVar;
        }

        @Override // o6.l
        public final void a() {
            this.f25624a.f(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f25625b != bVar.f25625b || !h7.k.a(this.f25626c, bVar.f25626c)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i10;
            int i11 = this.f25625b * 31;
            Bitmap.Config config = this.f25626c;
            if (config != null) {
                i10 = config.hashCode();
            } else {
                i10 = 0;
            }
            return i11 + i10;
        }

        public final String toString() {
            return m.c(this.f25625b, this.f25626c);
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static class c extends o6.c {
        @Override // o6.c
        public final l a() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f25616d = configArr;
        f25617e = configArr;
        f25618f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f25619g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> d5 = d(bitmap.getConfig());
        Integer num2 = d5.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                d5.remove(num);
                return;
            } else {
                d5.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int b9 = h7.k.b(i10, i11, config);
        c cVar = this.f25620a;
        b bVar = (b) cVar.c();
        bVar.f25625b = b9;
        bVar.f25626c = config;
        int i12 = 0;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f25617e;
        } else {
            int i13 = a.f25623a[config.ordinal()];
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            configArr = new Bitmap.Config[]{config};
                        } else {
                            configArr = h;
                        }
                    } else {
                        configArr = f25619g;
                    }
                } else {
                    configArr = f25618f;
                }
            } else {
                configArr = f25616d;
            }
        }
        int length = configArr.length;
        while (true) {
            if (i12 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i12];
            Integer ceilingKey = d(config2).ceilingKey(Integer.valueOf(b9));
            if (ceilingKey != null && ceilingKey.intValue() <= b9 * 8) {
                if (ceilingKey.intValue() != b9 || (config2 != null ? !config2.equals(config) : config != null)) {
                    cVar.f(bVar);
                    int intValue = ceilingKey.intValue();
                    bVar = (b) cVar.c();
                    bVar.f25625b = intValue;
                    bVar.f25626c = config2;
                }
            } else {
                i12++;
            }
        }
        Bitmap a10 = this.f25621b.a(bVar);
        if (a10 != null) {
            a(Integer.valueOf(bVar.f25625b), a10);
            a10.reconfigure(i10, i11, config);
        }
        return a10;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        HashMap hashMap = this.f25622c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            hashMap.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    public final String e(Bitmap bitmap) {
        return c(h7.k.c(bitmap), bitmap.getConfig());
    }

    public final void f(Bitmap bitmap) {
        int c10 = h7.k.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        b bVar = (b) this.f25620a.c();
        bVar.f25625b = c10;
        bVar.f25626c = config;
        this.f25621b.b(bVar, bitmap);
        NavigableMap<Integer, Integer> d5 = d(bitmap.getConfig());
        Integer num = d5.get(Integer.valueOf(bVar.f25625b));
        Integer valueOf = Integer.valueOf(bVar.f25625b);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        d5.put(valueOf, Integer.valueOf(i10));
    }

    public final String toString() {
        StringBuilder o10 = a0.a.o("SizeConfigStrategy{groupedMap=");
        o10.append(this.f25621b);
        o10.append(", sortedSizes=(");
        HashMap hashMap = this.f25622c;
        for (Map.Entry entry : hashMap.entrySet()) {
            o10.append(entry.getKey());
            o10.append('[');
            o10.append(entry.getValue());
            o10.append("], ");
        }
        if (!hashMap.isEmpty()) {
            o10.replace(o10.length() - 2, o10.length(), "");
        }
        o10.append(")}");
        return o10.toString();
    }
}
