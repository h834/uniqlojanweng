package b6;

/* compiled from: MergePaths.java */
/* loaded from: classes.dex */
public final class h implements b {

    /* renamed from: a, reason: collision with root package name */
    public final a f6609a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6610b;

    /* compiled from: MergePaths.java */
    /* loaded from: classes.dex */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a forId(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return MERGE;
                            }
                            return EXCLUDE_INTERSECTIONS;
                        }
                        return INTERSECT;
                    }
                    return SUBTRACT;
                }
                return ADD;
            }
            return MERGE;
        }
    }

    public h(String str, a aVar, boolean z10) {
        this.f6609a = aVar;
        this.f6610b = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        if (!iVar.f32090t) {
            g6.c.b("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new w5.k(this);
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f6609a + '}';
    }
}
