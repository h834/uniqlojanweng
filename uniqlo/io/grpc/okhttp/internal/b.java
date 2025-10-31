package io.grpc.okhttp.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: ConnectionSpec.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f17258e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f17259a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f17260b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f17261c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f17262d;

    static {
        io.grpc.okhttp.internal.a[] aVarArr = {io.grpc.okhttp.internal.a.TLS_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_128_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_256_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        a aVar = new a(true);
        aVar.a(aVarArr);
        l lVar = l.TLS_1_3;
        l lVar2 = l.TLS_1_2;
        aVar.b(lVar, lVar2);
        aVar.f17266d = true;
        b bVar = new b(aVar);
        f17258e = bVar;
        a aVar2 = new a(bVar);
        aVar2.b(lVar, lVar2, l.TLS_1_1, l.TLS_1_0);
        if (aVar2.f17263a) {
            aVar2.f17266d = true;
            new b(aVar2);
            new b(new a(false));
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public b(a aVar) {
        this.f17259a = aVar.f17263a;
        this.f17260b = aVar.f17264b;
        this.f17261c = aVar.f17265c;
        this.f17262d = aVar.f17266d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        b bVar = (b) obj;
        boolean z10 = bVar.f17259a;
        boolean z11 = this.f17259a;
        if (z11 != z10) {
            return false;
        }
        if (z11 && (!Arrays.equals(this.f17260b, bVar.f17260b) || !Arrays.equals(this.f17261c, bVar.f17261c) || this.f17262d != bVar.f17262d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f17259a) {
            return ((((527 + Arrays.hashCode(this.f17260b)) * 31) + Arrays.hashCode(this.f17261c)) * 31) + (!this.f17262d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List unmodifiableList;
        String obj;
        if (this.f17259a) {
            String[] strArr = this.f17260b;
            if (strArr == null) {
                unmodifiableList = null;
            } else {
                io.grpc.okhttp.internal.a[] aVarArr = new io.grpc.okhttp.internal.a[strArr.length];
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    aVarArr[i10] = io.grpc.okhttp.internal.a.forJavaName(strArr[i10]);
                }
                String[] strArr2 = m.f17298a;
                unmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) aVarArr.clone()));
            }
            if (unmodifiableList == null) {
                obj = "[use default]";
            } else {
                obj = unmodifiableList.toString();
            }
            StringBuilder o10 = a0.f.o("ConnectionSpec(cipherSuites=", obj, ", tlsVersions=");
            String[] strArr3 = this.f17261c;
            l[] lVarArr = new l[strArr3.length];
            for (int i11 = 0; i11 < strArr3.length; i11++) {
                lVarArr[i11] = l.forJavaName(strArr3[i11]);
            }
            String[] strArr4 = m.f17298a;
            o10.append(Collections.unmodifiableList(Arrays.asList((Object[]) lVarArr.clone())));
            o10.append(", supportsTlsExtensions=");
            return a0.f.m(o10, this.f17262d, ")");
        }
        return "ConnectionSpec()";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f17263a;

        /* renamed from: b, reason: collision with root package name */
        public String[] f17264b;

        /* renamed from: c, reason: collision with root package name */
        public String[] f17265c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f17266d;

        public a(boolean z10) {
            this.f17263a = z10;
        }

        public final void a(io.grpc.okhttp.internal.a... aVarArr) {
            if (this.f17263a) {
                String[] strArr = new String[aVarArr.length];
                for (int i10 = 0; i10 < aVarArr.length; i10++) {
                    strArr[i10] = aVarArr[i10].javaName;
                }
                this.f17264b = strArr;
                return;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final void b(l... lVarArr) {
            if (this.f17263a) {
                if (lVarArr.length != 0) {
                    String[] strArr = new String[lVarArr.length];
                    for (int i10 = 0; i10 < lVarArr.length; i10++) {
                        strArr[i10] = lVarArr[i10].javaName;
                    }
                    this.f17265c = strArr;
                    return;
                }
                throw new IllegalArgumentException("At least one TlsVersion is required");
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a(b bVar) {
            this.f17263a = bVar.f17259a;
            this.f17264b = bVar.f17260b;
            this.f17265c = bVar.f17261c;
            this.f17266d = bVar.f17262d;
        }
    }
}
