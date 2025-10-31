package pp;

import com.google.android.gms.common.api.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import mp.f0;
import mp.l0;
import mt.d0;
import mt.e0;
import mt.k;
import mt.w;
import mt.x;
import np.b1;
import np.t;
import np.u;
import np.v0;
import np.z0;
import op.i;
import op.j;
import op.k;
import op.q;
import pp.b;
import pp.f;

/* compiled from: Http2.java */
/* loaded from: classes2.dex */
public final class g implements j {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f27920a = Logger.getLogger(b.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final k f27921b;

    /* compiled from: Http2.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final String[] f27928a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* renamed from: b, reason: collision with root package name */
        public static final String[] f27929b = new String[64];

        /* renamed from: c, reason: collision with root package name */
        public static final String[] f27930c = new String[256];

        static {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr = f27930c;
                if (i11 >= strArr.length) {
                    break;
                }
                strArr[i11] = String.format("%8s", Integer.toBinaryString(i11)).replace(' ', '0');
                i11++;
            }
            String[] strArr2 = f27929b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            strArr2[1 | 8] = a0.a.n(new StringBuilder(), strArr2[1], "|PADDED");
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = iArr2[i12];
                int i14 = iArr[0];
                String[] strArr3 = f27929b;
                int i15 = i14 | i13;
                strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strArr3[i14]);
                sb2.append('|');
                strArr3[i15 | 8] = a0.a.n(sb2, strArr3[i13], "|PADDED");
            }
            while (true) {
                String[] strArr4 = f27929b;
                if (i10 < strArr4.length) {
                    if (strArr4[i10] == null) {
                        strArr4[i10] = f27930c[i10];
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }

        public static String a(boolean z10, int i10, int i11, byte b9, byte b10) {
            String format;
            String str;
            String str2;
            String str3;
            if (b9 < 10) {
                format = f27928a[b9];
            } else {
                format = String.format("0x%02x", Byte.valueOf(b9));
            }
            if (b10 == 0) {
                str = "";
            } else {
                String[] strArr = f27930c;
                if (b9 != 2 && b9 != 3) {
                    if (b9 != 4 && b9 != 6) {
                        if (b9 != 7 && b9 != 8) {
                            if (b10 < 64) {
                                str2 = f27929b[b10];
                            } else {
                                str2 = strArr[b10];
                            }
                            if (b9 == 5 && (b10 & 4) != 0) {
                                str = str2.replace("HEADERS", "PUSH_PROMISE");
                            } else if (b9 == 0 && (b10 & 32) != 0) {
                                str = str2.replace("PRIORITY", "COMPRESSED");
                            } else {
                                str = str2;
                            }
                        }
                    } else if (b10 == 1) {
                        str = "ACK";
                    } else {
                        str = strArr[b10];
                    }
                }
                str = strArr[b10];
            }
            Locale locale = Locale.US;
            Object[] objArr = new Object[5];
            if (z10) {
                str3 = "<<";
            } else {
                str3 = ">>";
            }
            objArr[0] = str3;
            objArr[1] = Integer.valueOf(i10);
            objArr[2] = Integer.valueOf(i11);
            objArr[3] = format;
            objArr[4] = str;
            return String.format(locale, "%s 0x%08x %5d %-13s %s", objArr);
        }
    }

    /* compiled from: Http2.java */
    /* loaded from: classes2.dex */
    public static final class c implements pp.b {

        /* renamed from: a, reason: collision with root package name */
        public final mt.j f27931a;

        /* renamed from: b, reason: collision with root package name */
        public final a f27932b;

        /* renamed from: c, reason: collision with root package name */
        public final f.a f27933c;

        public c(x xVar) {
            this.f27931a = xVar;
            a aVar = new a(xVar);
            this.f27932b = aVar;
            this.f27933c = new f.a(aVar);
        }

        public final void C(b.a aVar, int i10, byte b9, int i11) {
            boolean z10;
            short s10;
            String str;
            l0 l0Var = null;
            boolean z11 = false;
            if (i11 != 0) {
                if ((b9 & 1) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((b9 & 8) != 0) {
                    s10 = (short) (this.f27931a.readByte() & 255);
                } else {
                    s10 = 0;
                }
                if ((b9 & 32) != 0) {
                    mt.j jVar = this.f27931a;
                    jVar.readInt();
                    jVar.readByte();
                    aVar.getClass();
                    i10 -= 5;
                }
                ArrayList h = h(g.c(i10, b9, s10), s10, b9, i11);
                e eVar = e.SPDY_SYN_STREAM;
                j.d dVar = (j.d) aVar;
                op.k kVar = dVar.f26855a;
                k.a aVar2 = k.a.INBOUND;
                if (kVar.a()) {
                    kVar.f26859a.log(kVar.f26860b, aVar2 + " HEADERS: streamId=" + i11 + " headers=" + h + " endStream=" + z10);
                }
                if (op.j.this.M != Integer.MAX_VALUE) {
                    long j10 = 0;
                    for (int i12 = 0; i12 < h.size(); i12++) {
                        pp.d dVar2 = (pp.d) h.get(i12);
                        j10 += dVar2.f27903b.i() + dVar2.f27902a.i() + 32;
                    }
                    int min = (int) Math.min(j10, 2147483647L);
                    int i13 = op.j.this.M;
                    if (min > i13) {
                        l0 l0Var2 = l0.f23505k;
                        Locale locale = Locale.US;
                        Object[] objArr = new Object[3];
                        if (z10) {
                            str = "trailer";
                        } else {
                            str = "header";
                        }
                        objArr[0] = str;
                        objArr[1] = Integer.valueOf(i13);
                        objArr[2] = Integer.valueOf(min);
                        l0Var = l0Var2.h(String.format(locale, "Response %s metadata larger than %d: %d", objArr));
                    }
                }
                synchronized (op.j.this.f26835k) {
                    try {
                        op.i iVar = (op.i) op.j.this.f26838n.get(Integer.valueOf(i11));
                        if (iVar == null) {
                            if (op.j.this.o(i11)) {
                                op.j.this.f26833i.Z(i11, pp.a.STREAM_CLOSED);
                            } else {
                                z11 = true;
                            }
                        } else if (l0Var == null) {
                            aq.c cVar = iVar.f26818t.J;
                            aq.b.f6223a.getClass();
                            iVar.f26818t.q(h, z10);
                        } else {
                            if (!z10) {
                                op.j.this.f26833i.Z(i11, pp.a.CANCEL);
                            }
                            iVar.f26818t.i(new f0(), l0Var, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    op.j.i(op.j.this, pp.a.PROTOCOL_ERROR, "Received header for unknown stream: " + i11);
                    return;
                }
                return;
            }
            g.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }

        public final void M(b.a aVar, int i10, byte b9, int i11) {
            boolean z10;
            b1 b1Var;
            if (i10 == 8) {
                if (i11 == 0) {
                    int readInt = this.f27931a.readInt();
                    int readInt2 = this.f27931a.readInt();
                    if ((b9 & 1) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    j.d dVar = (j.d) aVar;
                    long j10 = (readInt << 32) | (readInt2 & 4294967295L);
                    dVar.f26855a.d(k.a.INBOUND, j10);
                    if (!z10) {
                        synchronized (op.j.this.f26835k) {
                            op.j.this.f26833i.g(readInt, readInt2, true);
                        }
                        return;
                    }
                    synchronized (op.j.this.f26835k) {
                        op.j jVar = op.j.this;
                        b1Var = jVar.f26847x;
                        if (b1Var != null) {
                            long j11 = b1Var.f24661a;
                            if (j11 == j10) {
                                jVar.f26847x = null;
                            } else {
                                op.j.T.log(Level.WARNING, String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(j11), Long.valueOf(j10)));
                            }
                        } else {
                            op.j.T.warning("Received unexpected ping ack. No ping outstanding");
                        }
                        b1Var = null;
                    }
                    if (b1Var != null) {
                        synchronized (b1Var) {
                            if (!b1Var.f24664d) {
                                b1Var.f24664d = true;
                                long a10 = b1Var.f24662b.a(TimeUnit.NANOSECONDS);
                                b1Var.f24666f = a10;
                                LinkedHashMap linkedHashMap = b1Var.f24663c;
                                b1Var.f24663c = null;
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    try {
                                        ((Executor) entry.getValue()).execute(new z0((u.a) entry.getKey(), a10));
                                    } catch (Throwable th2) {
                                        b1.f24660g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                g.d("TYPE_PING streamId != 0", new Object[0]);
                throw null;
            }
            g.d("TYPE_PING length != 8: %s", Integer.valueOf(i10));
            throw null;
        }

        public final boolean a(b.a aVar) {
            boolean z10;
            boolean z11;
            short s10;
            op.i iVar;
            try {
                this.f27931a.x0(9L);
                mt.j jVar = this.f27931a;
                int readByte = (jVar.readByte() & 255) | ((jVar.readByte() & 255) << 16) | ((jVar.readByte() & 255) << 8);
                if (readByte >= 0 && readByte <= 16384) {
                    byte readByte2 = (byte) (this.f27931a.readByte() & 255);
                    byte readByte3 = (byte) (this.f27931a.readByte() & 255);
                    int readInt = this.f27931a.readInt() & a.e.API_PRIORITY_OTHER;
                    Logger logger = g.f27920a;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(b.a(true, readInt, readByte, readByte2, readByte3));
                    }
                    switch (readByte2) {
                        case 0:
                            if ((readByte3 & 1) != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((readByte3 & 32) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                if ((readByte3 & 8) != 0) {
                                    s10 = (short) (this.f27931a.readByte() & 255);
                                } else {
                                    s10 = 0;
                                }
                                int c10 = g.c(readByte, readByte3, s10);
                                mt.j jVar2 = this.f27931a;
                                j.d dVar = (j.d) aVar;
                                dVar.f26855a.b(k.a.INBOUND, readInt, jVar2.d(), c10, z10);
                                op.j jVar3 = op.j.this;
                                synchronized (jVar3.f26835k) {
                                    iVar = (op.i) jVar3.f26838n.get(Integer.valueOf(readInt));
                                }
                                if (iVar == null) {
                                    if (op.j.this.o(readInt)) {
                                        synchronized (op.j.this.f26835k) {
                                            op.j.this.f26833i.Z(readInt, pp.a.STREAM_CLOSED);
                                        }
                                        jVar2.skip(c10);
                                    } else {
                                        op.j.i(op.j.this, pp.a.PROTOCOL_ERROR, "Received data for unknown stream: " + readInt);
                                        this.f27931a.skip(s10);
                                        return true;
                                    }
                                } else {
                                    long j10 = c10;
                                    jVar2.x0(j10);
                                    mt.g gVar = new mt.g();
                                    gVar.A(jVar2.d(), j10);
                                    aq.c cVar = iVar.f26818t.J;
                                    aq.b.f6223a.getClass();
                                    synchronized (op.j.this.f26835k) {
                                        iVar.f26818t.p(readByte - c10, gVar, z10);
                                    }
                                }
                                op.j jVar4 = op.j.this;
                                int i10 = jVar4.f26843s + readByte;
                                jVar4.f26843s = i10;
                                if (i10 >= jVar4.f26831f * 0.5f) {
                                    synchronized (jVar4.f26835k) {
                                        op.j.this.f26833i.f(0, r6.f26843s);
                                    }
                                    op.j.this.f26843s = 0;
                                }
                                this.f27931a.skip(s10);
                                return true;
                            }
                            g.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                            throw null;
                        case 1:
                            C(aVar, readByte, readByte3, readInt);
                            return true;
                        case 2:
                            if (readByte == 5) {
                                if (readInt != 0) {
                                    mt.j jVar5 = this.f27931a;
                                    jVar5.readInt();
                                    jVar5.readByte();
                                    aVar.getClass();
                                    return true;
                                }
                                g.d("TYPE_PRIORITY streamId == 0", new Object[0]);
                                throw null;
                            }
                            g.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(readByte));
                            throw null;
                        case 3:
                            e0(aVar, readByte, readInt);
                            return true;
                        case 4:
                            h0(aVar, readByte, readByte3, readInt);
                            return true;
                        case 5:
                            d0(aVar, readByte, readByte3, readInt);
                            return true;
                        case 6:
                            M(aVar, readByte, readByte3, readInt);
                            return true;
                        case 7:
                            if (readByte >= 8) {
                                if (readInt == 0) {
                                    mt.j jVar6 = this.f27931a;
                                    int readInt2 = jVar6.readInt();
                                    int readInt3 = jVar6.readInt();
                                    int i11 = readByte - 8;
                                    pp.a fromHttp2 = pp.a.fromHttp2(readInt3);
                                    if (fromHttp2 != null) {
                                        mt.k kVar = mt.k.f23745d;
                                        if (i11 > 0) {
                                            kVar = jVar6.m(i11);
                                        }
                                        j.d dVar2 = (j.d) aVar;
                                        dVar2.f26855a.c(k.a.INBOUND, readInt2, fromHttp2, kVar);
                                        pp.a aVar2 = pp.a.ENHANCE_YOUR_CALM;
                                        op.j jVar7 = op.j.this;
                                        if (fromHttp2 == aVar2) {
                                            String s11 = kVar.s();
                                            op.j.T.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", dVar2, s11));
                                            if ("too_many_pings".equals(s11)) {
                                                jVar7.L.run();
                                            }
                                        }
                                        l0 b9 = v0.g.statusForCode(fromHttp2.httpCode).b("Received Goaway");
                                        if (kVar.i() > 0) {
                                            b9 = b9.b(kVar.s());
                                        }
                                        Map<pp.a, l0> map = op.j.S;
                                        jVar7.s(readInt2, null, b9);
                                        return true;
                                    }
                                    g.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt3));
                                    throw null;
                                }
                                g.d("TYPE_GOAWAY streamId != 0", new Object[0]);
                                throw null;
                            }
                            g.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(readByte));
                            throw null;
                        case 8:
                            i0(aVar, readByte, readInt);
                            return true;
                        default:
                            this.f27931a.skip(readByte);
                            return true;
                    }
                }
                g.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(readByte));
                throw null;
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f27931a.close();
        }

        public final void d0(b.a aVar, int i10, byte b9, int i11) {
            short s10 = 0;
            if (i11 != 0) {
                if ((b9 & 8) != 0) {
                    s10 = (short) (this.f27931a.readByte() & 255);
                }
                int readInt = this.f27931a.readInt() & a.e.API_PRIORITY_OTHER;
                ArrayList h = h(g.c(i10 - 4, b9, s10), s10, b9, i11);
                j.d dVar = (j.d) aVar;
                op.k kVar = dVar.f26855a;
                k.a aVar2 = k.a.INBOUND;
                if (kVar.a()) {
                    kVar.f26859a.log(kVar.f26860b, aVar2 + " PUSH_PROMISE: streamId=" + i11 + " promisedStreamId=" + readInt + " headers=" + h);
                }
                synchronized (op.j.this.f26835k) {
                    op.j.this.f26833i.Z(i11, pp.a.PROTOCOL_ERROR);
                }
                return;
            }
            g.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }

        public final void e0(b.a aVar, int i10, int i11) {
            boolean z10;
            t.a aVar2;
            if (i10 == 4) {
                if (i11 != 0) {
                    int readInt = this.f27931a.readInt();
                    pp.a fromHttp2 = pp.a.fromHttp2(readInt);
                    if (fromHttp2 != null) {
                        j.d dVar = (j.d) aVar;
                        dVar.f26855a.e(k.a.INBOUND, i11, fromHttp2);
                        l0 b9 = op.j.w(fromHttp2).b("Rst Stream");
                        l0.a aVar3 = b9.f23511a;
                        if (aVar3 != l0.a.CANCELLED && aVar3 != l0.a.DEADLINE_EXCEEDED) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        synchronized (op.j.this.f26835k) {
                            op.i iVar = (op.i) op.j.this.f26838n.get(Integer.valueOf(i11));
                            if (iVar != null) {
                                aq.c cVar = iVar.f26818t.J;
                                aq.b.f6223a.getClass();
                                op.j jVar = op.j.this;
                                if (fromHttp2 == pp.a.REFUSED_STREAM) {
                                    aVar2 = t.a.REFUSED;
                                } else {
                                    aVar2 = t.a.PROCESSED;
                                }
                                jVar.l(i11, b9, aVar2, z10, null, null);
                            }
                        }
                        return;
                    }
                    g.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
                    throw null;
                }
                g.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
                throw null;
            }
            g.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i10));
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ee, code lost:
        
            throw new java.io.IOException("Invalid dynamic table size update " + r3.f27911d);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final ArrayList h(int i10, short s10, byte b9, int i11) {
            int e10;
            a aVar = this.f27932b;
            aVar.f27926e = i10;
            aVar.f27923b = i10;
            aVar.f27927f = s10;
            aVar.f27924c = b9;
            aVar.f27925d = i11;
            while (true) {
                f.a aVar2 = this.f27933c;
                x xVar = aVar2.f27909b;
                boolean z10 = xVar.z();
                ArrayList arrayList = aVar2.f27908a;
                if (!z10) {
                    int readByte = xVar.readByte() & 255;
                    if (readByte != 128) {
                        boolean z11 = false;
                        if ((readByte & 128) == 128) {
                            e10 = aVar2.e(readByte, ModuleDescriptor.MODULE_VERSION) - 1;
                            if (e10 >= 0 && e10 <= f.f27906b.length - 1) {
                                z11 = true;
                            }
                            if (z11) {
                                arrayList.add(f.f27906b[e10]);
                            } else {
                                int length = aVar2.f27913f + 1 + (e10 - f.f27906b.length);
                                if (length < 0) {
                                    break;
                                }
                                pp.d[] dVarArr = aVar2.f27912e;
                                if (length > dVarArr.length - 1) {
                                    break;
                                }
                                arrayList.add(dVarArr[length]);
                            }
                        } else if (readByte == 64) {
                            mt.k d5 = aVar2.d();
                            f.a(d5);
                            aVar2.c(new pp.d(d5, aVar2.d()));
                        } else if ((readByte & 64) == 64) {
                            aVar2.c(new pp.d(aVar2.b(aVar2.e(readByte, 63) - 1), aVar2.d()));
                        } else if ((readByte & 32) == 32) {
                            int e11 = aVar2.e(readByte, 31);
                            aVar2.f27911d = e11;
                            if (e11 < 0 || e11 > aVar2.f27910c) {
                                break;
                            }
                            int i12 = aVar2.h;
                            if (e11 < i12) {
                                if (e11 == 0) {
                                    Arrays.fill(aVar2.f27912e, (Object) null);
                                    aVar2.f27913f = aVar2.f27912e.length - 1;
                                    aVar2.f27914g = 0;
                                    aVar2.h = 0;
                                } else {
                                    aVar2.a(i12 - e11);
                                }
                            }
                        } else if (readByte != 16 && readByte != 0) {
                            arrayList.add(new pp.d(aVar2.b(aVar2.e(readByte, 15) - 1), aVar2.d()));
                        } else {
                            mt.k d10 = aVar2.d();
                            f.a(d10);
                            arrayList.add(new pp.d(d10, aVar2.d()));
                        }
                    } else {
                        throw new IOException("index == 0");
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList.clear();
                    return arrayList2;
                }
            }
            throw new IOException("Header index too large " + (e10 + 1));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
        
            pp.g.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", java.lang.Integer.valueOf(r6));
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
        
            throw null;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0030. Please report as an issue. */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h0(b.a aVar, int i10, byte b9, int i11) {
            boolean z10;
            int i12;
            int i13;
            if (i11 == 0) {
                if ((b9 & 1) != 0) {
                    if (i10 == 0) {
                        aVar.getClass();
                        return;
                    } else {
                        g.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                        throw null;
                    }
                }
                if (i10 % 6 == 0) {
                    i iVar = new i();
                    int i14 = 0;
                    while (true) {
                        short s10 = 7;
                        if (i14 < i10) {
                            short readShort = this.f27931a.readShort();
                            int readInt = this.f27931a.readInt();
                            switch (readShort) {
                                case 1:
                                case 6:
                                    s10 = readShort;
                                    iVar.b(s10, readInt);
                                    i14 += 6;
                                case 2:
                                    if (readInt != 0 && readInt != 1) {
                                        g.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                        throw null;
                                    }
                                    s10 = readShort;
                                    iVar.b(s10, readInt);
                                    i14 += 6;
                                case 3:
                                    s10 = 4;
                                    iVar.b(s10, readInt);
                                    i14 += 6;
                                case 4:
                                    if (readInt < 0) {
                                        g.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                        throw null;
                                    }
                                    iVar.b(s10, readInt);
                                    i14 += 6;
                                case 5:
                                    if (readInt < 16384 || readInt > 16777215) {
                                    }
                                    s10 = readShort;
                                    iVar.b(s10, readInt);
                                    i14 += 6;
                                    break;
                                default:
                                    i14 += 6;
                            }
                        } else {
                            j.d dVar = (j.d) aVar;
                            dVar.f26855a.f(k.a.INBOUND, iVar);
                            synchronized (op.j.this.f26835k) {
                                if (iVar.a(4)) {
                                    op.j.this.D = iVar.f27948b[4];
                                }
                                if (iVar.a(7)) {
                                    z10 = op.j.this.f26834j.b(iVar.f27948b[7]);
                                } else {
                                    z10 = false;
                                }
                                if (dVar.f26857c) {
                                    op.j jVar = op.j.this;
                                    jVar.u = jVar.h.a(jVar.u);
                                    op.j.this.h.b();
                                    dVar.f26857c = false;
                                }
                                op.j.this.f26833i.q(iVar);
                                if (z10) {
                                    op.j.this.f26834j.d();
                                }
                                op.j.this.t();
                            }
                            int i15 = iVar.f27947a;
                            if ((i15 & 2) != 0) {
                                i12 = iVar.f27948b[1];
                            } else {
                                i12 = -1;
                            }
                            if (i12 >= 0) {
                                f.a aVar2 = this.f27933c;
                                if ((i15 & 2) != 0) {
                                    i13 = iVar.f27948b[1];
                                } else {
                                    i13 = -1;
                                }
                                aVar2.f27910c = i13;
                                aVar2.f27911d = i13;
                                int i16 = aVar2.h;
                                if (i13 < i16) {
                                    if (i13 == 0) {
                                        Arrays.fill(aVar2.f27912e, (Object) null);
                                        aVar2.f27913f = aVar2.f27912e.length - 1;
                                        aVar2.f27914g = 0;
                                        aVar2.h = 0;
                                        return;
                                    }
                                    aVar2.a(i16 - i13);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    g.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i10));
                    throw null;
                }
            } else {
                g.d("TYPE_SETTINGS streamId != 0", new Object[0]);
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void i0(b.a aVar, int i10, int i11) {
            q.b bVar;
            boolean z10 = true;
            if (i10 == 4) {
                long readInt = this.f27931a.readInt() & 2147483647L;
                if (readInt != 0) {
                    j.d dVar = (j.d) aVar;
                    dVar.f26855a.g(k.a.INBOUND, i11, readInt);
                    if (readInt == 0) {
                        if (i11 == 0) {
                            op.j.i(op.j.this, pp.a.PROTOCOL_ERROR, "Received 0 flow control window increment.");
                            return;
                        } else {
                            op.j.this.l(i11, l0.f23507m.h("Received 0 flow control window increment."), t.a.PROCESSED, false, pp.a.PROTOCOL_ERROR, null);
                            return;
                        }
                    }
                    synchronized (op.j.this.f26835k) {
                        try {
                            if (i11 == 0) {
                                op.j.this.f26834j.c(null, (int) readInt);
                                return;
                            }
                            op.i iVar = (op.i) op.j.this.f26838n.get(Integer.valueOf(i11));
                            if (iVar != null) {
                                q qVar = op.j.this.f26834j;
                                i.b bVar2 = iVar.f26818t;
                                synchronized (bVar2.f26823x) {
                                    bVar = bVar2.K;
                                }
                                qVar.c(bVar, (int) readInt);
                            } else if (!op.j.this.o(i11)) {
                                if (!z10) {
                                    op.j.i(op.j.this, pp.a.PROTOCOL_ERROR, "Received window_update for unknown stream: " + i11);
                                    return;
                                }
                                return;
                            }
                            z10 = false;
                            if (!z10) {
                            }
                        } finally {
                        }
                    }
                } else {
                    g.d("windowSizeIncrement was 0", new Object[0]);
                    throw null;
                }
            } else {
                g.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i10));
                throw null;
            }
        }
    }

    /* compiled from: Http2.java */
    /* loaded from: classes2.dex */
    public static final class d implements pp.c {

        /* renamed from: a, reason: collision with root package name */
        public final mt.i f27934a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f27935b = true;

        /* renamed from: c, reason: collision with root package name */
        public final mt.g f27936c;

        /* renamed from: d, reason: collision with root package name */
        public final f.b f27937d;

        /* renamed from: e, reason: collision with root package name */
        public int f27938e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f27939f;

        public d(w wVar) {
            this.f27934a = wVar;
            mt.g gVar = new mt.g();
            this.f27936c = gVar;
            this.f27937d = new f.b(gVar);
            this.f27938e = 16384;
        }

        @Override // pp.c
        public final synchronized void B() {
            if (!this.f27939f) {
                if (!this.f27935b) {
                    return;
                }
                Logger logger = g.f27920a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(String.format(">> CONNECTION %s", g.f27921b.j()));
                }
                this.f27934a.write(g.f27921b.r());
                this.f27934a.flush();
                return;
            }
            throw new IOException("closed");
        }

        @Override // pp.c
        public final synchronized void E(boolean z10, int i10, List list) {
            if (!this.f27939f) {
                h(i10, list, z10);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void Z(int i10, pp.a aVar) {
            if (!this.f27939f) {
                if (aVar.httpCode != -1) {
                    a(i10, 4, (byte) 3, (byte) 0);
                    this.f27934a.writeInt(aVar.httpCode);
                    this.f27934a.flush();
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IOException("closed");
            }
        }

        public final void a(int i10, int i11, byte b9, byte b10) {
            Logger logger = g.f27920a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(b.a(false, i10, i11, b9, b10));
            }
            int i12 = this.f27938e;
            if (i11 <= i12) {
                if ((Integer.MIN_VALUE & i10) == 0) {
                    mt.i iVar = this.f27934a;
                    iVar.writeByte((i11 >>> 16) & 255);
                    iVar.writeByte((i11 >>> 8) & 255);
                    iVar.writeByte(i11 & 255);
                    iVar.writeByte(b9 & 255);
                    iVar.writeByte(b10 & 255);
                    iVar.writeInt(i10 & a.e.API_PRIORITY_OTHER);
                    return;
                }
                throw new IllegalArgumentException(String.format(Locale.US, "reserved bit set: %s", Integer.valueOf(i10)));
            }
            throw new IllegalArgumentException(String.format(Locale.US, "FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i12), Integer.valueOf(i11)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            this.f27939f = true;
            this.f27934a.close();
        }

        @Override // pp.c
        public final synchronized void f(int i10, long j10) {
            if (!this.f27939f) {
                if (j10 != 0 && j10 <= 2147483647L) {
                    a(i10, 4, (byte) 8, (byte) 0);
                    this.f27934a.writeInt((int) j10);
                    this.f27934a.flush();
                } else {
                    throw new IllegalArgumentException(String.format(Locale.US, "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j10)));
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void flush() {
            if (!this.f27939f) {
                this.f27934a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void g(int i10, int i11, boolean z10) {
            byte b9;
            if (!this.f27939f) {
                if (z10) {
                    b9 = 1;
                } else {
                    b9 = 0;
                }
                a(0, 8, (byte) 6, b9);
                this.f27934a.writeInt(i10);
                this.f27934a.writeInt(i11);
                this.f27934a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(int i10, List list, boolean z10) {
            byte b9;
            byte b10;
            int i11;
            int i12;
            if (!this.f27939f) {
                f.b bVar = this.f27937d;
                bVar.getClass();
                int size = list.size();
                int i13 = 0;
                while (true) {
                    int i14 = 1;
                    if (i13 >= size) {
                        break;
                    }
                    pp.d dVar = (pp.d) list.get(i13);
                    mt.k q10 = dVar.f27902a.q();
                    Integer num = f.f27907c.get(q10);
                    mt.k kVar = dVar.f27903b;
                    if (num != null) {
                        i11 = num.intValue() + 1;
                        if (i11 >= 2 && i11 <= 7) {
                            pp.d[] dVarArr = f.f27906b;
                            if (!dVarArr[i11 - 1].f27903b.equals(kVar)) {
                                if (dVarArr[i11].f27903b.equals(kVar)) {
                                    i12 = i11 + 1;
                                    if (i12 == -1) {
                                        int i15 = bVar.f27918d;
                                        while (true) {
                                            i15 += i14;
                                            pp.d[] dVarArr2 = bVar.f27916b;
                                            if (i15 >= dVarArr2.length) {
                                                break;
                                            }
                                            if (dVarArr2[i15].f27902a.equals(q10)) {
                                                if (bVar.f27916b[i15].f27903b.equals(kVar)) {
                                                    i12 = f.f27906b.length + (i15 - bVar.f27918d);
                                                    break;
                                                } else if (i11 == -1) {
                                                    i11 = (i15 - bVar.f27918d) + f.f27906b.length;
                                                }
                                            }
                                            i14 = 1;
                                        }
                                    }
                                    if (i12 != -1) {
                                        bVar.c(i12, ModuleDescriptor.MODULE_VERSION, 128);
                                    } else if (i11 == -1) {
                                        bVar.f27915a.N0(64);
                                        bVar.b(q10);
                                        bVar.b(kVar);
                                        bVar.a(dVar);
                                    } else {
                                        mt.k prefix = f.f27905a;
                                        q10.getClass();
                                        Intrinsics.checkNotNullParameter(prefix, "prefix");
                                        if (q10.p(prefix, prefix.i()) && !pp.d.h.equals(q10)) {
                                            bVar.c(i11, 15, 0);
                                            bVar.b(kVar);
                                        } else {
                                            bVar.c(i11, 63, 64);
                                            bVar.b(kVar);
                                            bVar.a(dVar);
                                        }
                                    }
                                    i13++;
                                }
                            }
                        }
                        i12 = -1;
                        if (i12 == -1) {
                        }
                        if (i12 != -1) {
                        }
                        i13++;
                    } else {
                        i11 = -1;
                    }
                    i12 = i11;
                    if (i12 == -1) {
                    }
                    if (i12 != -1) {
                    }
                    i13++;
                }
                mt.g gVar = this.f27936c;
                long j10 = gVar.f23741b;
                int min = (int) Math.min(this.f27938e, j10);
                long j11 = min;
                if (j10 == j11) {
                    b9 = 4;
                } else {
                    b9 = 0;
                }
                if (z10) {
                    b9 = (byte) (b9 | 1);
                }
                a(i10, min, (byte) 1, b9);
                mt.i iVar = this.f27934a;
                iVar.A(gVar, j11);
                if (j10 > j11) {
                    long j12 = j10 - j11;
                    while (j12 > 0) {
                        int min2 = (int) Math.min(this.f27938e, j12);
                        long j13 = min2;
                        j12 -= j13;
                        if (j12 == 0) {
                            b10 = 4;
                        } else {
                            b10 = 0;
                        }
                        a(i10, min2, (byte) 9, b10);
                        iVar.A(gVar, j13);
                    }
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // pp.c
        public final synchronized void q(i iVar) {
            if (!this.f27939f) {
                int i10 = this.f27938e;
                if ((iVar.f27947a & 32) != 0) {
                    i10 = iVar.f27948b[5];
                }
                this.f27938e = i10;
                a(0, 0, (byte) 4, (byte) 1);
                this.f27934a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void r0(i iVar) {
            int i10;
            if (!this.f27939f) {
                a(0, Integer.bitCount(iVar.f27947a) * 6, (byte) 4, (byte) 0);
                for (int i11 = 0; i11 < 10; i11++) {
                    if (iVar.a(i11)) {
                        if (i11 == 4) {
                            i10 = 3;
                        } else if (i11 == 7) {
                            i10 = 4;
                        } else {
                            i10 = i11;
                        }
                        this.f27934a.writeShort(i10);
                        this.f27934a.writeInt(iVar.f27948b[i11]);
                    }
                }
                this.f27934a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void v(pp.a aVar, byte[] bArr) {
            if (!this.f27939f) {
                if (aVar.httpCode != -1) {
                    a(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.f27934a.writeInt(0);
                    this.f27934a.writeInt(aVar.httpCode);
                    if (bArr.length > 0) {
                        this.f27934a.write(bArr);
                    }
                    this.f27934a.flush();
                } else {
                    throw new IllegalArgumentException(String.format(Locale.US, "errorCode.httpCode == -1", new Object[0]));
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final synchronized void w(boolean z10, int i10, mt.g gVar, int i11) {
            byte b9;
            if (!this.f27939f) {
                if (z10) {
                    b9 = (byte) 1;
                } else {
                    b9 = 0;
                }
                a(i10, i11, (byte) 0, b9);
                if (i11 > 0) {
                    this.f27934a.A(gVar, i11);
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // pp.c
        public final int w0() {
            return this.f27938e;
        }
    }

    static {
        mt.k kVar = mt.k.f23745d;
        f27921b = k.a.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static int c(int i10, byte b9, short s10) {
        if ((b9 & 8) != 0) {
            i10--;
        }
        if (s10 <= i10) {
            return (short) (i10 - s10);
        }
        d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s10), Integer.valueOf(i10));
        throw null;
    }

    public static void d(String str, Object... objArr) {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    @Override // pp.j
    public final c a(x xVar) {
        return new c(xVar);
    }

    @Override // pp.j
    public final d b(w wVar) {
        return new d(wVar);
    }

    /* compiled from: Http2.java */
    /* loaded from: classes2.dex */
    public static final class a implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final mt.j f27922a;

        /* renamed from: b, reason: collision with root package name */
        public int f27923b;

        /* renamed from: c, reason: collision with root package name */
        public byte f27924c;

        /* renamed from: d, reason: collision with root package name */
        public int f27925d;

        /* renamed from: e, reason: collision with root package name */
        public int f27926e;

        /* renamed from: f, reason: collision with root package name */
        public short f27927f;

        public a(x xVar) {
            this.f27922a = xVar;
        }

        @Override // mt.d0
        public final long N(mt.g gVar, long j10) {
            int i10;
            int readInt;
            do {
                int i11 = this.f27926e;
                mt.j jVar = this.f27922a;
                if (i11 == 0) {
                    jVar.skip(this.f27927f);
                    this.f27927f = (short) 0;
                    if ((this.f27924c & 4) != 0) {
                        return -1L;
                    }
                    i10 = this.f27925d;
                    Logger logger = g.f27920a;
                    int readByte = ((jVar.readByte() & 255) << 16) | ((jVar.readByte() & 255) << 8) | (jVar.readByte() & 255);
                    this.f27926e = readByte;
                    this.f27923b = readByte;
                    byte readByte2 = (byte) (jVar.readByte() & 255);
                    this.f27924c = (byte) (jVar.readByte() & 255);
                    Logger logger2 = g.f27920a;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine(b.a(true, this.f27925d, this.f27923b, readByte2, this.f27924c));
                    }
                    readInt = jVar.readInt() & a.e.API_PRIORITY_OTHER;
                    this.f27925d = readInt;
                    if (readByte2 != 9) {
                        g.d("%s != TYPE_CONTINUATION", Byte.valueOf(readByte2));
                        throw null;
                    }
                } else {
                    long N = jVar.N(gVar, Math.min(j10, i11));
                    if (N == -1) {
                        return -1L;
                    }
                    this.f27926e -= (int) N;
                    return N;
                }
            } while (readInt == i10);
            g.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // mt.d0
        public final e0 e() {
            return this.f27922a.e();
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
