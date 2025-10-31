package okhttp3;

import a0.f;
import bs.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: ConnectionSpec.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ConnectionSpec {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ConnectionSpec f25976e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final ConnectionSpec f25977f;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25978a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25979b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f25980c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f25981d;

    /* compiled from: ConnectionSpec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
        CipherSuite cipherSuite = CipherSuite.f25971r;
        CipherSuite cipherSuite2 = CipherSuite.f25972s;
        CipherSuite cipherSuite3 = CipherSuite.f25973t;
        CipherSuite cipherSuite4 = CipherSuite.f25965l;
        CipherSuite cipherSuite5 = CipherSuite.f25967n;
        CipherSuite cipherSuite6 = CipherSuite.f25966m;
        CipherSuite cipherSuite7 = CipherSuite.f25968o;
        CipherSuite cipherSuite8 = CipherSuite.f25970q;
        CipherSuite cipherSuite9 = CipherSuite.f25969p;
        CipherSuite[] cipherSuiteArr = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9};
        CipherSuite[] cipherSuiteArr2 = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9, CipherSuite.f25963j, CipherSuite.f25964k, CipherSuite.h, CipherSuite.f25962i, CipherSuite.f25960f, CipherSuite.f25961g, CipherSuite.f25959e};
        Builder builder = new Builder(true);
        builder.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr, 9));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        builder.f(tlsVersion, tlsVersion2);
        builder.d();
        builder.a();
        Builder builder2 = new Builder(true);
        builder2.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, 16));
        builder2.f(tlsVersion, tlsVersion2);
        builder2.d();
        f25976e = builder2.a();
        Builder builder3 = new Builder(true);
        builder3.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, 16));
        builder3.f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        builder3.d();
        builder3.a();
        f25977f = new Builder(false).a();
    }

    public ConnectionSpec(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f25978a = z10;
        this.f25979b = z11;
        this.f25980c = strArr;
        this.f25981d = strArr2;
    }

    public final List<CipherSuite> a() {
        String[] strArr = this.f25980c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(CipherSuite.f25956b.b(str));
        }
        return z.M(arrayList);
    }

    public final boolean b(@NotNull SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.f25978a) {
            return false;
        }
        String[] strArr = this.f25981d;
        if (strArr != null && !Util.i(strArr, socket.getEnabledProtocols(), a.b())) {
            return false;
        }
        String[] strArr2 = this.f25980c;
        if (strArr2 != null) {
            String[] enabledCipherSuites = socket.getEnabledCipherSuites();
            CipherSuite.f25956b.getClass();
            if (!Util.i(strArr2, enabledCipherSuites, CipherSuite.f25957c)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final List<TlsVersion> c() {
        String[] strArr = this.f25981d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.Companion.getClass();
            arrayList.add(TlsVersion.Companion.a(str));
        }
        return z.M(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z10 = connectionSpec.f25978a;
        boolean z11 = this.f25978a;
        if (z11 != z10) {
            return false;
        }
        if (z11 && (!Arrays.equals(this.f25980c, connectionSpec.f25980c) || !Arrays.equals(this.f25981d, connectionSpec.f25981d) || this.f25979b != connectionSpec.f25979b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        if (this.f25978a) {
            int i10 = 0;
            String[] strArr = this.f25980c;
            if (strArr == null) {
                hashCode = 0;
            } else {
                hashCode = Arrays.hashCode(strArr);
            }
            int i11 = (527 + hashCode) * 31;
            String[] strArr2 = this.f25981d;
            if (strArr2 != null) {
                i10 = Arrays.hashCode(strArr2);
            }
            return ((i11 + i10) * 31) + (!this.f25979b ? 1 : 0);
        }
        return 17;
    }

    @NotNull
    public final String toString() {
        if (!this.f25978a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append((Object) Objects.toString(a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append((Object) Objects.toString(c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return f.l(sb2, this.f25979b, ')');
    }

    /* compiled from: ConnectionSpec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f25982a;

        /* renamed from: b, reason: collision with root package name */
        public String[] f25983b;

        /* renamed from: c, reason: collision with root package name */
        public String[] f25984c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25985d;

        public Builder(boolean z10) {
            this.f25982a = z10;
        }

        @NotNull
        public final ConnectionSpec a() {
            return new ConnectionSpec(this.f25982a, this.f25985d, this.f25983b, this.f25984c);
        }

        @NotNull
        public final void b(@NotNull String... cipherSuites) {
            boolean z10;
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (this.f25982a) {
                if (cipherSuites.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    this.f25983b = (String[]) cipherSuites.clone();
                    return;
                }
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        @NotNull
        public final void c(@NotNull CipherSuite... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (this.f25982a) {
                ArrayList arrayList = new ArrayList(cipherSuites.length);
                for (CipherSuite cipherSuite : cipherSuites) {
                    arrayList.add(cipherSuite.f25974a);
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    b((String[]) Arrays.copyOf(strArr, strArr.length));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        @NotNull
        public final void d() {
            if (this.f25982a) {
                this.f25985d = true;
                return;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        @NotNull
        public final void e(@NotNull String... tlsVersions) {
            boolean z10;
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (this.f25982a) {
                if (tlsVersions.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    this.f25984c = (String[]) tlsVersions.clone();
                    return;
                }
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        @NotNull
        public final void f(@NotNull TlsVersion... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (this.f25982a) {
                ArrayList arrayList = new ArrayList(tlsVersions.length);
                for (TlsVersion tlsVersion : tlsVersions) {
                    arrayList.add(tlsVersion.javaName());
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    e((String[]) Arrays.copyOf(strArr, strArr.length));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        public Builder(@NotNull ConnectionSpec connectionSpec) {
            Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.f25982a = connectionSpec.f25978a;
            this.f25983b = connectionSpec.f25980c;
            this.f25984c = connectionSpec.f25981d;
            this.f25985d = connectionSpec.f25979b;
        }
    }
}
