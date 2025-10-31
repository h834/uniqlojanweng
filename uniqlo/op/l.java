package op;

import aj.t;
import io.grpc.okhttp.internal.i;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import np.v0;

/* compiled from: OkHttpProtocolNegotiator.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f26861b = Logger.getLogger(l.class.getName());

    /* renamed from: c, reason: collision with root package name */
    public static final io.grpc.okhttp.internal.i f26862c = io.grpc.okhttp.internal.i.f17280d;

    /* renamed from: d, reason: collision with root package name */
    public static final l f26863d;

    /* renamed from: a, reason: collision with root package name */
    public final io.grpc.okhttp.internal.i f26864a;

    /* compiled from: OkHttpProtocolNegotiator.java */
    /* loaded from: classes2.dex */
    public static final class a extends l {

        /* renamed from: e, reason: collision with root package name */
        public static final h6.c f26865e;

        /* renamed from: f, reason: collision with root package name */
        public static final h6.c f26866f;

        /* renamed from: g, reason: collision with root package name */
        public static final h6.c f26867g;
        public static final h6.c h;

        /* renamed from: i, reason: collision with root package name */
        public static final h6.c f26868i;

        /* renamed from: j, reason: collision with root package name */
        public static final h6.c f26869j;

        /* renamed from: k, reason: collision with root package name */
        public static final Method f26870k;

        /* renamed from: l, reason: collision with root package name */
        public static final Method f26871l;

        /* renamed from: m, reason: collision with root package name */
        public static final Method f26872m;

        /* renamed from: n, reason: collision with root package name */
        public static final Method f26873n;

        /* renamed from: o, reason: collision with root package name */
        public static final Method f26874o;

        /* renamed from: p, reason: collision with root package name */
        public static final Method f26875p;

        /* renamed from: q, reason: collision with root package name */
        public static final Constructor<?> f26876q;

        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Class[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Class[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Class[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Class[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Class[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Class[], java.io.Serializable] */
        static {
            Method method;
            Method method2;
            Method method3;
            Method method4;
            Method method5;
            Method method6;
            Constructor<?> constructor;
            Class<?> cls;
            Logger logger = l.f26861b;
            Class<?> cls2 = Boolean.TYPE;
            f26865e = new h6.c((Serializable) null, "setUseSessionTickets", (Serializable) new Class[]{cls2});
            f26866f = new h6.c((Serializable) null, "setHostname", (Serializable) new Class[]{String.class});
            f26867g = new h6.c(byte[].class, "getAlpnSelectedProtocol", (Serializable) new Class[0]);
            h = new h6.c((Serializable) null, "setAlpnProtocols", (Serializable) new Class[]{byte[].class});
            f26868i = new h6.c(byte[].class, "getNpnSelectedProtocol", (Serializable) new Class[0]);
            f26869j = new h6.c((Serializable) null, "setNpnProtocols", (Serializable) new Class[]{byte[].class});
            try {
                method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                try {
                    method2 = SSLParameters.class.getMethod("getApplicationProtocols", new Class[0]);
                    try {
                        method4 = SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
                        try {
                            cls = Class.forName("android.net.ssl.SSLSockets");
                            method3 = cls.getMethod("isSupportedSocket", SSLSocket.class);
                        } catch (ClassNotFoundException e10) {
                            e = e10;
                            method3 = null;
                        } catch (NoSuchMethodException e11) {
                            e = e11;
                            method3 = null;
                        }
                    } catch (ClassNotFoundException e12) {
                        e = e12;
                        method3 = null;
                        method4 = null;
                        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        f26872m = method;
                        f26873n = method2;
                        f26874o = method4;
                        f26870k = method3;
                        f26871l = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        try {
                            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        } catch (ClassNotFoundException e13) {
                            e = e13;
                            logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                            constructor = null;
                            f26875p = method6;
                            f26876q = constructor;
                        } catch (NoSuchMethodException e14) {
                            e = e14;
                            logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                            constructor = null;
                            f26875p = method6;
                            f26876q = constructor;
                        }
                        f26875p = method6;
                        f26876q = constructor;
                    } catch (NoSuchMethodException e15) {
                        e = e15;
                        method3 = null;
                        method4 = null;
                        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        f26872m = method;
                        f26873n = method2;
                        f26874o = method4;
                        f26870k = method3;
                        f26871l = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        f26875p = method6;
                        f26876q = constructor;
                    }
                } catch (ClassNotFoundException e16) {
                    e = e16;
                    method2 = null;
                    method3 = null;
                    method4 = null;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f26872m = method;
                    f26873n = method2;
                    f26874o = method4;
                    f26870k = method3;
                    f26871l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f26875p = method6;
                    f26876q = constructor;
                } catch (NoSuchMethodException e17) {
                    e = e17;
                    method2 = null;
                    method3 = null;
                    method4 = null;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f26872m = method;
                    f26873n = method2;
                    f26874o = method4;
                    f26870k = method3;
                    f26871l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f26875p = method6;
                    f26876q = constructor;
                }
                try {
                    method5 = cls.getMethod("setUseSessionTickets", SSLSocket.class, cls2);
                } catch (ClassNotFoundException e18) {
                    e = e18;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f26872m = method;
                    f26873n = method2;
                    f26874o = method4;
                    f26870k = method3;
                    f26871l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f26875p = method6;
                    f26876q = constructor;
                } catch (NoSuchMethodException e19) {
                    e = e19;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f26872m = method;
                    f26873n = method2;
                    f26874o = method4;
                    f26870k = method3;
                    f26871l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f26875p = method6;
                    f26876q = constructor;
                }
            } catch (ClassNotFoundException e20) {
                e = e20;
                method = null;
            } catch (NoSuchMethodException e21) {
                e = e21;
                method = null;
            }
            f26872m = method;
            f26873n = method2;
            f26874o = method4;
            f26870k = method3;
            f26871l = method5;
            try {
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            } catch (ClassNotFoundException e22) {
                e = e22;
                method6 = null;
            } catch (NoSuchMethodException e23) {
                e = e23;
                method6 = null;
            }
            f26875p = method6;
            f26876q = constructor;
        }

        public a(io.grpc.okhttp.internal.i iVar) {
            super(iVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00f1  */
        @Override // op.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.j> list) {
            Constructor<?> constructor;
            boolean z10;
            io.grpc.okhttp.internal.i iVar;
            Method method;
            ArrayList arrayList = new ArrayList();
            Iterator<io.grpc.okhttp.internal.j> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (str != null) {
                try {
                    try {
                        if (l.c(str)) {
                            Method method2 = f26870k;
                            if (method2 != null && ((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                f26871l.invoke(null, sSLSocket, Boolean.TRUE);
                            } else {
                                f26865e.f(sSLSocket, Boolean.TRUE);
                            }
                            Method method3 = f26875p;
                            if (method3 != null && (constructor = f26876q) != null) {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            } else {
                                f26866f.f(sSLSocket, str);
                            }
                        }
                    } catch (InvocationTargetException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (IllegalAccessException e11) {
                    throw new RuntimeException(e11);
                } catch (InstantiationException e12) {
                    throw new RuntimeException(e12);
                }
            }
            Method method4 = f26874o;
            if (method4 != null) {
                try {
                    method4.invoke(sSLSocket, new Object[0]);
                    f26872m.invoke(sSLParameters, strArr);
                    z10 = true;
                } catch (InvocationTargetException e13) {
                    if (e13.getTargetException() instanceof UnsupportedOperationException) {
                        l.f26861b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
                    } else {
                        throw e13;
                    }
                }
                sSLSocket.setSSLParameters(sSLParameters);
                if (!z10 && (method = f26873n) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), new Object[0]))) {
                    return;
                }
                Object[] objArr = {io.grpc.okhttp.internal.i.b(list)};
                iVar = this.f26864a;
                if (iVar.e() == i.e.ALPN_AND_NPN) {
                    h.g(sSLSocket, objArr);
                }
                if (iVar.e() == i.e.NONE) {
                    f26869j.g(sSLSocket, objArr);
                    return;
                }
                throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
            }
            z10 = false;
            sSLSocket.setSSLParameters(sSLParameters);
            if (!z10) {
            }
            Object[] objArr2 = {io.grpc.okhttp.internal.i.b(list)};
            iVar = this.f26864a;
            if (iVar.e() == i.e.ALPN_AND_NPN) {
            }
            if (iVar.e() == i.e.NONE) {
            }
        }

        @Override // op.l
        public final String b(SSLSocket sSLSocket) {
            Logger logger = l.f26861b;
            Method method = f26874o;
            if (method != null) {
                try {
                    return (String) method.invoke(sSLSocket, new Object[0]);
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (InvocationTargetException e11) {
                    if (e11.getTargetException() instanceof UnsupportedOperationException) {
                        logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                    } else {
                        throw new RuntimeException(e11);
                    }
                }
            }
            io.grpc.okhttp.internal.i iVar = this.f26864a;
            if (iVar.e() == i.e.ALPN_AND_NPN) {
                try {
                    byte[] bArr = (byte[]) f26867g.g(sSLSocket, new Object[0]);
                    if (bArr != null) {
                        return new String(bArr, io.grpc.okhttp.internal.m.f17299b);
                    }
                } catch (Exception e12) {
                    logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e12);
                }
            }
            if (iVar.e() != i.e.NONE) {
                try {
                    byte[] bArr2 = (byte[]) f26868i.g(sSLSocket, new Object[0]);
                    if (bArr2 != null) {
                        return new String(bArr2, io.grpc.okhttp.internal.m.f17299b);
                    }
                    return null;
                } catch (Exception e13) {
                    logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e13);
                    return null;
                }
            }
            return null;
        }

        @Override // op.l
        public final String d(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.j> list) {
            String b9 = b(sSLSocket);
            if (b9 == null) {
                return super.d(sSLSocket, str, list);
            }
            return b9;
        }
    }

    static {
        boolean z10;
        l lVar;
        ClassLoader classLoader = l.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e10) {
            Level level = Level.FINE;
            Logger logger = f26861b;
            logger.log(level, "Unable to find Conscrypt. Skipping", (Throwable) e10);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e11) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e11);
                z10 = false;
            }
        }
        z10 = true;
        io.grpc.okhttp.internal.i iVar = f26862c;
        if (z10) {
            lVar = new a(iVar);
        } else {
            lVar = new l(iVar);
        }
        f26863d = lVar;
    }

    public l(io.grpc.okhttp.internal.i iVar) {
        t.t(iVar, "platform");
        this.f26864a = iVar;
    }

    public static boolean c(String str) {
        boolean z10;
        if (str.contains("_")) {
            return false;
        }
        try {
            if (v0.a(str).getAuthority().indexOf(64) == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.k(str, "Userinfo must not be present on authority: '%s'", z10);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void a(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.j> list) {
        this.f26864a.c(sSLSocket, str, list);
    }

    public String b(SSLSocket sSLSocket) {
        return this.f26864a.d(sSLSocket);
    }

    public String d(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.j> list) {
        io.grpc.okhttp.internal.i iVar = this.f26864a;
        if (list != null) {
            a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String b9 = b(sSLSocket);
            if (b9 != null) {
                return b9;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            iVar.a(sSLSocket);
        }
    }
}
