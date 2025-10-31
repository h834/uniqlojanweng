package pg;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;

/* compiled from: DeviceCacheManager.java */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public static final rg.a f27489c = rg.a.d();

    /* renamed from: d, reason: collision with root package name */
    public static v f27490d;

    /* renamed from: a, reason: collision with root package name */
    public volatile SharedPreferences f27491a;

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f27492b;

    public v(ExecutorService executorService) {
        this.f27492b = executorService;
    }

    public static Context a() {
        try {
            fe.f.d();
            fe.f d5 = fe.f.d();
            d5.a();
            return d5.f13782a;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final synchronized void b(Context context) {
        if (this.f27491a == null && context != null) {
            this.f27492b.execute(new s1.a(18, this, context));
        }
    }

    public final void c(long j10, String str) {
        if (this.f27491a == null) {
            b(a());
            if (this.f27491a == null) {
                return;
            }
        }
        this.f27491a.edit().putLong(str, j10).apply();
    }

    public final void d(String str, double d5) {
        if (this.f27491a == null) {
            b(a());
            if (this.f27491a == null) {
                return;
            }
        }
        this.f27491a.edit().putLong(str, Double.doubleToRawLongBits(d5)).apply();
    }

    public final void e(String str, String str2) {
        if (this.f27491a == null) {
            b(a());
            if (this.f27491a == null) {
                return;
            }
        }
        if (str2 == null) {
            this.f27491a.edit().remove(str).apply();
        } else {
            a0.a.r(this.f27491a, str, str2);
        }
    }

    public final void f(String str, boolean z10) {
        if (this.f27491a == null) {
            b(a());
            if (this.f27491a == null) {
                return;
            }
        }
        androidx.activity.b.m(this.f27491a, str, z10);
    }
}
