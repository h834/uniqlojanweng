package rp;

import ag.x;
import aj.t;
import com.google.android.gms.common.api.a;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.h;
import com.google.protobuf.m;
import com.google.protobuf.n0;
import com.google.protobuf.u;
import com.google.protobuf.v0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import mp.c0;
import mp.g0;
import mp.l0;

/* compiled from: ProtoLiteUtils.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile m f30030a = m.a();

    /* compiled from: ProtoLiteUtils.java */
    /* loaded from: classes2.dex */
    public static final class a<T extends n0> implements g0.a {

        /* renamed from: d, reason: collision with root package name */
        public static final ThreadLocal<Reference<byte[]>> f30031d = new ThreadLocal<>();

        /* renamed from: a, reason: collision with root package name */
        public final v0<T> f30032a;

        /* renamed from: b, reason: collision with root package name */
        public final T f30033b;

        /* renamed from: c, reason: collision with root package name */
        public final int f30034c;

        public a(u uVar) {
            t.t(uVar, "defaultInstance cannot be null");
            this.f30033b = uVar;
            this.f30032a = uVar.y();
            this.f30034c = -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
        @Override // mp.g0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final n0 a(InputStream inputStream) {
            h hVar;
            int i10;
            n0 a10;
            byte[] bArr;
            if ((inputStream instanceof rp.a) && ((rp.a) inputStream).f30028b == this.f30032a) {
                try {
                    n0 n0Var = ((rp.a) inputStream).f30027a;
                    if (n0Var == null) {
                        throw new IllegalStateException("message not available");
                    }
                    return n0Var;
                } catch (IllegalStateException unused) {
                }
            }
            try {
                try {
                    try {
                        if (inputStream instanceof c0) {
                            int available = inputStream.available();
                            if (available > 0 && available <= 4194304) {
                                ThreadLocal<Reference<byte[]>> threadLocal = f30031d;
                                Reference<byte[]> reference = threadLocal.get();
                                if (reference == null || (bArr = reference.get()) == null || bArr.length < available) {
                                    bArr = new byte[available];
                                    threadLocal.set(new WeakReference(bArr));
                                }
                                int i11 = available;
                                while (i11 > 0) {
                                    int read = inputStream.read(bArr, available - i11, i11);
                                    if (read == -1) {
                                        break;
                                    }
                                    i11 -= read;
                                }
                                if (i11 == 0) {
                                    hVar = h.d(bArr, 0, available, false);
                                    if (hVar == null) {
                                        hVar = new h.b(inputStream);
                                    }
                                    hVar.f10394c = a.e.API_PRIORITY_OTHER;
                                    i10 = this.f30034c;
                                    if (i10 >= 0) {
                                        if (i10 >= 0) {
                                            hVar.f10393b = i10;
                                        } else {
                                            throw new IllegalArgumentException(x.f("Recursion limit cannot be negative: ", i10));
                                        }
                                    }
                                    a10 = this.f30032a.a(hVar, b.f30030a);
                                    hVar.a(0);
                                    return a10;
                                }
                                throw new RuntimeException("size inaccurate: " + available + " != " + (available - i11));
                            }
                            if (available == 0) {
                                return this.f30033b;
                            }
                        }
                        hVar.a(0);
                        return a10;
                    } catch (InvalidProtocolBufferException e10) {
                        e10.f10327a = a10;
                        throw e10;
                    }
                    a10 = this.f30032a.a(hVar, b.f30030a);
                } catch (InvalidProtocolBufferException e11) {
                    throw l0.f23507m.h("Invalid protobuf byte sequence").g(e11).a();
                }
                hVar = null;
                if (hVar == null) {
                }
                hVar.f10394c = a.e.API_PRIORITY_OTHER;
                i10 = this.f30034c;
                if (i10 >= 0) {
                }
            } catch (IOException e12) {
                throw new RuntimeException(e12);
            }
        }

        @Override // mp.g0.a
        public final rp.a b(Object obj) {
            return new rp.a((n0) obj, this.f30032a);
        }
    }
}
