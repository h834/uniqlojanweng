package w2;

import androidx.media3.common.u;
import java.util.List;

/* compiled from: ExoTrackSelection.java */
/* loaded from: classes.dex */
public interface i extends l {

    /* compiled from: ExoTrackSelection.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final u f33834a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f33835b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33836c;

        public a() {
            throw null;
        }

        public a(int i10, u uVar, int[] iArr) {
            if (iArr.length == 0) {
                d2.k.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f33834a = uVar;
            this.f33835b = iArr;
            this.f33836c = i10;
        }
    }

    /* compiled from: ExoTrackSelection.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    default boolean b(long j10, u2.e eVar, List<? extends u2.m> list) {
        return false;
    }

    int d();

    boolean e(int i10, long j10);

    void f();

    boolean g(int i10, long j10);

    void j();

    int l(long j10, List<? extends u2.m> list);

    void m(long j10, long j11, long j12, List<? extends u2.m> list, u2.n[] nVarArr);

    int n();

    androidx.media3.common.i o();

    int p();

    void q(float f10);

    Object r();

    default void s() {
    }

    default void t() {
    }

    default void h(boolean z10) {
    }
}
