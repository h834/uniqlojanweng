package s0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: FontRequestWorker.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final w.f<String, Typeface> f30253a = new w.f<>(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f30254b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f30255c;

    /* renamed from: d, reason: collision with root package name */
    public static final w.h<String, ArrayList<u0.a<a>>> f30256d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f30254b = threadPoolExecutor;
        f30255c = new Object();
        f30256d = new w.h<>();
    }

    @NonNull
    public static a a(@NonNull String str, @NonNull Context context, @NonNull f fVar, int i10) {
        int i11;
        w.f<String, Typeface> fVar2 = f30253a;
        Typeface typeface = fVar2.get(str);
        if (typeface != null) {
            return new a(typeface);
        }
        try {
            l a10 = e.a(context, fVar);
            int i12 = 1;
            m[] mVarArr = a10.f30260b;
            int i13 = a10.f30259a;
            if (i13 != 0) {
                if (i13 == 1) {
                    i11 = -2;
                }
                i11 = -3;
            } else {
                if (mVarArr != null && mVarArr.length != 0) {
                    i12 = 0;
                    for (m mVar : mVarArr) {
                        int i14 = mVar.f30265e;
                        if (i14 != 0) {
                            if (i14 >= 0) {
                                i11 = i14;
                            }
                            i11 = -3;
                        }
                    }
                }
                i11 = i12;
            }
            if (i11 != 0) {
                return new a(i11);
            }
            Typeface b9 = m0.e.f23021a.b(context, mVarArr, i10);
            if (b9 != null) {
                fVar2.put(str, b9);
                return new a(b9);
            }
            return new a(-3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }

    /* compiled from: FontRequestWorker.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Typeface f30257a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30258b;

        public a(int i10) {
            this.f30257a = null;
            this.f30258b = i10;
        }

        public a(@NonNull Typeface typeface) {
            this.f30257a = typeface;
            this.f30258b = 0;
        }
    }
}
