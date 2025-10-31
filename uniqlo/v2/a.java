package v2;

import android.os.Bundle;
import android.os.Parcel;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import u3.e;
import u3.f;
import u3.g;
import xd.n0;
import xd.t;

/* compiled from: ExoplayerCuesDecoder.java */
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final u3.a f32952a = new u3.a();

    /* renamed from: b, reason: collision with root package name */
    public final f f32953b = new f();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f32954c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public int f32955d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32956e;

    /* compiled from: ExoplayerCuesDecoder.java */
    /* renamed from: v2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0466a extends g {
        public C0466a() {
        }

        @Override // g2.e
        public final void n() {
            boolean z10;
            ArrayDeque arrayDeque = a.this.f32954c;
            if (arrayDeque.size() < 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            ac.g.c(!arrayDeque.contains(this));
            this.f14546a = 0;
            this.f32043c = null;
            arrayDeque.addFirst(this);
        }
    }

    /* compiled from: ExoplayerCuesDecoder.java */
    /* loaded from: classes.dex */
    public static final class b implements u3.d {

        /* renamed from: a, reason: collision with root package name */
        public final long f32958a;

        /* renamed from: b, reason: collision with root package name */
        public final t<c2.a> f32959b;

        public b(long j10, n0 n0Var) {
            this.f32958a = j10;
            this.f32959b = n0Var;
        }

        @Override // u3.d
        public final int d(long j10) {
            if (this.f32958a > j10) {
                return 0;
            }
            return -1;
        }

        @Override // u3.d
        public final long e(int i10) {
            boolean z10;
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.c(z10);
            return this.f32958a;
        }

        @Override // u3.d
        public final List<c2.a> h(long j10) {
            if (j10 >= this.f32958a) {
                return this.f32959b;
            }
            t.b bVar = t.f35504b;
            return n0.f35468e;
        }

        @Override // u3.d
        public final int i() {
            return 1;
        }
    }

    public a() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f32954c.addFirst(new C0466a());
        }
        this.f32955d = 0;
    }

    @Override // g2.d
    public final void a() {
        this.f32956e = true;
    }

    @Override // g2.d
    public final void b(f fVar) {
        boolean z10;
        boolean z11 = true;
        ac.g.i(!this.f32956e);
        if (this.f32955d == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        if (this.f32953b != fVar) {
            z11 = false;
        }
        ac.g.c(z11);
        this.f32955d = 2;
    }

    @Override // g2.d
    public final g d() {
        ac.g.i(!this.f32956e);
        if (this.f32955d == 2) {
            ArrayDeque arrayDeque = this.f32954c;
            if (!arrayDeque.isEmpty()) {
                g gVar = (g) arrayDeque.removeFirst();
                f fVar = this.f32953b;
                if (fVar.l(4)) {
                    gVar.j(4);
                } else {
                    long j10 = fVar.f4392e;
                    ByteBuffer byteBuffer = fVar.f4390c;
                    byteBuffer.getClass();
                    byte[] array = byteBuffer.array();
                    this.f32952a.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(array, 0, array.length);
                    obtain.setDataPosition(0);
                    Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
                    obtain.recycle();
                    ArrayList parcelableArrayList = readBundle.getParcelableArrayList("c");
                    parcelableArrayList.getClass();
                    gVar.o(fVar.f4392e, new b(j10, d2.a.a(c2.a.R, parcelableArrayList)), 0L);
                }
                fVar.n();
                this.f32955d = 0;
                return gVar;
            }
        }
        return null;
    }

    @Override // g2.d
    public final f e() {
        ac.g.i(!this.f32956e);
        if (this.f32955d != 0) {
            return null;
        }
        this.f32955d = 1;
        return this.f32953b;
    }

    @Override // g2.d
    public final void flush() {
        ac.g.i(!this.f32956e);
        this.f32953b.n();
        this.f32955d = 0;
    }

    @Override // u3.e
    public final void c(long j10) {
    }
}
