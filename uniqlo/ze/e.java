package ze;

/* compiled from: LogFileManager.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final a f38329c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final df.d f38330a;

    /* renamed from: b, reason: collision with root package name */
    public c f38331b;

    public e(df.d dVar) {
        this.f38330a = dVar;
        this.f38331b = f38329c;
    }

    public final void a(String str) {
        this.f38331b.a();
        this.f38331b = f38329c;
        if (str == null) {
            return;
        }
        this.f38331b = new i(this.f38330a.b(str, "userlog"));
    }

    public e(df.d dVar, String str) {
        this(dVar);
        a(str);
    }

    /* compiled from: LogFileManager.java */
    /* loaded from: classes2.dex */
    public static final class a implements c {
        @Override // ze.c
        public final String b() {
            return null;
        }

        @Override // ze.c
        public final void a() {
        }

        @Override // ze.c
        public final void c(long j10, String str) {
        }
    }
}
