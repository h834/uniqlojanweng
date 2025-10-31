package androidx.datastore.preferences.protobuf;

/* compiled from: MapEntryLite.java */
/* loaded from: classes.dex */
public final class h0<K, V> {

    /* renamed from: a, reason: collision with root package name */
    public final a<K, V> f3137a;

    /* renamed from: b, reason: collision with root package name */
    public final K f3138b = "";

    /* renamed from: c, reason: collision with root package name */
    public final V f3139c;

    /* compiled from: MapEntryLite.java */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final p1 f3140a;

        /* renamed from: b, reason: collision with root package name */
        public final K f3141b = "";

        /* renamed from: c, reason: collision with root package name */
        public final p1 f3142c;

        /* renamed from: d, reason: collision with root package name */
        public final V f3143d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p1 p1Var, p1 p1Var2, l1.g gVar) {
            this.f3140a = p1Var;
            this.f3142c = p1Var2;
            this.f3143d = gVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h0(p1 p1Var, p1 p1Var2, l1.g gVar) {
        this.f3137a = new a<>(p1Var, p1Var2, gVar);
        this.f3139c = gVar;
    }

    public static <K, V> int a(a<K, V> aVar, K k10, V v4) {
        return s.b(aVar.f3142c, 2, v4) + s.b(aVar.f3140a, 1, k10);
    }

    public static <K, V> void b(CodedOutputStream codedOutputStream, a<K, V> aVar, K k10, V v4) {
        s.o(codedOutputStream, aVar.f3140a, 1, k10);
        s.o(codedOutputStream, aVar.f3142c, 2, v4);
    }
}
