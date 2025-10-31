package okhttp3.internal.platform.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.n;
import okhttp3.Protocol;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidSocketAdapter.kt */
@Metadata
/* loaded from: classes2.dex */
public class AndroidSocketAdapter implements SocketAdapter {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Companion f26596f = new Companion(0);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final AndroidSocketAdapter$Companion$factory$1 f26597g;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<? super SSLSocket> f26598a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Method f26599b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f26600c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f26601d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f26602e;

    /* compiled from: AndroidSocketAdapter.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [okhttp3.internal.platform.android.AndroidSocketAdapter$Companion$factory$1] */
    static {
        Intrinsics.checkNotNullParameter("com.google.android.gms.org.conscrypt", "packageName");
        f26597g = new DeferredSocketAdapter.Factory() { // from class: okhttp3.internal.platform.android.AndroidSocketAdapter$Companion$factory$1

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f26603a = "com.google.android.gms.org.conscrypt";

            @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
            public final boolean a(@NotNull SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "sslSocket.javaClass.name");
                return n.p(name, Intrinsics.i(".", this.f26603a));
            }

            @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
            @NotNull
            public final SocketAdapter b(@NotNull SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                AndroidSocketAdapter.Companion companion = AndroidSocketAdapter.f26596f;
                Class<?> cls = sslSocket.getClass();
                companion.getClass();
                Class<?> cls2 = cls;
                while (!Intrinsics.a(cls2.getSimpleName(), "OpenSSLSocketImpl")) {
                    cls2 = cls2.getSuperclass();
                    if (cls2 == null) {
                        throw new AssertionError(Intrinsics.i(cls, "No OpenSSLSocketImpl superclass of socket of type "));
                    }
                }
                return new AndroidSocketAdapter(cls2);
            }
        };
    }

    public AndroidSocketAdapter(@NotNull Class<? super SSLSocket> sslSocketClass) {
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        this.f26598a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.checkNotNullExpressionValue(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f26599b = declaredMethod;
        this.f26600c = sslSocketClass.getMethod("setHostname", String.class);
        this.f26601d = sslSocketClass.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f26602e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(@NotNull SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f26598a.isInstance(sslSocket);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean b() {
        AndroidPlatform.f26559f.getClass();
        return AndroidPlatform.f26560g;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String c(@NotNull SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (!a(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f26601d.invoke(sslSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            return new String(bArr, Charsets.UTF_8);
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && Intrinsics.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(@NotNull SSLSocket sslSocket, String str, @NotNull List<? extends Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (a(sslSocket)) {
            try {
                this.f26599b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f26600c.invoke(sslSocket, str);
                }
                Method method = this.f26602e;
                Platform.f26585a.getClass();
                method.invoke(sslSocket, Platform.Companion.b(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
