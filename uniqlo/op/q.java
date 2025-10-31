package op;

import ag.x;
import aj.t;
import com.google.android.gms.common.api.a;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import op.i;

/* compiled from: OutboundFlowController.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final c f26882a;

    /* renamed from: b, reason: collision with root package name */
    public final pp.c f26883b;

    /* renamed from: c, reason: collision with root package name */
    public int f26884c;

    /* renamed from: d, reason: collision with root package name */
    public final b f26885d;

    /* compiled from: OutboundFlowController.java */
    /* loaded from: classes2.dex */
    public interface a {
        void b(int i10);
    }

    /* compiled from: OutboundFlowController.java */
    /* loaded from: classes2.dex */
    public final class b {

        /* renamed from: b, reason: collision with root package name */
        public final int f26887b;

        /* renamed from: c, reason: collision with root package name */
        public int f26888c;

        /* renamed from: d, reason: collision with root package name */
        public int f26889d;

        /* renamed from: e, reason: collision with root package name */
        public final a f26890e;

        /* renamed from: a, reason: collision with root package name */
        public final mt.g f26886a = new mt.g();

        /* renamed from: f, reason: collision with root package name */
        public boolean f26891f = false;

        public b(int i10, int i11, i.b bVar) {
            this.f26887b = i10;
            this.f26888c = i11;
            this.f26890e = bVar;
        }

        public final int a(int i10) {
            if (i10 > 0 && a.e.API_PRIORITY_OTHER - i10 < this.f26888c) {
                throw new IllegalArgumentException("Window size overflow for stream: " + this.f26887b);
            }
            int i11 = this.f26888c + i10;
            this.f26888c = i11;
            return i11;
        }

        public final int b() {
            return Math.min(this.f26888c, q.this.f26885d.f26888c);
        }

        public final void c(int i10, mt.g gVar, boolean z10) {
            boolean z11;
            do {
                q qVar = q.this;
                int min = Math.min(i10, qVar.f26883b.w0());
                int i11 = -min;
                qVar.f26885d.a(i11);
                a(i11);
                try {
                    if (gVar.f23741b == min && z10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    qVar.f26883b.w(z11, this.f26887b, gVar, min);
                    this.f26890e.b(min);
                    i10 -= min;
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            } while (i10 > 0);
        }
    }

    /* compiled from: OutboundFlowController.java */
    /* loaded from: classes2.dex */
    public interface c {
        b[] b();
    }

    public q(c cVar, op.b bVar) {
        t.t(cVar, "transport");
        this.f26882a = cVar;
        this.f26883b = bVar;
        this.f26884c = 65535;
        this.f26885d = new b(0, 65535, null);
    }

    public final void a(boolean z10, b bVar, mt.g gVar, boolean z11) {
        boolean z12;
        t.t(gVar, "source");
        int b9 = bVar.b();
        mt.g gVar2 = bVar.f26886a;
        if (gVar2.f23741b > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        int i10 = (int) gVar.f23741b;
        if (!z12 && b9 >= i10) {
            bVar.c(i10, gVar, z10);
        } else {
            if (!z12 && b9 > 0) {
                bVar.c(b9, gVar, false);
            }
            gVar2.A(gVar, (int) gVar.f23741b);
            bVar.f26891f = z10 | bVar.f26891f;
        }
        if (z11) {
            try {
                this.f26883b.flush();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final boolean b(int i10) {
        if (i10 >= 0) {
            int i11 = i10 - this.f26884c;
            this.f26884c = i10;
            for (b bVar : this.f26882a.b()) {
                bVar.a(i11);
            }
            if (i11 <= 0) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException(x.f("Invalid initial window size: ", i10));
    }

    public final void c(b bVar, int i10) {
        boolean z10;
        if (bVar == null) {
            this.f26885d.a(i10);
            d();
            return;
        }
        bVar.a(i10);
        int b9 = bVar.b();
        int min = Math.min(b9, bVar.b());
        boolean z11 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            mt.g gVar = bVar.f26886a;
            long j10 = gVar.f23741b;
            if (j10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || min <= 0) {
                break;
            }
            if (min >= j10) {
                int i13 = (int) j10;
                i11 += i13;
                bVar.c(i13, gVar, bVar.f26891f);
            } else {
                i11 += min;
                bVar.c(min, gVar, false);
            }
            i12++;
            min = Math.min(b9 - i11, bVar.b());
        }
        if (i12 > 0) {
            z11 = true;
        }
        if (z11) {
            try {
                this.f26883b.flush();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void d() {
        boolean z10;
        boolean z11;
        c cVar = this.f26882a;
        b[] b9 = cVar.b();
        Collections.shuffle(Arrays.asList(b9));
        int i10 = this.f26885d.f26888c;
        int length = b9.length;
        while (true) {
            z10 = false;
            if (length <= 0 || i10 <= 0) {
                break;
            }
            int ceil = (int) Math.ceil(i10 / length);
            int i11 = 0;
            for (int i12 = 0; i12 < length && i10 > 0; i12++) {
                b bVar = b9[i12];
                int min = Math.min(i10, Math.min(Math.max(0, Math.min(bVar.f26888c, (int) bVar.f26886a.f23741b)) - bVar.f26889d, ceil));
                if (min > 0) {
                    bVar.f26889d += min;
                    i10 -= min;
                }
                if (Math.max(0, Math.min(bVar.f26888c, (int) bVar.f26886a.f23741b)) - bVar.f26889d > 0) {
                    b9[i11] = bVar;
                    i11++;
                }
            }
            length = i11;
        }
        int i13 = 0;
        for (b bVar2 : cVar.b()) {
            int i14 = bVar2.f26889d;
            int min2 = Math.min(i14, bVar2.b());
            int i15 = 0;
            while (true) {
                mt.g gVar = bVar2.f26886a;
                long j10 = gVar.f23741b;
                if (j10 > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && min2 > 0) {
                    if (min2 >= j10) {
                        int i16 = (int) j10;
                        i15 += i16;
                        bVar2.c(i16, gVar, bVar2.f26891f);
                    } else {
                        i15 += min2;
                        bVar2.c(min2, gVar, false);
                    }
                    i13++;
                    min2 = Math.min(i14 - i15, bVar2.b());
                }
            }
            bVar2.f26889d = 0;
        }
        if (i13 > 0) {
            z10 = true;
        }
        if (z10) {
            try {
                this.f26883b.flush();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }
}
