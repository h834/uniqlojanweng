package b3;

import java.util.Arrays;

/* compiled from: TrackOutput.java */
/* loaded from: classes.dex */
public interface f0 {

    /* compiled from: TrackOutput.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f6469a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f6470b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6471c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6472d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f6469a = i10;
            this.f6470b = bArr;
            this.f6471c = i11;
            this.f6472d = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f6469a == aVar.f6469a && this.f6471c == aVar.f6471c && this.f6472d == aVar.f6472d && Arrays.equals(this.f6470b, aVar.f6470b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return ((((Arrays.hashCode(this.f6470b) + (this.f6469a * 31)) * 31) + this.f6471c) * 31) + this.f6472d;
        }
    }

    default void a(int i10, d2.q qVar) {
        d(i10, qVar);
    }

    void b(long j10, int i10, int i11, int i12, a aVar);

    void c(androidx.media3.common.i iVar);

    void d(int i10, d2.q qVar);

    default int e(a2.h hVar, int i10, boolean z10) {
        return f(hVar, i10, z10);
    }

    int f(a2.h hVar, int i10, boolean z10);
}
