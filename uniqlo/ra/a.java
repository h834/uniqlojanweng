package ra;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import fb.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public fb.a f29594a;

    /* renamed from: b, reason: collision with root package name */
    public zzf f29595b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f29596c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f29597d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public c f29598e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f29599f;

    /* renamed from: g, reason: collision with root package name */
    public final long f29600g;

    /* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
    /* renamed from: ra.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0408a {

        /* renamed from: a, reason: collision with root package name */
        public final String f29601a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f29602b;

        @Deprecated
        public C0408a(String str, boolean z10) {
            this.f29601a = str;
            this.f29602b = z10;
        }

        @NonNull
        public final String toString() {
            String str = this.f29601a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f29602b);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public a(@NonNull Context context) {
        r.j(context);
        Context applicationContext = context.getApplicationContext();
        this.f29599f = applicationContext != null ? applicationContext : context;
        this.f29596c = false;
        this.f29600g = -1L;
    }

    @NonNull
    public static C0408a a(@NonNull Context context) {
        a aVar = new a(context);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            C0408a e10 = aVar.e();
            d(e10, SystemClock.elapsedRealtime() - elapsedRealtime, null);
            return e10;
        } finally {
        }
    }

    @VisibleForTesting
    public static void d(C0408a c0408a, long j10, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            String str = "1";
            hashMap.put("app_context", "1");
            if (c0408a != null) {
                if (true != c0408a.f29602b) {
                    str = "0";
                }
                hashMap.put("limit_ad_tracking", str);
                String str2 = c0408a.f29601a;
                if (str2 != null) {
                    hashMap.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th2 != null) {
                hashMap.put("error", th2.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j10));
            new b(hashMap).start();
        }
    }

    public final void b() {
        r.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f29599f != null && this.f29594a != null) {
                try {
                    if (this.f29596c) {
                        lb.a.b().c(this.f29599f, this.f29594a);
                    }
                } catch (Throwable th2) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
                }
                this.f29596c = false;
                this.f29595b = null;
                this.f29594a = null;
            }
        }
    }

    @VisibleForTesting
    public final void c() {
        r.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f29596c) {
                b();
            }
            Context context = this.f29599f;
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                int c10 = f.f13690b.c(context, 12451000);
                if (c10 != 0 && c10 != 2) {
                    throw new IOException("Google Play services not available");
                }
                fb.a aVar = new fb.a();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    if (lb.a.b().a(context, intent, aVar, 1)) {
                        this.f29594a = aVar;
                        try {
                            this.f29595b = zze.zza(aVar.a(TimeUnit.MILLISECONDS));
                            this.f29596c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } else {
                        throw new IOException("Connection failure");
                    }
                } finally {
                    IOException iOException = new IOException(th2);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new GooglePlayServicesNotAvailableException();
            }
        }
    }

    public final C0408a e() {
        C0408a c0408a;
        r.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f29596c) {
                synchronized (this.f29597d) {
                    c cVar = this.f29598e;
                    if (cVar == null || !cVar.f29607d) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    c();
                    if (!this.f29596c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e10) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                }
            }
            r.j(this.f29594a);
            r.j(this.f29595b);
            try {
                c0408a = new C0408a(this.f29595b.zzc(), this.f29595b.zze(true));
            } catch (RemoteException e11) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                throw new IOException("Remote exception");
            }
        }
        f();
        return c0408a;
    }

    public final void f() {
        synchronized (this.f29597d) {
            c cVar = this.f29598e;
            if (cVar != null) {
                cVar.f29606c.countDown();
                try {
                    this.f29598e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f29600g;
            if (j10 > 0) {
                this.f29598e = new c(this, j10);
            }
        }
    }

    public final void finalize() {
        b();
        super.finalize();
    }
}
