package io.grpc.okhttp.internal;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: Platform.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f17278b = Logger.getLogger(i.class.getName());

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f17279c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};

    /* renamed from: d, reason: collision with root package name */
    public static final i f17280d;

    /* renamed from: a, reason: collision with root package name */
    public final Provider f17281a;

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public static class a extends i {

        /* renamed from: e, reason: collision with root package name */
        public final h6.c f17282e;

        /* renamed from: f, reason: collision with root package name */
        public final h6.c f17283f;

        /* renamed from: g, reason: collision with root package name */
        public final h6.c f17284g;
        public final h6.c h;

        /* renamed from: i, reason: collision with root package name */
        public final e f17285i;

        public a(h6.c cVar, h6.c cVar2, h6.c cVar3, h6.c cVar4, Provider provider, e eVar) {
            super(provider);
            this.f17282e = cVar;
            this.f17283f = cVar2;
            this.f17284g = cVar3;
            this.h = cVar4;
            this.f17285i = eVar;
        }

        @Override // io.grpc.okhttp.internal.i
        public final void c(SSLSocket sSLSocket, String str, List<j> list) {
            boolean z10;
            if (str != null) {
                this.f17282e.f(sSLSocket, Boolean.TRUE);
                this.f17283f.f(sSLSocket, str);
            }
            h6.c cVar = this.h;
            cVar.getClass();
            if (cVar.a(sSLSocket.getClass()) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                cVar.g(sSLSocket, i.b(list));
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final String d(SSLSocket sSLSocket) {
            boolean z10;
            byte[] bArr;
            h6.c cVar = this.f17284g;
            cVar.getClass();
            if (cVar.a(sSLSocket.getClass()) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || (bArr = (byte[]) cVar.g(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, m.f17299b);
        }

        @Override // io.grpc.okhttp.internal.i
        public final e e() {
            return this.f17285i;
        }
    }

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public static class b extends i {

        /* renamed from: e, reason: collision with root package name */
        public final Method f17286e;

        /* renamed from: f, reason: collision with root package name */
        public final Method f17287f;

        public b(Provider provider, Method method, Method method2) {
            super(provider);
            this.f17286e = method;
            this.f17287f = method2;
        }

        @Override // io.grpc.okhttp.internal.i
        public final void c(SSLSocket sSLSocket, String str, List<j> list) {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            for (j jVar : list) {
                if (jVar != j.HTTP_1_0) {
                    arrayList.add(jVar.toString());
                }
            }
            try {
                this.f17286e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
                sSLSocket.setSSLParameters(sSLParameters);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final String d(SSLSocket sSLSocket) {
            try {
                return (String) this.f17287f.invoke(sSLSocket, new Object[0]);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final e e() {
            return e.ALPN_AND_NPN;
        }
    }

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public static class c extends i {

        /* renamed from: e, reason: collision with root package name */
        public final Method f17288e;

        /* renamed from: f, reason: collision with root package name */
        public final Method f17289f;

        /* renamed from: g, reason: collision with root package name */
        public final Method f17290g;
        public final Class<?> h;

        /* renamed from: i, reason: collision with root package name */
        public final Class<?> f17291i;

        public c(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2, Provider provider) {
            super(provider);
            this.f17288e = method;
            this.f17289f = method2;
            this.f17290g = method3;
            this.h = cls;
            this.f17291i = cls2;
        }

        @Override // io.grpc.okhttp.internal.i
        public final void a(SSLSocket sSLSocket) {
            try {
                this.f17290g.invoke(null, sSLSocket);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e10) {
                i.f17278b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e10);
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final void c(SSLSocket sSLSocket, String str, List<j> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                j jVar = list.get(i10);
                if (jVar != j.HTTP_1_0) {
                    arrayList.add(jVar.toString());
                }
            }
            try {
                this.f17288e.invoke(null, sSLSocket, Proxy.newProxyInstance(i.class.getClassLoader(), new Class[]{this.h, this.f17291i}, new d(arrayList)));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final String d(SSLSocket sSLSocket) {
            try {
                d dVar = (d) Proxy.getInvocationHandler(this.f17289f.invoke(null, sSLSocket));
                boolean z10 = dVar.f17293b;
                if (!z10 && dVar.f17294c == null) {
                    i.f17278b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (z10) {
                    return null;
                }
                return dVar.f17294c;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                throw new AssertionError();
            }
        }

        @Override // io.grpc.okhttp.internal.i
        public final e e() {
            return e.ALPN_AND_NPN;
        }
    }

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public static class d implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        public final List<String> f17292a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f17293b;

        /* renamed from: c, reason: collision with root package name */
        public String f17294c;

        public d(ArrayList arrayList) {
            this.f17292a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = m.f17298a;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f17293b = true;
                return null;
            }
            boolean equals = name.equals("protocols");
            List<String> list = this.f17292a;
            if (equals && objArr.length == 0) {
                return list;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list2 = (List) obj2;
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (list.contains(list2.get(i10))) {
                            String str = (String) list2.get(i10);
                            this.f17294c = str;
                            return str;
                        }
                    }
                    String str2 = list.get(0);
                    this.f17294c = str2;
                    return str2;
                }
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.f17294c = (String) objArr[0];
                return null;
            }
            return method.invoke(this, objArr);
        }
    }

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public enum e {
        ALPN_AND_NPN,
        NPN,
        NONE
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Class[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Class[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Class[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Class[], java.io.Serializable] */
    static {
        Logger logger;
        Provider provider;
        i iVar;
        i iVar2;
        e eVar;
        boolean z10;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        boolean z11 = false;
        int i10 = 0;
        loop0: while (true) {
            logger = f17278b;
            if (i10 < length) {
                Provider provider2 = providers[i10];
                for (String str : f17279c) {
                    if (str.equals(provider2.getClass().getName())) {
                        logger.log(Level.FINE, "Found registered provider {0}", str);
                        provider = provider2;
                        break loop0;
                    }
                }
                i10++;
            } else {
                logger.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
        }
        if (provider != null) {
            h6.c cVar = new h6.c((Serializable) null, "setUseSessionTickets", (Serializable) new Class[]{Boolean.TYPE});
            h6.c cVar2 = new h6.c((Serializable) null, "setHostname", (Serializable) new Class[]{String.class});
            h6.c cVar3 = new h6.c(byte[].class, "getAlpnSelectedProtocol", (Serializable) new Class[0]);
            h6.c cVar4 = new h6.c((Serializable) null, "setAlpnProtocols", (Serializable) new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    i.class.getClassLoader().loadClass("android.net.Network");
                    z10 = true;
                } catch (ClassNotFoundException e10) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e10);
                    z10 = false;
                }
                if (z10) {
                    eVar = e.ALPN_AND_NPN;
                } else {
                    try {
                        i.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        z11 = true;
                    } catch (ClassNotFoundException e11) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e11);
                    }
                    if (z11) {
                        eVar = e.NPN;
                    } else {
                        eVar = e.NONE;
                    }
                }
            } else {
                eVar = e.ALPN_AND_NPN;
            }
            iVar2 = new a(cVar, cVar2, cVar3, cVar4, provider, eVar);
        } else {
            try {
                Provider provider3 = SSLContext.getDefault().getProvider();
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider3);
                    sSLContext.init(null, null, null);
                    ((Method) AccessController.doPrivileged(new f())).invoke(sSLContext.createSSLEngine(), new Object[0]);
                    iVar2 = new b(provider3, (Method) AccessController.doPrivileged(new g()), (Method) AccessController.doPrivileged(new h()));
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused2) {
                    try {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        iVar = new c(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider3);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        iVar = new i(provider3);
                    }
                    iVar2 = iVar;
                }
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(e12);
            }
        }
        f17280d = iVar2;
    }

    public i(Provider provider) {
        this.f17281a = provider;
    }

    public static byte[] b(List<j> list) {
        mt.g gVar = new mt.g();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = list.get(i10);
            if (jVar != j.HTTP_1_0) {
                gVar.N0(jVar.toString().length());
                gVar.U0(jVar.toString());
            }
        }
        return gVar.y();
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }

    public e e() {
        return e.NONE;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List<j> list) {
    }
}
