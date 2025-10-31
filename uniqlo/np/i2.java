package np;

import java.lang.reflect.InvocationTargetException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: ProxyDetectorImpl.java */
/* loaded from: classes2.dex */
public final class i2 implements mp.j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f24948d = Logger.getLogger(i2.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static final a f24949e = new a();

    /* renamed from: f, reason: collision with root package name */
    public static final b f24950f = new b();

    /* renamed from: a, reason: collision with root package name */
    public final wd.r<ProxySelector> f24951a;

    /* renamed from: b, reason: collision with root package name */
    public final c f24952b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f24953c;

    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes2.dex */
    public class a implements c {
        @Override // np.i2.c
        public final PasswordAuthentication a(String str, InetAddress inetAddress, int i10) {
            URL url;
            try {
                url = new URL("https", str, i10, "");
            } catch (MalformedURLException unused) {
                i2.f24948d.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", str});
                url = null;
            }
            return Authenticator.requestPasswordAuthentication(str, inetAddress, i10, "https", "", null, url, Authenticator.RequestorType.PROXY);
        }
    }

    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes2.dex */
    public class b implements wd.r<ProxySelector> {
        @Override // wd.r
        public final ProxySelector get() {
            return ProxySelector.getDefault();
        }
    }

    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes2.dex */
    public interface c {
        PasswordAuthentication a(String str, InetAddress inetAddress, int i10);
    }

    public i2() {
        int i10;
        String str = System.getenv("GRPC_PROXY_EXP");
        b bVar = f24950f;
        bVar.getClass();
        this.f24951a = bVar;
        a aVar = f24949e;
        aVar.getClass();
        this.f24952b = aVar;
        if (str != null) {
            String[] split = str.split(":", 2);
            if (split.length > 1) {
                i10 = Integer.parseInt(split[1]);
            } else {
                i10 = 80;
            }
            f24948d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            this.f24953c = new InetSocketAddress(split[0], i10);
            return;
        }
        this.f24953c = null;
    }

    @Override // mp.j0
    public final mp.i0 a(InetSocketAddress inetSocketAddress) {
        String hostName;
        String hostName2;
        mp.u uVar;
        String str = null;
        if (!(inetSocketAddress instanceof InetSocketAddress)) {
            return null;
        }
        InetSocketAddress inetSocketAddress2 = this.f24953c;
        if (inetSocketAddress2 != null) {
            int i10 = mp.u.f23592e;
            aj.t.t(inetSocketAddress, "targetAddress");
            return new mp.u(inetSocketAddress2, inetSocketAddress, null, null);
        }
        Logger logger = f24948d;
        try {
            Logger logger2 = v0.f25283a;
            try {
                hostName = (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                hostName = inetSocketAddress.getHostName();
            }
            try {
                URI uri = new URI("https", null, hostName, inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = this.f24951a.get();
                if (proxySelector == null) {
                    logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> select = proxySelector.select(uri);
                if (select.size() > 1) {
                    logger.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = select.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
                try {
                    hostName2 = (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress3, new Object[0]);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    hostName2 = inetSocketAddress3.getHostName();
                }
                PasswordAuthentication a10 = this.f24952b.a(hostName2, inetSocketAddress3.getAddress(), inetSocketAddress3.getPort());
                if (inetSocketAddress3.isUnresolved()) {
                    inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
                }
                int i11 = mp.u.f23592e;
                if (a10 == null) {
                    uVar = new mp.u(inetSocketAddress3, inetSocketAddress, null, null);
                } else {
                    String userName = a10.getUserName();
                    if (a10.getPassword() != null) {
                        str = new String(a10.getPassword());
                    }
                    uVar = new mp.u(inetSocketAddress3, inetSocketAddress, userName, str);
                }
                return uVar;
            } catch (URISyntaxException e10) {
                logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e10);
                return null;
            }
        } catch (Throwable th2) {
            logger.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th2);
            return null;
        }
    }
}
