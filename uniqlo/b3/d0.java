package b3;

/* compiled from: SeekMap.java */
/* loaded from: classes.dex */
public interface d0 {

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final e0 f6440a;

        /* renamed from: b, reason: collision with root package name */
        public final e0 f6441b;

        public a() {
            throw null;
        }

        public a(e0 e0Var, e0 e0Var2) {
            this.f6440a = e0Var;
            this.f6441b = e0Var2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f6440a.equals(aVar.f6440a) && this.f6441b.equals(aVar.f6441b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f6441b.hashCode() + (this.f6440a.hashCode() * 31);
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[");
            e0 e0Var = this.f6440a;
            sb2.append(e0Var);
            e0 e0Var2 = this.f6441b;
            if (e0Var.equals(e0Var2)) {
                str = "";
            } else {
                str = ", " + e0Var2;
            }
            return a0.a.n(sb2, str, "]");
        }
    }

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static class b implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final long f6442a;

        /* renamed from: b, reason: collision with root package name */
        public final a f6443b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // b3.d0
        public final boolean e() {
            return false;
        }

        @Override // b3.d0
        public final a i(long j10) {
            return this.f6443b;
        }

        @Override // b3.d0
        public final long j() {
            return this.f6442a;
        }

        public b(long j10, long j11) {
            this.f6442a = j10;
            e0 e0Var = j11 == 0 ? e0.f6466c : new e0(0L, j11);
            this.f6443b = new a(e0Var, e0Var);
        }
    }

    boolean e();

    a i(long j10);

    long j();
}
