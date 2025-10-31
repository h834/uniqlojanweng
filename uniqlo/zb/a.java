package zb;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.dynamite.DynamiteModule;
import fb.f;
import fb.h;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final f f38270a = f.f13690b;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f38271b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static Method f38272c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f38273d;

    public static void a(@NonNull Application application) {
        Context context;
        Context context2;
        if (application != null) {
            f38270a.getClass();
            AtomicBoolean atomicBoolean = h.f13692a;
            f fVar = f.f13690b;
            int c10 = fVar.c(application, 11925000);
            if (c10 != 0) {
                Intent a10 = fVar.a(c10, application, "e");
                Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + c10);
                if (a10 == null) {
                    throw new GooglePlayServicesNotAvailableException();
                }
                throw new GooglePlayServicesRepairableException();
            }
            synchronized (f38271b) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        context = DynamiteModule.c(application, DynamiteModule.f8812c, "com.google.android.gms.providerinstaller.dynamite").f8822a;
                    } catch (DynamiteModule.LoadingException e10) {
                        Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e10.getMessage())));
                        context = null;
                    }
                    if (context != null) {
                        b(context, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                        return;
                    }
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    try {
                        context2 = application.createPackageContext("com.google.android.gms", 3);
                    } catch (PackageManager.NameNotFoundException unused) {
                        context2 = null;
                    }
                    if (context2 != null) {
                        try {
                            if (f38273d == null) {
                                Class<?> cls = Long.TYPE;
                                f38273d = context2.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("reportRequestStats", Context.class, cls, cls);
                            }
                            f38273d.invoke(null, application, Long.valueOf(elapsedRealtime), Long.valueOf(elapsedRealtime2));
                        } catch (Exception e11) {
                            Log.w("ProviderInstaller", "Failed to report request stats: ".concat(String.valueOf(e11.getMessage())));
                        }
                    }
                    if (context2 != null) {
                        b(context2, "com.google.android.gms.common.security.ProviderInstallerImpl");
                        return;
                    } else {
                        Log.e("ProviderInstaller", "Failed to get remote context");
                        throw new GooglePlayServicesNotAvailableException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new NullPointerException("Context must not be null");
    }

    public static void b(Context context, String str) {
        String message;
        try {
            if (f38272c == null) {
                f38272c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f38272c.invoke(null, context);
        } catch (Exception e10) {
            Throwable cause = e10.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                if (cause == null) {
                    message = e10.getMessage();
                } else {
                    message = cause.getMessage();
                }
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(message)));
            }
            throw new GooglePlayServicesNotAvailableException();
        }
    }
}
