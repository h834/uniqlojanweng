package okhttp3.internal.platform;

import android.util.Log;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.platform.android.AndroidLogHandler;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: Platform.kt */
@Metadata
/* loaded from: classes2.dex */
public class Platform {

    /* renamed from: a */
    @NotNull
    public static final Companion f26585a = new Companion(0);

    /* renamed from: b */
    @NotNull
    public static volatile Platform f26586b;

    /* renamed from: c */
    public static final Logger f26587c;

    /* compiled from: Platform.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        @NotNull
        public static ArrayList a(@NotNull List protocols) {
            boolean z10;
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(q.i(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).toString());
            }
            return arrayList2;
        }

        @NotNull
        public static byte[] b(@NotNull List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            g gVar = new g();
            Iterator it = a(protocols).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                gVar.N0(str.length());
                gVar.U0(str);
            }
            return gVar.y();
        }

        public static boolean c() {
            return Intrinsics.a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
    
        if (r0 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        if (r0 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f8, code lost:
    
        if (r0 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012a, code lost:
    
        if (java.lang.Integer.parseInt(r3) >= 9) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0199  */
    static {
        Platform platform;
        Level level;
        Platform platform2 = null;
        if (Companion.c()) {
            AndroidLog.f26592a.getClass();
            for (Map.Entry<String, String> entry : AndroidLog.f26594c.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Logger logger = Logger.getLogger(key);
                if (AndroidLog.f26593b.add(logger)) {
                    logger.setUseParentHandlers(false);
                    if (Log.isLoggable(value, 3)) {
                        level = Level.FINE;
                    } else if (Log.isLoggable(value, 4)) {
                        level = Level.INFO;
                    } else {
                        level = Level.WARNING;
                    }
                    logger.setLevel(level);
                    logger.addHandler(AndroidLogHandler.f26595a);
                }
            }
            Android10Platform.f26556e.getClass();
            if (Android10Platform.f26557f) {
                platform = new Android10Platform();
            } else {
                platform = null;
            }
            if (platform == null) {
                AndroidPlatform.f26559f.getClass();
                if (AndroidPlatform.f26560g) {
                    platform2 = new AndroidPlatform();
                }
                Intrinsics.c(platform2);
                platform = platform2;
            }
        } else {
            if (Intrinsics.a("Conscrypt", Security.getProviders()[0].getName())) {
                ConscryptPlatform.f26568e.getClass();
                if (ConscryptPlatform.f26569f) {
                    platform = new ConscryptPlatform(0);
                } else {
                    platform = null;
                }
            }
            if (Intrinsics.a("BC", Security.getProviders()[0].getName())) {
                BouncyCastlePlatform.f26565e.getClass();
                if (BouncyCastlePlatform.f26566f) {
                    platform = new BouncyCastlePlatform(0);
                } else {
                    platform = null;
                }
            }
            if (Intrinsics.a("OpenJSSE", Security.getProviders()[0].getName())) {
                OpenJSSEPlatform.f26582e.getClass();
                if (OpenJSSEPlatform.f26583f) {
                    platform = new OpenJSSEPlatform(0);
                } else {
                    platform = null;
                }
            }
            Jdk9Platform.f26580d.getClass();
            if (Jdk9Platform.f26581e) {
                platform = new Jdk9Platform();
            } else {
                platform = null;
            }
            if (platform == null) {
                Jdk8WithJettyBootPlatform.f26572i.getClass();
                String jvmVersion = System.getProperty("java.specification.version", "unknown");
                try {
                    Intrinsics.checkNotNullExpressionValue(jvmVersion, "jvmVersion");
                } catch (NumberFormatException unused) {
                }
            }
        }
        f26586b = platform;
        f26587c = Logger.getLogger(OkHttpClient.class.getName());
        if (platform2 == null) {
            platform = new Platform();
            f26586b = platform;
            f26587c = Logger.getLogger(OkHttpClient.class.getName());
        }
        platform = platform2;
        f26586b = platform;
        f26587c = Logger.getLogger(OkHttpClient.class.getName());
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName(Intrinsics.i("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);
            Class<?> clientProviderClass = Class.forName(Intrinsics.i("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
            Class<?> serverProviderClass = Class.forName(Intrinsics.i("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);
            Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
            Method getMethod = cls.getMethod("get", SSLSocket.class);
            Method removeMethod = cls.getMethod("remove", SSLSocket.class);
            Intrinsics.checkNotNullExpressionValue(putMethod, "putMethod");
            Intrinsics.checkNotNullExpressionValue(getMethod, "getMethod");
            Intrinsics.checkNotNullExpressionValue(removeMethod, "removeMethod");
            Intrinsics.checkNotNullExpressionValue(clientProviderClass, "clientProviderClass");
            Intrinsics.checkNotNullExpressionValue(serverProviderClass, "serverProviderClass");
            platform2 = new Jdk8WithJettyBootPlatform(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        if (platform2 == null) {
        }
        platform = platform2;
        f26586b = platform;
        f26587c = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static void i(int i10, @NotNull String message, Throwable th2) {
        Level level;
        Intrinsics.checkNotNullParameter(message, "message");
        if (i10 == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        f26587c.log(level, message, th2);
    }

    public static /* synthetic */ void j(Platform platform, String str, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 4;
        }
        platform.getClass();
        i(i10, str, null);
    }

    public void a(@NotNull SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
    }

    @NotNull
    public CertificateChainCleaner b(@NotNull X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        return new BasicCertificateChainCleaner(c(trustManager));
    }

    @NotNull
    public TrustRootIndex c(@NotNull X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "trustManager.acceptedIssuers");
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(@NotNull SSLSocket sslSocket, String str, @NotNull List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
    }

    public void e(@NotNull Socket socket, @NotNull InetSocketAddress address, int i10) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        socket.connect(address, i10);
    }

    public String f(@NotNull SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return null;
    }

    public Object g() {
        Intrinsics.checkNotNullParameter("response.body().close()", "closer");
        if (f26587c.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return true;
    }

    public void k(Object obj, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj == null) {
            message = Intrinsics.i(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);", message);
        }
        i(5, message, (Throwable) obj);
    }

    @NotNull
    public SSLContext l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    @NotNull
    public SSLSocketFactory m(@NotNull X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            SSLContext l10 = l();
            l10.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = l10.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError(Intrinsics.i(e10, "No System TLS: "), e10);
        }
    }

    @NotNull
    public X509TrustManager n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.c(trustManagers);
        boolean z10 = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z10 = false;
        }
        if (z10) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        String arrays = Arrays.toString(trustManagers);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        throw new IllegalStateException(Intrinsics.i(arrays, "Unexpected default trust managers: ").toString());
    }

    @NotNull
    public final String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
