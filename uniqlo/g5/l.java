package g5;

import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f14613a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile l f14614b;

    /* compiled from: Logger.java */
    /* loaded from: classes.dex */
    public static class a extends l {

        /* renamed from: c, reason: collision with root package name */
        public final int f14615c;

        public a(int i10) {
            this.f14615c = i10;
        }

        @Override // g5.l
        public final void a(@NonNull String str, @NonNull String str2) {
            if (this.f14615c <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // g5.l
        public final void b(@NonNull String str, @NonNull String str2) {
            if (this.f14615c <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // g5.l
        public final void c(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
            if (this.f14615c <= 6) {
                Log.e(str, str2, th2);
            }
        }

        @Override // g5.l
        public final void e(@NonNull String str, @NonNull String str2) {
            if (this.f14615c <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // g5.l
        public final void g(@NonNull String str, @NonNull String str2) {
            if (this.f14615c <= 5) {
                Log.w(str, str2);
            }
        }
    }

    @NonNull
    public static l d() {
        l lVar;
        synchronized (f14613a) {
            if (f14614b == null) {
                f14614b = new a(3);
            }
            lVar = f14614b;
        }
        return lVar;
    }

    @NonNull
    public static String f(@NonNull String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(@NonNull String str, @NonNull String str2);

    public abstract void b(@NonNull String str, @NonNull String str2);

    public abstract void c(@NonNull String str, @NonNull String str2, @NonNull Throwable th2);

    public abstract void e(@NonNull String str, @NonNull String str2);

    public abstract void g(@NonNull String str, @NonNull String str2);
}
