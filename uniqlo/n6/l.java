package n6;

/* compiled from: DiskCacheStrategy.java */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final a f24181a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f24182b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final c f24183c = new c();

    /* renamed from: d, reason: collision with root package name */
    public static final e f24184d;

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    public class a extends l {
        @Override // n6.l
        public final boolean a() {
            return true;
        }

        @Override // n6.l
        public final boolean b() {
            return true;
        }

        @Override // n6.l
        public final boolean c(k6.a aVar) {
            if (aVar == k6.a.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // n6.l
        public final boolean d(boolean z10, k6.a aVar, k6.c cVar) {
            if (aVar != k6.a.RESOURCE_DISK_CACHE && aVar != k6.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    public class b extends l {
        @Override // n6.l
        public final boolean a() {
            return false;
        }

        @Override // n6.l
        public final boolean b() {
            return false;
        }

        @Override // n6.l
        public final boolean c(k6.a aVar) {
            return false;
        }

        @Override // n6.l
        public final boolean d(boolean z10, k6.a aVar, k6.c cVar) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    public class c extends l {
        @Override // n6.l
        public final boolean a() {
            return true;
        }

        @Override // n6.l
        public final boolean b() {
            return false;
        }

        @Override // n6.l
        public final boolean c(k6.a aVar) {
            if (aVar != k6.a.DATA_DISK_CACHE && aVar != k6.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }

        @Override // n6.l
        public final boolean d(boolean z10, k6.a aVar, k6.c cVar) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    public class d extends l {
        @Override // n6.l
        public final boolean a() {
            return false;
        }

        @Override // n6.l
        public final boolean b() {
            return true;
        }

        @Override // n6.l
        public final boolean c(k6.a aVar) {
            return false;
        }

        @Override // n6.l
        public final boolean d(boolean z10, k6.a aVar, k6.c cVar) {
            if (aVar != k6.a.RESOURCE_DISK_CACHE && aVar != k6.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    public class e extends l {
        @Override // n6.l
        public final boolean a() {
            return true;
        }

        @Override // n6.l
        public final boolean b() {
            return true;
        }

        @Override // n6.l
        public final boolean c(k6.a aVar) {
            if (aVar == k6.a.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // n6.l
        public final boolean d(boolean z10, k6.a aVar, k6.c cVar) {
            if (((z10 && aVar == k6.a.DATA_DISK_CACHE) || aVar == k6.a.LOCAL) && cVar == k6.c.TRANSFORMED) {
                return true;
            }
            return false;
        }
    }

    static {
        new d();
        f24184d = new e();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(k6.a aVar);

    public abstract boolean d(boolean z10, k6.a aVar, k6.c cVar);
}
