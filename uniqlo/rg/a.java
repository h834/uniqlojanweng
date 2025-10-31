package rg;

import android.util.Log;
import java.util.Locale;

/* compiled from: AndroidLogger.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static volatile a f29676c;

    /* renamed from: a, reason: collision with root package name */
    public final b f29677a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f29678b = false;

    public a() {
        b bVar;
        synchronized (b.class) {
            if (b.f29679a == null) {
                b.f29679a = new b();
            }
            bVar = b.f29679a;
        }
        this.f29677a = bVar;
    }

    public static a d() {
        if (f29676c == null) {
            synchronized (a.class) {
                if (f29676c == null) {
                    f29676c = new a();
                }
            }
        }
        return f29676c;
    }

    public final void a(String str) {
        if (this.f29678b) {
            this.f29677a.getClass();
            Log.d("FirebasePerformance", str);
        }
    }

    public final void b(String str, Object... objArr) {
        if (this.f29678b) {
            String format = String.format(Locale.ENGLISH, str, objArr);
            this.f29677a.getClass();
            Log.d("FirebasePerformance", format);
        }
    }

    public final void c(String str, Object... objArr) {
        if (this.f29678b) {
            String format = String.format(Locale.ENGLISH, str, objArr);
            this.f29677a.getClass();
            Log.e("FirebasePerformance", format);
        }
    }

    public final void e(String str, Object... objArr) {
        if (this.f29678b) {
            String format = String.format(Locale.ENGLISH, str, objArr);
            this.f29677a.getClass();
            Log.i("FirebasePerformance", format);
        }
    }

    public final void f(String str) {
        if (this.f29678b) {
            this.f29677a.getClass();
            Log.w("FirebasePerformance", str);
        }
    }

    public final void g(String str, Object... objArr) {
        if (this.f29678b) {
            String format = String.format(Locale.ENGLISH, str, objArr);
            this.f29677a.getClass();
            Log.w("FirebasePerformance", format);
        }
    }
}
