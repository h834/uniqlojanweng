package okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.android.Android10SocketAdapter;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.tls.CertificateChainCleaner;
import org.jetbrains.annotations.NotNull;
import zr.m;

/* compiled from: Android10Platform.kt */
@SuppressSignatureCheck
@Metadata
/* loaded from: classes2.dex */
public final class Android10Platform extends Platform {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f26556e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f26557f;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f26558d;

    /* compiled from: Android10Platform.kt */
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
        boolean z10 = false;
        z10 = false;
        f26556e = new Companion(z10 ? 1 : 0);
        Platform.f26585a.getClass();
        if (Platform.Companion.c() && Build.VERSION.SDK_INT >= 29) {
            z10 = true;
        }
        f26557f = z10;
    }

    public Android10Platform() {
        boolean z10;
        Android10SocketAdapter android10SocketAdapter;
        SocketAdapter[] elements = new SocketAdapter[4];
        Android10SocketAdapter.f26588a.getClass();
        Platform.f26585a.getClass();
        if (Platform.Companion.c() && Build.VERSION.SDK_INT >= 29) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            android10SocketAdapter = new Android10SocketAdapter();
        } else {
            android10SocketAdapter = null;
        }
        elements[0] = android10SocketAdapter;
        AndroidSocketAdapter.f26596f.getClass();
        elements[1] = new DeferredSocketAdapter(AndroidSocketAdapter.f26597g);
        ConscryptSocketAdapter.f26610a.getClass();
        elements[2] = new DeferredSocketAdapter(ConscryptSocketAdapter.f26611b);
        BouncyCastleSocketAdapter.f26604a.getClass();
        elements[3] = new DeferredSocketAdapter(BouncyCastleSocketAdapter.f26605b);
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList h = m.h(elements);
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((SocketAdapter) next).b()) {
                arrayList.add(next);
            }
        }
        this.f26558d = arrayList;
    }

    @Override // okhttp3.internal.platform.Platform
    @NotNull
    public final CertificateChainCleaner b(@NotNull X509TrustManager trustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        AndroidCertificateChainCleaner.f26589d.getClass();
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        AndroidCertificateChainCleaner androidCertificateChainCleaner = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            androidCertificateChainCleaner = new AndroidCertificateChainCleaner(trustManager, x509TrustManagerExtensions);
        }
        if (androidCertificateChainCleaner == null) {
            return super.b(trustManager);
        }
        return androidCertificateChainCleaner;
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(@NotNull SSLSocket sslSocket, String str, @NotNull List<? extends Protocol> protocols) {
        Object obj;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator it = this.f26558d.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((SocketAdapter) obj).a(sslSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        SocketAdapter socketAdapter = (SocketAdapter) obj;
        if (socketAdapter != null) {
            socketAdapter.d(sslSocket, str, protocols);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(@NotNull SSLSocket sslSocket) {
        Object obj;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator it = this.f26558d.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((SocketAdapter) obj).a(sslSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        SocketAdapter socketAdapter = (SocketAdapter) obj;
        if (socketAdapter == null) {
            return null;
        }
        return socketAdapter.c(sslSocket);
    }

    @Override // okhttp3.internal.platform.Platform
    public final boolean h(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
