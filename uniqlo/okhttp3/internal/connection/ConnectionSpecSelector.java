package okhttp3.internal.connection;

import bs.a;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CipherSuite;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okhttp3.ConnectionSpec;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConnectionSpecSelector.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<ConnectionSpec> f26260a;

    /* renamed from: b, reason: collision with root package name */
    public int f26261b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f26262c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f26263d;

    public ConnectionSpecSelector(@NotNull List<ConnectionSpec> connectionSpecs) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        this.f26260a = connectionSpecs;
    }

    @NotNull
    public final ConnectionSpec a(@NotNull SSLSocket sslSocket) {
        ConnectionSpec connectionSpec;
        boolean z10;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        boolean z11;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i10 = this.f26261b;
        List<ConnectionSpec> list = this.f26260a;
        int size = list.size();
        while (true) {
            if (i10 < size) {
                int i11 = i10 + 1;
                connectionSpec = list.get(i10);
                if (connectionSpec.b(sslSocket)) {
                    this.f26261b = i11;
                    break;
                }
                i10 = i11;
            } else {
                connectionSpec = null;
                break;
            }
        }
        if (connectionSpec != null) {
            int i12 = this.f26261b;
            int size2 = list.size();
            while (true) {
                if (i12 < size2) {
                    int i13 = i12 + 1;
                    if (list.get(i12).b(sslSocket)) {
                        z10 = true;
                        break;
                    }
                    i12 = i13;
                } else {
                    z10 = false;
                    break;
                }
            }
            this.f26262c = z10;
            boolean z12 = this.f26263d;
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            String[] strArr = connectionSpec.f25980c;
            if (strArr != null) {
                String[] enabledCipherSuites = sslSocket.getEnabledCipherSuites();
                Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
                CipherSuite.f25956b.getClass();
                cipherSuitesIntersection = Util.o(enabledCipherSuites, strArr, CipherSuite.f25957c);
            } else {
                cipherSuitesIntersection = sslSocket.getEnabledCipherSuites();
            }
            String[] strArr2 = connectionSpec.f25981d;
            if (strArr2 != null) {
                String[] enabledProtocols = sslSocket.getEnabledProtocols();
                Intrinsics.checkNotNullExpressionValue(enabledProtocols, "sslSocket.enabledProtocols");
                tlsVersionsIntersection = Util.o(enabledProtocols, strArr2, a.b());
            } else {
                tlsVersionsIntersection = sslSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sslSocket.getSupportedCipherSuites();
            Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
            CipherSuite.f25956b.getClass();
            CipherSuite$Companion$ORDER_BY_NAME$1 comparator = CipherSuite.f25957c;
            byte[] bArr = Util.f26162a;
            Intrinsics.checkNotNullParameter(supportedCipherSuites, "<this>");
            Intrinsics.checkNotNullParameter("TLS_FALLBACK_SCSV", "value");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            int length = supportedCipherSuites.length;
            int i14 = 0;
            while (true) {
                if (i14 < length) {
                    if (comparator.compare(supportedCipherSuites[i14], "TLS_FALLBACK_SCSV") == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    }
                    i14++;
                } else {
                    i14 = -1;
                    break;
                }
            }
            if (z12 && i14 != -1) {
                Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
                String value = supportedCipherSuites[i14];
                Intrinsics.checkNotNullExpressionValue(value, "supportedCipherSuites[indexOfFallbackScsv]");
                Intrinsics.checkNotNullParameter(cipherSuitesIntersection, "<this>");
                Intrinsics.checkNotNullParameter(value, "value");
                Object[] copyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
                cipherSuitesIntersection = (String[]) copyOf;
                Intrinsics.checkNotNullParameter(cipherSuitesIntersection, "<this>");
                cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = value;
            }
            ConnectionSpec.Builder builder = new ConnectionSpec.Builder(connectionSpec);
            Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
            builder.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
            Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
            builder.e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
            ConnectionSpec a10 = builder.a();
            if (a10.c() != null) {
                sslSocket.setEnabledProtocols(a10.f25981d);
            }
            if (a10.a() != null) {
                sslSocket.setEnabledCipherSuites(a10.f25980c);
            }
            return connectionSpec;
        }
        StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f26263d);
        sb2.append(", modes=");
        sb2.append(list);
        sb2.append(", supported protocols=");
        String[] enabledProtocols2 = sslSocket.getEnabledProtocols();
        Intrinsics.c(enabledProtocols2);
        String arrays = Arrays.toString(enabledProtocols2);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        sb2.append(arrays);
        throw new UnknownServiceException(sb2.toString());
    }
}
