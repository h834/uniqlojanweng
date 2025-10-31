package np;

import io.grpc.StatusRuntimeException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import mp.h;

/* compiled from: MessageFramer.java */
/* loaded from: classes2.dex */
public final class a2 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final c f24642a;

    /* renamed from: c, reason: collision with root package name */
    public h3 f24644c;

    /* renamed from: g, reason: collision with root package name */
    public final i3 f24648g;
    public final a3 h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24649i;

    /* renamed from: j, reason: collision with root package name */
    public int f24650j;

    /* renamed from: l, reason: collision with root package name */
    public long f24652l;

    /* renamed from: b, reason: collision with root package name */
    public int f24643b = -1;

    /* renamed from: d, reason: collision with root package name */
    public mp.j f24645d = h.b.f23495a;

    /* renamed from: e, reason: collision with root package name */
    public final b f24646e = new b();

    /* renamed from: f, reason: collision with root package name */
    public final ByteBuffer f24647f = ByteBuffer.allocate(5);

    /* renamed from: k, reason: collision with root package name */
    public int f24651k = -1;

    /* compiled from: MessageFramer.java */
    /* loaded from: classes2.dex */
    public class b extends OutputStream {
        public b() {
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) {
            a2.this.e(bArr, i10, i11);
        }

        @Override // java.io.OutputStream
        public final void write(int i10) {
            write(new byte[]{(byte) i10}, 0, 1);
        }
    }

    /* compiled from: MessageFramer.java */
    /* loaded from: classes2.dex */
    public interface c {
        void d(h3 h3Var, boolean z10, boolean z11, int i10);
    }

    public a2(c cVar, a7.g gVar, a3 a3Var) {
        aj.t.t(cVar, "sink");
        this.f24642a = cVar;
        this.f24648g = gVar;
        this.h = a3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int f(InputStream inputStream, OutputStream outputStream) {
        boolean z10;
        if (inputStream instanceof mp.r) {
            return ((mp.r) inputStream).a(outputStream);
        }
        int i10 = yd.a.f37504a;
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[8192];
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            z10 = false;
            if (read == -1) {
                break;
            }
            outputStream.write(bArr, 0, read);
            j10 += read;
        }
        if (j10 <= 2147483647L) {
            z10 = true;
        }
        aj.t.m("Message size overflow: %s", j10, z10);
        return (int) j10;
    }

    public final void a(a aVar, boolean z10) {
        ArrayList arrayList = aVar.f24653a;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((h3) it.next()).c();
        }
        int i11 = this.f24643b;
        if (i11 >= 0 && i10 > i11) {
            throw mp.l0.f23505k.h(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i10), Integer.valueOf(this.f24643b))).a();
        }
        ByteBuffer byteBuffer = this.f24647f;
        byteBuffer.clear();
        byteBuffer.put(z10 ? (byte) 1 : (byte) 0).putInt(i10);
        op.p r10 = this.f24648g.r(5);
        r10.write(byteBuffer.array(), 0, byteBuffer.position());
        if (i10 == 0) {
            this.f24644c = r10;
            return;
        }
        int i12 = this.f24650j - 1;
        c cVar = this.f24642a;
        cVar.d(r10, false, false, i12);
        this.f24650j = 1;
        for (int i13 = 0; i13 < arrayList.size() - 1; i13++) {
            cVar.d((h3) arrayList.get(i13), false, false, 0);
        }
        this.f24644c = (h3) arrayList.get(arrayList.size() - 1);
        this.f24652l = i10;
    }

    public final int b(InputStream inputStream) {
        a aVar = new a();
        OutputStream c10 = this.f24645d.c(aVar);
        try {
            int f10 = f(inputStream, c10);
            c10.close();
            int i10 = this.f24643b;
            if (i10 >= 0 && f10 > i10) {
                throw mp.l0.f23505k.h(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(f10), Integer.valueOf(this.f24643b))).a();
            }
            a(aVar, true);
            return f10;
        } catch (Throwable th2) {
            c10.close();
            throw th2;
        }
    }

    @Override // np.t0
    public final t0 c(mp.j jVar) {
        aj.t.t(jVar, "Can't pass an empty compressor");
        this.f24645d = jVar;
        return this;
    }

    @Override // np.t0
    public final void close() {
        h3 h3Var;
        if (!this.f24649i) {
            this.f24649i = true;
            h3 h3Var2 = this.f24644c;
            if (h3Var2 != null && h3Var2.c() == 0 && (h3Var = this.f24644c) != null) {
                h3Var.a();
                this.f24644c = null;
            }
            h3 h3Var3 = this.f24644c;
            this.f24644c = null;
            this.f24642a.d(h3Var3, true, true, this.f24650j);
            this.f24650j = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078 A[LOOP:1: B:26:0x0076->B:27:0x0078, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[LOOP:2: B:30:0x0084->B:31:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097 A[LOOP:3: B:34:0x0095->B:35:0x0097, LOOP_END] */
    @Override // np.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(InputStream inputStream) {
        boolean z10;
        int available;
        int g4;
        if (!this.f24649i) {
            this.f24650j++;
            int i10 = this.f24651k + 1;
            this.f24651k = i10;
            this.f24652l = 0L;
            a3 a3Var = this.h;
            for (androidx.datastore.preferences.protobuf.f fVar : a3Var.f24657a) {
                fVar.Y(i10);
            }
            if (this.f24645d != h.b.f23495a) {
                z10 = true;
            } else {
                z10 = false;
            }
            try {
                if (!(inputStream instanceof mp.c0) && !(inputStream instanceof ByteArrayInputStream)) {
                    available = -1;
                    if (available == 0 && z10) {
                        g4 = b(inputStream);
                    } else {
                        g4 = g(inputStream, available);
                    }
                    if (available == -1 && g4 != available) {
                        throw mp.l0.f23507m.h(String.format("Message length inaccurate %s != %s", Integer.valueOf(g4), Integer.valueOf(available))).a();
                    }
                    long j10 = g4;
                    androidx.datastore.preferences.protobuf.f[] fVarArr = a3Var.f24657a;
                    for (androidx.datastore.preferences.protobuf.f fVar2 : fVarArr) {
                        fVar2.a0(j10);
                    }
                    long j11 = this.f24652l;
                    for (androidx.datastore.preferences.protobuf.f fVar3 : fVarArr) {
                        fVar3.b0(j11);
                    }
                    int i11 = this.f24651k;
                    long j12 = this.f24652l;
                    for (androidx.datastore.preferences.protobuf.f fVar4 : a3Var.f24657a) {
                        fVar4.Z(j12, i11, j10);
                    }
                    return;
                }
                available = inputStream.available();
                if (available == 0) {
                }
                g4 = g(inputStream, available);
                if (available == -1) {
                }
                long j102 = g4;
                androidx.datastore.preferences.protobuf.f[] fVarArr2 = a3Var.f24657a;
                while (r1 < r0) {
                }
                long j112 = this.f24652l;
                while (r4 < r2) {
                }
                int i112 = this.f24651k;
                long j122 = this.f24652l;
                while (r6 < r12) {
                }
                return;
            } catch (StatusRuntimeException e10) {
                throw e10;
            } catch (IOException e11) {
                throw mp.l0.f23507m.h("Failed to frame message").g(e11).a();
            } catch (RuntimeException e12) {
                throw mp.l0.f23507m.h("Failed to frame message").g(e12).a();
            }
        }
        throw new IllegalStateException("Framer already closed");
    }

    public final void e(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            h3 h3Var = this.f24644c;
            if (h3Var != null && h3Var.b() == 0) {
                h3 h3Var2 = this.f24644c;
                this.f24644c = null;
                this.f24642a.d(h3Var2, false, false, this.f24650j);
                this.f24650j = 0;
            }
            if (this.f24644c == null) {
                this.f24644c = this.f24648g.r(i11);
            }
            int min = Math.min(i11, this.f24644c.b());
            this.f24644c.write(bArr, i10, min);
            i10 += min;
            i11 -= min;
        }
    }

    @Override // np.t0
    public final void flush() {
        h3 h3Var = this.f24644c;
        if (h3Var != null && h3Var.c() > 0) {
            h3 h3Var2 = this.f24644c;
            this.f24644c = null;
            this.f24642a.d(h3Var2, false, true, this.f24650j);
            this.f24650j = 0;
        }
    }

    public final int g(InputStream inputStream, int i10) {
        if (i10 != -1) {
            this.f24652l = i10;
            int i11 = this.f24643b;
            if (i11 >= 0 && i10 > i11) {
                throw mp.l0.f23505k.h(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i10), Integer.valueOf(this.f24643b))).a();
            }
            ByteBuffer byteBuffer = this.f24647f;
            byteBuffer.clear();
            byteBuffer.put((byte) 0).putInt(i10);
            if (this.f24644c == null) {
                this.f24644c = this.f24648g.r(byteBuffer.position() + i10);
            }
            e(byteBuffer.array(), 0, byteBuffer.position());
            return f(inputStream, this.f24646e);
        }
        a aVar = new a();
        int f10 = f(inputStream, aVar);
        a(aVar, false);
        return f10;
    }

    @Override // np.t0
    public final void i(int i10) {
        boolean z10;
        if (this.f24643b == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("max size already set", z10);
        this.f24643b = i10;
    }

    @Override // np.t0
    public final boolean isClosed() {
        return this.f24649i;
    }

    /* compiled from: MessageFramer.java */
    /* loaded from: classes2.dex */
    public final class a extends OutputStream {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f24653a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public h3 f24654b;

        public a() {
        }

        @Override // java.io.OutputStream
        public final void write(int i10) {
            h3 h3Var = this.f24654b;
            if (h3Var != null && h3Var.b() > 0) {
                this.f24654b.d((byte) i10);
            } else {
                write(new byte[]{(byte) i10}, 0, 1);
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) {
            h3 h3Var = this.f24654b;
            ArrayList arrayList = this.f24653a;
            a2 a2Var = a2.this;
            if (h3Var == null) {
                op.p r10 = a2Var.f24648g.r(i11);
                this.f24654b = r10;
                arrayList.add(r10);
            }
            while (i11 > 0) {
                int min = Math.min(i11, this.f24654b.b());
                if (min == 0) {
                    op.p r11 = a2Var.f24648g.r(Math.max(i11, this.f24654b.c() * 2));
                    this.f24654b = r11;
                    arrayList.add(r11);
                } else {
                    this.f24654b.write(bArr, i10, min);
                    i10 += min;
                    i11 -= min;
                }
            }
        }
    }
}
