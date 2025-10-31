package okhttp3.internal.platform;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* compiled from: Jdk9Platform.kt */
@Metadata
/* loaded from: classes2.dex */
public class Jdk9Platform extends Platform {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f26580d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f26581e;

    /* compiled from: Jdk9Platform.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r0.intValue() >= 9) goto L11;
     */
    static {
        Integer f10;
        boolean z10 = false;
        z10 = false;
        f26580d = new Companion(z10 ? 1 : 0);
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            f10 = null;
        } else {
            f10 = m.f(property);
        }
        if (f10 == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
            }
        }
        z10 = true;
        f26581e = z10;
    }

    @Override // okhttp3.internal.platform.Platform
    @SuppressSignatureCheck
    public final void d(@NotNull SSLSocket sslSocket, String str, @NotNull List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        SSLParameters sSLParameters = sslSocket.getSSLParameters();
        Platform.f26585a.getClass();
        Object[] array = Platform.Companion.a(protocols).toArray(new String[0]);
        if (array != null) {
            sSLParameters.setApplicationProtocols((String[]) array);
            sslSocket.setSSLParameters(sSLParameters);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // okhttp3.internal.platform.Platform
    @SuppressSignatureCheck
    public final String f(@NotNull SSLSocket sslSocket) {
        String applicationProtocol;
        boolean a10;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                a10 = true;
            } else {
                a10 = Intrinsics.a(applicationProtocol, "");
            }
        } catch (UnsupportedOperationException unused) {
        }
        if (a10) {
            return null;
        }
        return applicationProtocol;
    }
}
